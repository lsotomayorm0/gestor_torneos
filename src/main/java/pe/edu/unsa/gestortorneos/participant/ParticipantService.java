package pe.edu.unsa.gestortorneos.participant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.unsa.gestortorneos.category.CategoryService;
import pe.edu.unsa.gestortorneos.shared.ResourceNotFoundException;

import java.util.List;

@Service
@Transactional
public class ParticipantService {

	private final ParticipantRepository participantRepository;
	private final CategoryService categoryService;

	public ParticipantService(ParticipantRepository participantRepository, CategoryService categoryService) {
		this.participantRepository = participantRepository;
		this.categoryService = categoryService;
	}

	public ParticipantResponse create(Long categoryId, ParticipantRequest request) {
		Participant participant = new Participant(request.name().trim(), categoryService.getCategory(categoryId));
		return ParticipantResponse.from(participantRepository.save(participant));
	}

	@Transactional(readOnly = true)
	public List<ParticipantResponse> findByCategory(Long categoryId) {
		categoryService.getCategory(categoryId);
		return participantRepository.findByCategoryId(categoryId).stream()
				.map(ParticipantResponse::from).toList();
	}

	@Transactional(readOnly = true)
	public Participant getParticipant(Long id) {
		return participantRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("No se encontró el participante " + id));
	}
}
