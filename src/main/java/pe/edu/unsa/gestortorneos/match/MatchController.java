package pe.edu.unsa.gestortorneos.match;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MatchController {

	private final MatchService matchService;

	public MatchController(MatchService matchService) {
		this.matchService = matchService;
	}

	@PostMapping("/categories/{categoryId}/matches")
	@ResponseStatus(HttpStatus.CREATED)
	public MatchResponse create(@PathVariable Long categoryId, @Valid @RequestBody MatchRequest request) {
		return matchService.create(categoryId, request);
	}

	@GetMapping("/categories/{categoryId}/matches")
	public List<MatchResponse> findByCategory(@PathVariable Long categoryId) {
		return matchService.findByCategory(categoryId);
	}

	@PutMapping("/matches/{matchId}/result")
	public MatchResponse recordResult(@PathVariable Long matchId, @Valid @RequestBody ResultRequest request) {
		return matchService.recordResult(matchId, request);
	}

	@GetMapping("/categories/{categoryId}/standings")
	public List<StandingResponse> standings(@PathVariable Long categoryId) {
		return matchService.standings(categoryId);
	}
}
