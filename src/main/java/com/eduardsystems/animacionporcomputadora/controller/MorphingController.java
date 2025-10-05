package com.eduardsystems.animacionporcomputadora.controller;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;

public class MorphingController {

    @FXML
    private ImageView imageView1;

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnMorphing;

    @FXML
    private ImageView imageView2;

    @FXML
    private Label lblMorphing;

    private boolean morphDone = false;  // Para alternar el morphing

    public void onMorphing(ActionEvent actionEvent) {

        Timeline timeline;
        if (!morphDone) {
            // Fade out imagen 1 y fade in imagen 2
            timeline = new Timeline(
                    new KeyFrame(Duration.ZERO,
                            new KeyValue(imageView1.opacityProperty(), 1.0),
                            new KeyValue(imageView2.opacityProperty(), 0.0)
                    ),
                    new KeyFrame(Duration.seconds(1),
                            new KeyValue(imageView1.opacityProperty(), 0.0),
                            new KeyValue(imageView2.opacityProperty(), 1.0)
                    )
            );
        } else {
            // Invertir fade para volver al inicio
            timeline = new Timeline(
                    new KeyFrame(Duration.ZERO,
                            new KeyValue(imageView1.opacityProperty(), 0.0),
                            new KeyValue(imageView2.opacityProperty(), 1.0)
                    ),
                    new KeyFrame(Duration.seconds(1),
                            new KeyValue(imageView1.opacityProperty(), 1.0),
                            new KeyValue(imageView2.opacityProperty(), 0.0)
                    )
            );
        }
        morphDone = !morphDone;
        timeline.play();
    }

    public void onVolver(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/eduardsystems/animacionporcomputadora/animacion2D-view.FXML"));
        Scene scene = new Scene(root);
        Stage stageActual = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stageActual.setScene(scene);
        stageActual.show();
    }
}
