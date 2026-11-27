package pe.edu.unsa.gestortorneos.participant;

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
@RequestMapping("/api")
public class ParticipantController {

	private final ParticipantService participantService;

	public ParticipantController(ParticipantService participantService) {
		this.participantService = participantService;
	}

	@PostMapping("/categories/{categoryId}/participants")
	@ResponseStatus(HttpStatus.CREATED)
	public ParticipantResponse create(@PathVariable Long categoryId,
			@Valid @RequestBody ParticipantRequest request) {
		return participantService.create(categoryId, request);
	}

	@GetMapping("/categories/{categoryId}/participants")
	public List<ParticipantResponse> findByCategory(@PathVariable Long categoryId) {
		return participantService.findByCategory(categoryId);
	}
}
