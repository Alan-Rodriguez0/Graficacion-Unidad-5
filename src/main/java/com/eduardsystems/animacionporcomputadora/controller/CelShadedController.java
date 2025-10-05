package com.eduardsystems.animacionporcomputadora.controller;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.PointLight;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import java.io.IOException;

public class CelShadedController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnCelShaded;

    @FXML
    private Label lblCelShaded;

    private Box box;
    private Box blackOutline;
    private PointLight light;
    private AnimationTimer rotationTimer;
    private boolean animating = false;

    @FXML
    public void initialize() {
        // Objeto principal
        box = new Box(150, 150, 150);
        PhongMaterial celMaterial = new PhongMaterial();
        celMaterial.setDiffuseColor(Color.ORANGE);
        celMaterial.setSpecularColor(Color.ORANGE.darker());
        box.setMaterial(celMaterial);

        // Objeto para el contorno negro, un poco más grande que el box principal
        blackOutline = new Box(154, 154, 154); // ligeramente más grande
        PhongMaterial blackMaterial = new PhongMaterial();
        blackMaterial.setDiffuseColor(Color.BLACK);
        blackOutline.setMaterial(blackMaterial);

        // Centrar en la escena (600x400)
        box.setTranslateX(300);
        box.setTranslateY(200);
        blackOutline.setTranslateX(300);
        blackOutline.setTranslateY(200);

        // Luz direccional
        light = new PointLight(Color.WHITE);
        light.setTranslateX(200);
        light.setTranslateY(-100);
        light.setTranslateZ(-300);

        // Rotación para animación
        Rotate rotateY = new Rotate(0, Rotate.Y_AXIS);
        box.getTransforms().add(rotateY);
        blackOutline.getTransforms().add(rotateY);

        rotationTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                rotateY.setAngle(rotateY.getAngle() + 1);
            }
        };

        // Añade a la escena: el contorno debajo y el box encima
        anchorPane.getChildren().addAll(blackOutline, box, light);
    }

    @FXML
    public void onCelShaded(ActionEvent actionEvent) {
        if (animating) {
            rotationTimer.stop();
            btnCelShaded.setText("Iniciar Cel-Shaded");
        } else {
            rotationTimer.start();
            btnCelShaded.setText("Detener Cel-Shaded");
        }
        animating = !animating;
    }

    public void onVolver(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/eduardsystems/animacionporcomputadora/animacion3D-view.FXML"));
        Scene scene = new Scene(root);
        Stage stageActual = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stageActual.setScene(scene);
        stageActual.show();
    }
}
