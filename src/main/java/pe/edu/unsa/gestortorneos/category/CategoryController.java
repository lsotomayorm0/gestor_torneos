package pe.edu.unsa.gestortorneos.category;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

	private final CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@PostMapping("/tournaments/{tournamentId}/categories")
	@ResponseStatus(HttpStatus.CREATED)
	public CategoryResponse create(@PathVariable Long tournamentId,
			@Valid @RequestBody CategoryRequest request) {
		return categoryService.create(tournamentId, request);
	}

	@GetMapping("/tournaments/{tournamentId}/categories")
	public List<CategoryResponse> findByTournament(@PathVariable Long tournamentId) {
		return categoryService.findByTournament(tournamentId);
	}
}
