package br.ufrn.pedrogalvao.atlas.view;

import java.io.IOException;

import br.ufrn.pedrogalvao.atlas.controller.MissionCellController;
import br.ufrn.pedrogalvao.atlas.model.MissionSummary;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import javafx.scene.layout.AnchorPane;

public class MissionCell extends ListCell<MissionSummary> {

	private FXMLLoader loader;
    private AnchorPane root;
    private MissionCellController controller;

    @Override
    protected void updateItem(MissionSummary mission, boolean empty) {

        super.updateItem(mission, empty);

        if (empty || mission == null) {

            setText(null);
            setGraphic(null);
            return;

        }

        if (loader == null) {

            loader = new FXMLLoader(
                    getClass().getResource(
                            "/br/ufrn/pedrogalvao/atlas/fxml/MissionCell.fxml"));

            try {

                root = loader.load();
                controller = loader.getController();

            } catch (IOException e) {

                throw new RuntimeException(e);

            }

        }

        controller.setMission(mission);

        setText(null);
        setGraphic(root);

    }
	
}
