package com.eduardsystems.animacionporcomputadora.controller;

import javafx.animation.ParallelTransition;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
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
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.shape.Sphere;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;

public class SkeletalController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnSkeletal;

    @FXML
    private Label lblSkeletal;

    private RotateTransition rtArmLeft, rtArmRight, rtLegLeft, rtLegRight;
    private TranslateTransition ttRun;
    private ParallelTransition fullRunAnimation;
    private Group character;

    @FXML
    public void initialize() {
        // Crear cabeza
        Sphere head = new Sphere(20);
        head.setTranslateX(150);
        head.setTranslateY(80);
        head.setMaterial(new PhongMaterial(Color.BEIGE));

        // Crear torso
        Box torso = new Box(50, 80, 20);
        torso.setTranslateX(150);
        torso.setTranslateY(140);
        torso.setMaterial(new PhongMaterial(Color.BLUE));

        // Crear brazos
        Box armLeft = new Box(15, 60, 15);
        armLeft.setTranslateX(110);
        armLeft.setTranslateY(130);
        armLeft.setMaterial(new PhongMaterial(Color.DARKGRAY));

        Box armRight = new Box(15, 60, 15);
        armRight.setTranslateX(190);
        armRight.setTranslateY(130);
        armRight.setMaterial(new PhongMaterial(Color.DARKGRAY));

        // Crear piernas
        Box legLeft = new Box(20, 70, 20);
        legLeft.setTranslateX(130);
        legLeft.setTranslateY(210);
        legLeft.setMaterial(new PhongMaterial(Color.BLACK));

        Box legRight = new Box(20, 70, 20);
        legRight.setTranslateX(170);
        legRight.setTranslateY(210);
        legRight.setMaterial(new PhongMaterial(Color.BLACK));

        // Agrupar todo el cuerpo
        character = new Group(head, torso, armLeft, armRight, legLeft, legRight);
        anchorPane.getChildren().add(character);

        // Crear animaciones de rotación para brazos y piernas
        rtArmLeft = new RotateTransition(Duration.seconds(0.5), armLeft);
        rtArmLeft.setByAngle(45);
        rtArmLeft.setCycleCount(RotateTransition.INDEFINITE);
        rtArmLeft.setAutoReverse(true);

        rtArmRight = new RotateTransition(Duration.seconds(0.5), armRight);
        rtArmRight.setByAngle(-45);
        rtArmRight.setCycleCount(RotateTransition.INDEFINITE);
        rtArmRight.setAutoReverse(true);

        rtLegLeft = new RotateTransition(Duration.seconds(0.5), legLeft);
        rtLegLeft.setByAngle(-45);
        rtLegLeft.setCycleCount(RotateTransition.INDEFINITE);
        rtLegLeft.setAutoReverse(true);

        rtLegRight = new RotateTransition(Duration.seconds(0.5), legRight);
        rtLegRight.setByAngle(45);
        rtLegRight.setCycleCount(RotateTransition.INDEFINITE);
        rtLegRight.setAutoReverse(true);

        // Crear animación de traslación de ida y vuelta automática
        ttRun = new TranslateTransition(Duration.seconds(5), character);
        ttRun.setFromX(0);
        ttRun.setToX(300);
        ttRun.setCycleCount(TranslateTransition.INDEFINITE);
        ttRun.setAutoReverse(true);

        // Combinar animaciones de rotación y traslación
        fullRunAnimation = new ParallelTransition(rtArmLeft, rtArmRight, rtLegLeft, rtLegRight, ttRun);
    }

    @FXML
    public void onSkeletal(ActionEvent actionEvent) {
        if (fullRunAnimation.getStatus() == javafx.animation.Animation.Status.RUNNING) {
            fullRunAnimation.pause();
            btnSkeletal.setText("Play");
            lblSkeletal.setText("Animación pausada");
        } else {
            fullRunAnimation.play();
            btnSkeletal.setText("Pause");
            lblSkeletal.setText("Animación corriendo");
        }
    }

    public void onVolver(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/eduardsystems/animacionporcomputadora/animacion3D-view.FXML"));
        Scene scene = new Scene(root);
        Stage stageActual = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stageActual.setScene(scene);
        stageActual.show();
    }
}
