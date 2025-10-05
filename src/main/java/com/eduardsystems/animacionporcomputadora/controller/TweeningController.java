package com.eduardsystems.animacionporcomputadora.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.animation.KeyValue;
import java.io.IOException;

public class TweeningController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnAvanzar;

    @FXML
    private Label lblTweening;

    // Partes del carrito
    private Rectangle carroceria;
    private Rectangle cabina;
    private Circle rueda1;
    private Circle rueda2;
    private Group carritoGroup;

    // Posición actual de x del carrito
    private double posicionX = 0;

    public void initialize() {
        // Dibuja el carrito en posición inicial (posicionX=0)
        carroceria = new Rectangle (0, 100, 120, 40);
        carroceria.setFill(Color.DARKBLUE);

        cabina = new Rectangle (20, 70, 50, 30);
        cabina.setFill(Color.LIGHTBLUE);

        rueda1 = new Circle (20, 140, 15);
        rueda1.setFill(Color.BLACK);

        rueda2 = new Circle (100, 140, 15);
        rueda2.setFill(Color.BLACK);

        carritoGroup = new Group(carroceria, cabina, rueda1, rueda2);

        // Centra horizontalmente el carrito
        carritoGroup.setLayoutX(50);  // 240
        carritoGroup.setLayoutY(100);  // posición vertical deseada

        anchorPane.getChildren().add(carritoGroup);
    }

    public void onAvanzar(ActionEvent actionEvent) {
        // Cada clic avanza 50 pixeles horizontalmente
        double nuevaPosicionX = posicionX + 50;

        // Crea la animación tweening para mover todas las partes del carrito
        Timeline timeline = new Timeline();
        timeline.getKeyFrames().addAll(
                new KeyFrame(Duration.seconds(0.5),
                        new KeyValue(carroceria.translateXProperty(), nuevaPosicionX),
                        new KeyValue(cabina.translateXProperty(), nuevaPosicionX),
                        new KeyValue(rueda1.translateXProperty(), nuevaPosicionX),
                        new KeyValue(rueda2.translateXProperty(), nuevaPosicionX)
                )
        );

        timeline.play();

        // Actualiza la posición actual
        posicionX = nuevaPosicionX;

        // Actualiza la etiqueta con la posición del carrito
        lblTweening.setText("Posición X: " + (int)posicionX);
    }

    public void onVolver(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/eduardsystems/animacionporcomputadora/animacion2D-view.FXML"));
        Scene scene = new Scene(root);
        Stage stageActual = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stageActual.setScene(scene);
        stageActual.show();
    }
}
