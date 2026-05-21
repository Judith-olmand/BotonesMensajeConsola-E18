package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.awt.event.ActionEvent;
import java.util.zip.ZipEntry;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Button button1 = new Button("Botón 1");
        Button button2 = new Button("Botón 2");
        Button button3 = new Button("Botón 3");

        HBox hbox = new HBox(button1, button2); //horizontal
        VBox vbox = new VBox(hbox, button3); //vertical

        button1.setOnAction(e -> System.out.println("Mensaje del botón 1"));
        button2.setOnAction(e -> System.out.println("Has pulsado el botón 2"));
        button3.setOnAction(e -> System.out.println("Botón 3 pulsado"));

        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setTitle("Botones, mensaje consola, ejercicio 18");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
