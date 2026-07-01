package br.ufrn.pedrogalvao.atlas.controller;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import br.ufrn.pedrogalvao.atlas.model.MissionSummary;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;

public class MissionCellController {

	@FXML
	private Label nameLabel;

	@FXML
	private Label statusLabel;

	@FXML
	private Label telemetryLabel;

	@FXML
	private Circle statusIndicator;
	
	public void setMission(MissionSummary mission) {
		nameLabel.setText(mission.getName());
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS")
                .withZone(ZoneId.systemDefault());
		telemetryLabel.setText(formatter.format(mission.getLastTelemetryAt()));
		
		statusIndicator.getStyleClass().removeIf(style ->
        style.startsWith("status-"));

		statusIndicator.getStyleClass().add(
        mission.getStatus().getCssClass());
		
		switch (mission.getStatus()) {
		case ABORTED:
			statusLabel.setText("ABORTED");
			break;
		case ACTIVE:
			statusLabel.setText("ACTIVE");
			break;
		case COMPLETED:
			statusLabel.setText("COMPLETED");
			break;
		case PLANNED:
			statusLabel.setText("PLANNED");
			break;
		case SAFE_MODE:
			statusLabel.setText("SAFE MODE");
			break;
		default:
			break;
		}
		
	}
}
