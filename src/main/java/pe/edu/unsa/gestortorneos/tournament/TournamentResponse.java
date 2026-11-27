package pe.edu.unsa.gestortorneos.tournament;

import java.time.LocalDateTime;

public record TournamentResponse(
		Long id,
		String name,
		String sport,
		String description,
		LocalDateTime createdAt) {

	public static TournamentResponse from(Tournament tournament) {
		return new TournamentResponse(tournament.getId(), tournament.getName(), tournament.getSport(),
				tournament.getDescription(), tournament.getCreatedAt());
	}
}
