package org.example.rocvivaexamen;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.rocvivaexamen.controller.PrincipalController;
import org.example.rocvivaexamen.dao.ClaseDAO;
import org.example.rocvivaexamen.dao.ClaseDAOSQL;
import org.example.rocvivaexamen.dao.InstructorDAO;
import org.example.rocvivaexamen.dao.InstructorDAOSQL;
import org.example.rocvivaexamen.repositorio.ClaseRepository;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        ClaseRepository repository = new ClaseRepository();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("VistaPrincipal.fxml"));
        Parent root = fxmlLoader.load();
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("ROCVIVA");
        stage.setScene(scene);
        stage.show();

        PrincipalController controller = fxmlLoader.getController();
        controller.setRepository(repository);

    }
    public static void main(String[] args) {
        launch();
    }
}
