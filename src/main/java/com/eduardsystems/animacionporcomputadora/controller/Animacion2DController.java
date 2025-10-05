package com.eduardsystems.animacionporcomputadora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class Animacion2DController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnInterpolated;

    @FXML
    private Button btnMorphing;

    @FXML
    private Button btnOnionSkinning;

    @FXML
    private Button btnTweening;

    @FXML
    private Button btnVolver;

    @FXML
    private Label lblAnimacion2D;

    private void cargarEscena (String rutaFXML) {
        try {
            Node vista = FXMLLoader.load(getClass().getResource(rutaFXML));
            anchorPane.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onTweening(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/tweening-view.fxml");
    }

    public void onMorphing(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/morphing-view.fxml");
    }

    public void onOnionSkinning(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/onionSkinning-view.fxml");
    }

    public void onInterpolated(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/interpolatedRotoscoping-view.fxml");
    }

    public void onVolver(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/main-view.fxml");
    }
}
