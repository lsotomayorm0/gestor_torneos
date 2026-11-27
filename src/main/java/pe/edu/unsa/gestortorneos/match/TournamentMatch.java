package pe.edu.unsa.gestortorneos.match;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import pe.edu.unsa.gestortorneos.category.Category;
import pe.edu.unsa.gestortorneos.participant.Participant;

@Entity
@Table(name = "matches")
public class TournamentMatch {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "category_id", nullable = false)
	private Category category;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "participant_a_id", nullable = false)
	private Participant participantA;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "participant_b_id", nullable = false)
	private Participant participantB;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private MatchStage stage;

	private Integer scoreA;
	private Integer scoreB;

	protected TournamentMatch() {
	}

	public TournamentMatch(Category category, Participant participantA, Participant participantB,
			MatchStage stage) {
		this.category = category;
		this.participantA = participantA;
		this.participantB = participantB;
		this.stage = stage;
	}

	public void recordResult(int scoreA, int scoreB) {
		this.scoreA = scoreA;
		this.scoreB = scoreB;
	}

	public Long getId() {
		return id;
	}

	public Category getCategory() {
		return category;
	}

	public Participant getParticipantA() {
		return participantA;
	}

	public Participant getParticipantB() {
		return participantB;
	}

	public MatchStage getStage() {
		return stage;
	}

	public Integer getScoreA() {
		return scoreA;
	}

	public Integer getScoreB() {
		return scoreB;
	}
}
