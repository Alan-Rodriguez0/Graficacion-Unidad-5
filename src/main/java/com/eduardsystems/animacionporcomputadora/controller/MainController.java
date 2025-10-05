package com.eduardsystems.animacionporcomputadora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class MainController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnAnimacion2D;

    @FXML
    private Button btnAnimacion3D;

    @FXML
    private Button btnAnimacionControlada;

    @FXML
    private Label lblIntroduccion;

    private void cargarEscena (String rutaFXML) {
        try {
            Node vista = FXMLLoader.load(getClass().getResource(rutaFXML));
            anchorPane.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onAnimacion2D(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/animacion2D-view.fxml");
    }

    public void onAnimacion3D(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/animacion3D-view.fxml");
    }

    public void onAnimacionControlada(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/animacionporcomputadora/animacionControladaPorUsuario-view.fxml");
    }
}
