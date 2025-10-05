package com.eduardsystems.animacionporcomputadora.controller;

import javafx.animation.Interpolator;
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
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;

public class InterpolatedRotoscopingController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnPlayPause;

    @FXML
    private Button btnVolver;

    @FXML
    private Label lblInterpolates;

    private Circle circle;
    private Timeline timeline;
    private boolean isPlaying = false;

    @FXML
    public void initialize() {
        circle = new Circle(50, Color.BLUE);
        circle.setCenterX(100);
        circle.setCenterY(150);
        anchorPane.getChildren().add(circle);

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(0),
                        new KeyValue(circle.centerXProperty(), 100, Interpolator.EASE_BOTH),
                        new KeyValue(circle.radiusProperty(), 50, Interpolator.EASE_BOTH)
                ),
                new KeyFrame(Duration.seconds(2),
                        new KeyValue(circle.centerXProperty(), 400, Interpolator.EASE_BOTH),
                        new KeyValue(circle.radiusProperty(), 100, Interpolator.EASE_BOTH)
                )
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.setAutoReverse(true);
    }

    public void onPlayPause(ActionEvent actionEvent) {
        if (isPlaying) {
            timeline.pause();
            btnPlayPause.setText("Play");
        } else {
            timeline.play();
            btnPlayPause.setText("Pause");
        }
        isPlaying = !isPlaying;
    }

    public void onVolver(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/eduardsystems/animacionporcomputadora/animacion2D-view.FXML"));
        Scene scene = new Scene(root);
        Stage stageActual = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stageActual.setScene(scene);
        stageActual.show();
        }
}
