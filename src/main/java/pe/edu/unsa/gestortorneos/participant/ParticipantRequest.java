package pe.edu.unsa.gestortorneos.participant;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ParticipantRequest(@NotBlank @Size(max = 120) String name) {
}
