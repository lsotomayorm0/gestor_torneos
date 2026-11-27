package pe.edu.unsa.gestortorneos.tournament;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unsa.gestortorneos.shared.ResourceNotFoundException;

import java.util.List;

@Service
@Transactional
public class TournamentService {

	private final TournamentRepository tournamentRepository;

	public TournamentService(TournamentRepository tournamentRepository) {
		this.tournamentRepository = tournamentRepository;
	}

	public TournamentResponse create(TournamentRequest request) {
		Tournament tournament = new Tournament(request.name().trim(), request.sport().trim(),
				request.description());
		return TournamentResponse.from(tournamentRepository.save(tournament));
	}

	@Transactional(readOnly = true)
	public List<TournamentResponse> findAll() {
		return tournamentRepository.findAll().stream().map(TournamentResponse::from).toList();
	}

	@Transactional(readOnly = true)
	public TournamentResponse findById(Long id) {
		return TournamentResponse.from(getTournament(id));
	}

	public Tournament getTournament(Long id) {
		return tournamentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("No se encontró el torneo " + id));
	}
}
