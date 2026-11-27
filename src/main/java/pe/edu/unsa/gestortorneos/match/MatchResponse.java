package pe.edu.unsa.gestortorneos.match;

public record MatchResponse(
		Long id,
		Long categoryId,
		Long participantAId,
		String participantAName,
		Long participantBId,
		String participantBName,
		MatchStage stage,
		Integer scoreA,
		Integer scoreB,
		boolean completed) {

	public static MatchResponse from(TournamentMatch match) {
		return new MatchResponse(match.getId(), match.getCategory().getId(),
				match.getParticipantA().getId(), match.getParticipantA().getName(),
				match.getParticipantB().getId(), match.getParticipantB().getName(),
				match.getStage(), match.getScoreA(), match.getScoreB(), match.getScoreA() != null);
	}
}
