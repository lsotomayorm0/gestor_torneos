package pe.edu.unsa.gestortorneos.tournament;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tournaments")
public class TournamentController {

	private final TournamentService tournamentService;

	public TournamentController(TournamentService tournamentService) {
		this.tournamentService = tournamentService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public TournamentResponse create(@Valid @RequestBody TournamentRequest request) {
		return tournamentService.create(request);
	}

	@GetMapping
	public List<TournamentResponse> findAll() {
		return tournamentService.findAll();
	}

	@GetMapping("/{id}")
	public TournamentResponse findById(@PathVariable Long id) {
		return tournamentService.findById(id);
	}
}
