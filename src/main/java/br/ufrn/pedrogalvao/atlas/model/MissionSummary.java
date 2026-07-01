package br.ufrn.pedrogalvao.atlas.model;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MissionSummary {
	
	private Long id;
	private String name;
	private MissionStatus status;
	
	@JsonProperty("createdAt")
	private Instant lastTelemetryAt;
	
	public MissionSummary() {}
	
	public MissionSummary(Long id, String name, MissionStatus status, Instant lastTelemetryAt) {
		this.id = id;
		this.name = name;
		this.status = status;
		this.lastTelemetryAt = lastTelemetryAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public MissionStatus getStatus() {
		return status;
	}

	public void setStatus(MissionStatus status) {
		this.status = status;
	}

	public Instant getLastTelemetryAt() {
		return lastTelemetryAt;
	}

	public void setLastTelemetryAt(Instant lastTelemetryAt) {
		this.lastTelemetryAt = lastTelemetryAt;
	}
	
}
