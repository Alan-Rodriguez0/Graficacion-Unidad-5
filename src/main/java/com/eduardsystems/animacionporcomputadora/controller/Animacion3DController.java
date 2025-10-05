package com.eduardsystems.animacionporcomputadora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class Animacion3DController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnCelShaded;

    @FXML
    private Button btnCrowds;

    @FXML
    private Button btnMorph;

    @FXML
    private Button btnMotionCapture;

    @FXML
    private Button btnSkeletal;

    @FXML
    private Button btnVolver;

    private void cargarEscena (String rutaFXML) {
        try {
            Node vista = FXMLLoader.load(getClass().getResource(rutaFXML));
            anchorPane.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private Label lblAnimacion3D;
    public void onCelShaded(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/celShaded-view.fxml");
    }

    public void onMorph(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/morph-view.fxml");
    }

    public void onSkeletal(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/skeletal-view.fxml");
    }

    public void onVolver(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/main-view.fxml");
    }
}
