package pe.edu.unsa.gestortorneos.category;

public record CategoryResponse(Long id, String name, String description, Long tournamentId) {

	public static CategoryResponse from(Category category) {
		return new CategoryResponse(category.getId(), category.getName(), category.getDescription(),
				category.getTournament().getId());
	}
}
