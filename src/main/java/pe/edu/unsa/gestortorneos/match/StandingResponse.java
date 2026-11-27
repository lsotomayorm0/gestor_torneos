package pe.edu.unsa.gestortorneos.match;

public record StandingResponse(
		Long participantId,
		String participantName,
		int played,
		int wins,
		int draws,
		int losses,
		int points,
		int scored,
		int conceded) {
}
