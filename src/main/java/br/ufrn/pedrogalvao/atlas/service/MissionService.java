package br.ufrn.pedrogalvao.atlas.service;

import java.io.IOException;

import br.ufrn.pedrogalvao.atlas.api.MissionApiClient;
import br.ufrn.pedrogalvao.atlas.model.MissionSummary;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MissionService {

    private final ObservableList<MissionSummary> missions =
            FXCollections.observableArrayList();

    private final MissionApiClient apiClient =
            new MissionApiClient();

    public ObservableList<MissionSummary> getMissions() {
        return missions;
    }

    public void refresh() {

        try {

            missions.setAll(apiClient.getMissionSummaries());

        } catch (IOException | InterruptedException e) {

            e.printStackTrace();

        }

    }

}