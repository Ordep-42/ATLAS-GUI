package br.ufrn.pedrogalvao.atlas.controller;

import br.ufrn.pedrogalvao.atlas.service.MissionService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CreateMissionController {

    @FXML
    private TextField nameField;

    @FXML
    private TextArea descriptionArea;

    @FXML
    private Button createButton;

    private final MissionService missionService =
            MissionService.getInstance();

    @FXML
    private void initialize() {

        createButton.disableProperty().bind(
                nameField.textProperty().isEmpty());

    }

    @FXML
    private void onCreate() {

        missionService.createMission(
                nameField.getText().trim(),
                descriptionArea.getText().trim());

        close();

    }

    @FXML
    private void onCancel() {

        close();

    }

    private void close() {

        Stage stage =
                (Stage) nameField.getScene().getWindow();

        stage.close();

    }

}