package com.eduardsystems.animacionporcomputadora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.IOException;

public class AnimacionControladaPorUsuarioController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnIniciar;

    @FXML
    private ImageView imageViewCar;

    @FXML
    private ImageView imageViewPista;

    public void onIniciar(ActionEvent actionEvent) {
        anchorPane.requestFocus();

        // Evento de teclado: mover el carrito y rotar según dirección
        anchorPane.setOnKeyPressed((KeyEvent event) -> {
            switch (event.getCode()) {
                case UP -> {
                    imageViewCar.setY(imageViewCar.getY() - 10);
                    imageViewCar.setRotate(180);     // Rotación hacia arriba
                }
                case DOWN -> {
                    imageViewCar.setY(imageViewCar.getY() + 10);
                    imageViewCar.setRotate(0);   // Rotación hacia abajo
                }
                case LEFT -> {
                    imageViewCar.setX(imageViewCar.getX() - 10);
                    imageViewCar.setRotate(90);   // Rotación hacia la izquierda
                }
                case RIGHT -> {
                    imageViewCar.setX(imageViewCar.getX() + 10);
                    imageViewCar.setRotate(-90);    // Rotación hacia la derecha
                }
            }
        });
    }

    public void onVolver(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/eduardsystems/animacionporcomputadora/main-view.FXML"));
        Scene scene = new Scene(root);
        Stage stageActual = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stageActual.setScene(scene);
        stageActual.show();
    }
}
