package pe.edu.unsa.gestortorneos.match;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unsa.gestortorneos.category.Category;
import pe.edu.unsa.gestortorneos.category.CategoryService;
import pe.edu.unsa.gestortorneos.participant.Participant;
import pe.edu.unsa.gestortorneos.participant.ParticipantService;
import pe.edu.unsa.gestortorneos.shared.ResourceNotFoundException;
import pe.edu.unsa.gestortorneos.shared.ConflictException;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class MatchService {

	private final MatchRepository matchRepository;
	private final CategoryService categoryService;
	private final ParticipantService participantService;

	public MatchService(MatchRepository matchRepository, CategoryService categoryService,
			ParticipantService participantService) {
		this.matchRepository = matchRepository;
		this.categoryService = categoryService;
		this.participantService = participantService;
	}

	public MatchResponse create(Long categoryId, MatchRequest request) {
		if (request.participantAId().equals(request.participantBId())) {
			throw new ConflictException("Un participante no puede enfrentarse consigo mismo");
		}

		Category category = categoryService.getCategory(categoryId);
		Participant participantA = participantService.getParticipant(request.participantAId());
		Participant participantB = participantService.getParticipant(request.participantBId());
		if (!participantA.getCategory().getId().equals(categoryId)
				|| !participantB.getCategory().getId().equals(categoryId)) {
			throw new ConflictException("Ambos participantes deben pertenecer a la categoría del encuentro");
		}

		TournamentMatch match = new TournamentMatch(category, participantA, participantB, request.stage());
		return MatchResponse.from(matchRepository.save(match));
	}

	public MatchResponse recordResult(Long matchId, ResultRequest request) {
		TournamentMatch match = getMatch(matchId);
		match.recordResult(request.scoreA(), request.scoreB());
		return MatchResponse.from(match);
	}

	@Transactional(readOnly = true)
	public List<MatchResponse> findByCategory(Long categoryId) {
		categoryService.getCategory(categoryId);
		return matchRepository.findByCategoryIdOrderById(categoryId).stream()
				.map(MatchResponse::from).toList();
	}

	@Transactional(readOnly = true)
	public List<StandingResponse> standings(Long categoryId) {
		categoryService.getCategory(categoryId);
		Map<Long, Standing> standings = new LinkedHashMap<>();
		for (var participant : participantService.findByCategory(categoryId)) {
			standings.put(participant.id(), new Standing(participant.id(), participant.name()));
		}
		for (TournamentMatch match : matchRepository.findByCategoryIdOrderById(categoryId)) {
			if (match.getStage() != MatchStage.GROUP || match.getScoreA() == null) {
				continue;
			}
			Standing a = standingFor(standings, match.getParticipantA());
			Standing b = standingFor(standings, match.getParticipantB());
			a.add(match.getScoreA(), match.getScoreB());
			b.add(match.getScoreB(), match.getScoreA());
		}

		return standings.values().stream()
				.sorted(Comparator.comparingInt(Standing::points).reversed()
						.thenComparing(Comparator.comparingInt(Standing::difference).reversed())
						.thenComparing(Comparator.comparingInt(Standing::scored).reversed()))
				.map(Standing::toResponse)
				.toList();
	}

	private Standing standingFor(Map<Long, Standing> standings, Participant participant) {
		return standings.computeIfAbsent(participant.getId(),
				id -> new Standing(participant.getId(), participant.getName()));
	}

	private TournamentMatch getMatch(Long id) {
		return matchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("No se encontró el encuentro " + id));
	}

	private static class Standing {
		private final Long participantId;
		private final String participantName;
		private int played;
		private int wins;
		private int draws;
		private int losses;
		private int points;
		private int scored;
		private int conceded;

		private Standing(Long participantId, String participantName) {
			this.participantId = participantId;
			this.participantName = participantName;
		}

		private void add(int ownScore, int opponentScore) {
			played++;
			scored += ownScore;
			conceded += opponentScore;
			if (ownScore > opponentScore) {
				wins++;
				points += 3;
			} else if (ownScore == opponentScore) {
				draws++;
				points++;
			} else {
				losses++;
			}
		}

		private int points() {
			return points;
		}

		private int difference() {
			return scored - conceded;
		}

		private int scored() {
			return scored;
		}

		private StandingResponse toResponse() {
			return new StandingResponse(participantId, participantName, played, wins, draws, losses,
					points, scored, conceded);
		}
	}
}
