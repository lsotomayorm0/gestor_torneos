package pe.edu.unsa.gestortorneos.participant;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {
	List<Participant> findByCategoryId(Long categoryId);
}
