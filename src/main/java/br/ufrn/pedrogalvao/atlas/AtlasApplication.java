package br.ufrn.pedrogalvao.atlas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AtlasApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                AtlasApplication.class.getResource(
                        "/br/ufrn/pedrogalvao/atlas/fxml/Main.fxml"));

        Scene scene = new Scene(loader.load(), 1200, 700);

        scene.getStylesheets().add(
                AtlasApplication.class.getResource(
                        "/br/ufrn/pedrogalvao/atlas/css/atlas.css")
                        .toExternalForm());

        stage.setTitle("ATLAS Ground station");

        stage.setMinWidth(1200);
        stage.setMinHeight(700);

        stage.setScene(scene);

        stage.centerOnScreen();
        
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}