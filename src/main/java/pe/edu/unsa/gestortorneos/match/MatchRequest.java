package pe.edu.unsa.gestortorneos.match;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MatchRequest(
		@NotNull @Positive Long participantAId,
		@NotNull @Positive Long participantBId,
		@NotNull MatchStage stage) {
}
