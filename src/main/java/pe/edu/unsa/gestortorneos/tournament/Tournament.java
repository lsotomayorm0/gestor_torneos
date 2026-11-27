package pe.edu.unsa.gestortorneos.tournament;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "tournaments")
public class Tournament {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private String sport;

	@Column(length = 1000)
	private String description;

	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;

	protected Tournament() {
	}

	public Tournament(String name, String sport, String description) {
		this.name = name;
		this.sport = sport;
		this.description = description;
	}

	@PrePersist
	void setCreatedAt() {
		createdAt = LocalDateTime.now();
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getSport() {
		return sport;
	}

	public String getDescription() {
		return description;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
}
