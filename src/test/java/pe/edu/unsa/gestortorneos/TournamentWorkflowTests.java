package pe.edu.unsa.gestortorneos;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unsa.gestortorneos.category.CategoryRequest;
import pe.edu.unsa.gestortorneos.category.CategoryService;
import pe.edu.unsa.gestortorneos.match.MatchRequest;
import pe.edu.unsa.gestortorneos.match.MatchService;
import pe.edu.unsa.gestortorneos.match.MatchStage;
import pe.edu.unsa.gestortorneos.match.ResultRequest;
import pe.edu.unsa.gestortorneos.participant.ParticipantRequest;
import pe.edu.unsa.gestortorneos.participant.ParticipantService;
import pe.edu.unsa.gestortorneos.tournament.TournamentRequest;
import pe.edu.unsa.gestortorneos.tournament.TournamentService;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class TournamentWorkflowTests {

	@Autowired
	private TournamentService tournamentService;

	@Autowired
	private CategoryService categoryService;

	@Autowired
	private ParticipantService participantService;

	@Autowired
	private MatchService matchService;

	@Test
	void recordsGroupResultsAndCalculatesStandings() {
		var tournament = tournamentService.create(new TournamentRequest("Copa de prueba", "Basquet", null));
		var category = categoryService.create(tournament.id(), new CategoryRequest("Abierta", null));
		var participantA = participantService.create(category.id(), new ParticipantRequest("Equipo A"));
		var participantB = participantService.create(category.id(), new ParticipantRequest("Equipo B"));

		var match = matchService.create(category.id(),
				new MatchRequest(participantA.id(), participantB.id(), MatchStage.GROUP));
		matchService.recordResult(match.id(), new ResultRequest(78, 70));

		var standings = matchService.standings(category.id());

		assertThat(standings).hasSize(2);
		assertThat(standings.get(0).participantName()).isEqualTo("Equipo A");
		assertThat(standings.get(0).points()).isEqualTo(3);
		assertThat(standings.get(0).scored()).isEqualTo(78);
		assertThat(standings.get(1).participantName()).isEqualTo("Equipo B");
		assertThat(standings.get(1).points()).isZero();
	}
}
