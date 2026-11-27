package pe.edu.unsa.gestortorneos.tournament;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TournamentRequest(
		@NotBlank @Size(max = 120) String name,
		@NotBlank @Size(max = 80) String sport,
		@Size(max = 1000) String description) {
}
