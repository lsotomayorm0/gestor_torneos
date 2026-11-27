package pe.edu.unsa.gestortorneos.shared;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HomeController {

	@GetMapping("/")
	public ApiStatus status() {
		return new ApiStatus(
				"Gestor de torneos",
				"API activa",
				List.of(
						"GET/POST /api/tournaments",
						"GET /api/tournaments/{id}",
						"GET/POST /api/tournaments/{id}/categories",
						"GET/POST /api/categories/{id}/participants",
						"GET/POST /api/categories/{id}/matches",
						"PUT /api/matches/{id}/result",
						"GET /api/categories/{id}/standings"));
	}

	public record ApiStatus(String application, String status, List<String> endpoints) {
	}
}
