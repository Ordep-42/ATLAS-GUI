package br.ufrn.pedrogalvao.atlas.controller;

import java.time.Instant;

import br.ufrn.pedrogalvao.atlas.model.MissionStatus;
import br.ufrn.pedrogalvao.atlas.model.MissionSummary;
import br.ufrn.pedrogalvao.atlas.service.MissionService;
import br.ufrn.pedrogalvao.atlas.view.MissionCell;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuBar;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class MainController {

    @FXML
    private BorderPane root;

    @FXML
    private MenuBar menuBar;

    @FXML
    private SplitPane mainSplitPane;

    @FXML
    private VBox missionsPane;

    @FXML
    private TextField searchField;

    @FXML
    private ListView<MissionSummary> missionList;

    @FXML
    private StackPane missionDashboard;

    @FXML
    private HBox statusBar;

    private final MissionService missionService =
            new MissionService();
    
    @FXML
    public void initialize() {

        System.out.println("==================================");
        System.out.println(" ATLAS Ground Station iniciada");
        System.out.println("==================================");

        missionList.setCellFactory(list -> new MissionCell());

        missionList.setItems(missionService.getMissions());

        missionService.refresh();
        
    }

}