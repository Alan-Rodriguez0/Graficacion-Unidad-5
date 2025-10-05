package com.eduardsystems.animacionporcomputadora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Slider;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.IOException;

public class OnionSkinningController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private ImageView imageView1;

    @FXML
    private ImageView imageView2;

    @FXML
    private ImageView imageView3;

    @FXML
    private ImageView imageView4;

    @FXML
    private Slider slrOnionSkinning;

    @FXML
    public void initialize() {
        // Configurar slider
        slrOnionSkinning.setMin(1);
        slrOnionSkinning.setMax(4);
        slrOnionSkinning.setValue(1);
        slrOnionSkinning.setMajorTickUnit(1);
        slrOnionSkinning.setMinorTickCount(0);
        slrOnionSkinning.setSnapToTicks(true);
        slrOnionSkinning.valueProperty().addListener((obs, oldVal, newVal) -> {
            actualizarOpacidad(newVal.intValue());
        });

        actualizarOpacidad(1); // Inicializar opacidad con frame 1 visible
    }

    private void actualizarOpacidad(int frameActual) {
        // Apaga todas las imágenes inicialmente
        imageView1.setOpacity(0);
        imageView2.setOpacity(0);
        imageView3.setOpacity(0);
        imageView4.setOpacity(0);

        // Según el frame actual, muestra la imagen correspondiente con opacidad 1
        // Y frames anteriores con opacidades menores para simular onion skinning
        switch (frameActual) {
            case 1:
                imageView1.setOpacity(1);
                break;
            case 2:
                imageView1.setOpacity(0.3);
                imageView2.setOpacity(1);
                break;
            case 3:
                imageView1.setOpacity(0.2);
                imageView2.setOpacity(0.5);
                imageView3.setOpacity(1);
                break;
            case 4:
                imageView1.setOpacity(0.1);
                imageView2.setOpacity(0.3);
                imageView3.setOpacity(0.6);
                imageView4.setOpacity(1);
                break;
        }
    }

    public void onVolver(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/eduardsystems/animacionporcomputadora/animacion2D-view.FXML"));
        Scene scene = new Scene(root);
        Stage stageActual = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stageActual.setScene(scene);
        stageActual.show();
    }
}
