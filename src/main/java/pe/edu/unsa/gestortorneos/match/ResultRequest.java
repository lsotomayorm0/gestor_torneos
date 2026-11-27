package pe.edu.unsa.gestortorneos.match;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record ResultRequest(
		@NotNull @PositiveOrZero Integer scoreA,
		@NotNull @PositiveOrZero Integer scoreB) {
}
