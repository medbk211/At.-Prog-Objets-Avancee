package com.example.chefdepartement;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Scolarété - Chef de département");
        stage.setX(500);
        stage.setY(200);
        stage.setHeight(400);
        stage.setWidth(600);
        stage.setScene(scene);
        stage.show();
    }
}
