package pe.edu.unsa.gestortorneos.participant;

public record ParticipantResponse(Long id, String name, Long categoryId) {

	public static ParticipantResponse from(Participant participant) {
		return new ParticipantResponse(participant.getId(), participant.getName(),
				participant.getCategory().getId());
	}
}
