package pe.edu.unsa.gestortorneos.category;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unsa.gestortorneos.shared.ResourceNotFoundException;
import pe.edu.unsa.gestortorneos.tournament.TournamentService;

import java.util.List;

@Service
@Transactional
public class CategoryService {

	private final CategoryRepository categoryRepository;
	private final TournamentService tournamentService;

	public CategoryService(CategoryRepository categoryRepository, TournamentService tournamentService) {
		this.categoryRepository = categoryRepository;
		this.tournamentService = tournamentService;
	}

	public CategoryResponse create(Long tournamentId, CategoryRequest request) {
		Category category = new Category(request.name().trim(), request.description(),
				tournamentService.getTournament(tournamentId));
		return CategoryResponse.from(categoryRepository.save(category));
	}

	@Transactional(readOnly = true)
	public List<CategoryResponse> findByTournament(Long tournamentId) {
		tournamentService.getTournament(tournamentId);
		return categoryRepository.findByTournamentId(tournamentId).stream()
				.map(CategoryResponse::from).toList();
	}

	@Transactional(readOnly = true)
	public Category getCategory(Long id) {
		return categoryRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("No se encontró la categoría " + id));
	}
}
