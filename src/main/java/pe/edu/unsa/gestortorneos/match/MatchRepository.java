package pe.edu.unsa.gestortorneos.match;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchRepository extends JpaRepository<TournamentMatch, Long> {
	List<TournamentMatch> findByCategoryIdOrderById(Long categoryId);
}
