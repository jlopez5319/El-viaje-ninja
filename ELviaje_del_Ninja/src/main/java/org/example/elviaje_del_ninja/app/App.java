package org.example.elviaje_del_ninja.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("/org/example/elviaje_del_ninja/main-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 960, 560);

        stage.setTitle("El Viaje Ninja");
        stage.setMinWidth(820);
        stage.setMinHeight(480);
        stage.setScene(scene);
        stage.show();
    }
}
