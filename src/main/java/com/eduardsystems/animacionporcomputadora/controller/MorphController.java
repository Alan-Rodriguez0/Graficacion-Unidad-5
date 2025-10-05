package com.eduardsystems.animacionporcomputadora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.MeshView;
import javafx.scene.shape.TriangleMesh;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import java.io.IOException;

public class MorphController {
    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Label lblMorph;

    @FXML
    private Slider slrMorph;

    private TriangleMesh mesh;
    private MeshView meshView;

    // Arrays de puntos (8 vértices * 3 coordenadas)
    private float[] cubePoints;
    private float[] rectPoints;
    private float[] romboPoints;
    private float[] trapPoints;

    @FXML
    private void initialize() {
        // configurar slider (0..1)
        slrMorph.setMin(0);
        slrMorph.setMax(1);
        slrMorph.setValue(0);
        slrMorph.setBlockIncrement(0.01);
        slrMorph.setMajorTickUnit(0.25);
        slrMorph.setShowTickMarks(true);
        slrMorph.setShowTickLabels(true);

        buildShapes();     // crea los arrays de vértices
        buildMeshAndScene(); // crea TriangleMesh, MeshView y SubScene

        // Listener del slider: actualiza la malla según el valor
        slrMorph.valueProperty().addListener((obs, oldVal, newVal) -> {
            double t = newVal.doubleValue();
            updateMesh(t);
        });

        // inicializa etiqueta
        updateMesh(0.0);
    }

    private void buildShapes() {
        // parámetros base (puedes ajustar)
        float h = 200f;
        float dCube = 200f;

        // CUBO (ancho = 200)
        float cubeHalf = 100f;
        cubePoints = createBoxPoints(cubeHalf, cubeHalf, h, dCube, 0f, 0f);

        // RECTÁNGULO / prisma rectangular: más ancho
        float rectHalf = 150f; // ancho total 300
        rectPoints = createBoxPoints(rectHalf, rectHalf, h, 120f, 0f, 0f);

        // ROMBOIDE: mismo ancho, pero la parte superior desplazada en X (shear)
        float romboHalf = 100f;
        float shearTop = 50f; // desplaza la "cara superior" hacia la derecha
        romboPoints = createBoxPoints(romboHalf, romboHalf, h, dCube, shearTop, 0f);

        // TRAPECIO 3D (topo más angosto que la base)
        float trapTopHalf = 60f;   // top más estrecho
        float trapBottomHalf = 100f;
        trapPoints = createBoxPoints(trapTopHalf, trapBottomHalf, h, dCube, 0f, 0f);
    }

    /**
     * Crea los 8 vértices en el orden esperado por las caras definidas en buildMeshAndScene().
     * topHalfWidth: semiancho de la cara superior (desde el centro hacia la derecha)
     * bottomHalfWidth: semiancho de la cara inferior
     * height: altura total
     * depth: profundidad total
     * topOffsetX: desplazamiento X de la cara superior (para shearing)
     * bottomOffsetX: desplazamiento X de la cara inferior
     */
    private float[] createBoxPoints(float topHalfWidth, float bottomHalfWidth, float height, float depth,
                                    float topOffsetX, float bottomOffsetX) {
        float halfH = height / 2f;
        float halfD = depth / 2f;
        float[] pts = new float[8 * 3];

        // indices de vértices (orden fijo):
        // 0: top back left
        // 1: top back right
        // 2: bottom back right
        // 3: bottom back left
        // 4: top front left
        // 5: top front right
        // 6: bottom front right
        // 7: bottom front left

        // 0
        pts[0] = -topHalfWidth + topOffsetX;
        pts[1] = -halfH;
        pts[2] = -halfD;
        // 1
        pts[3] = topHalfWidth + topOffsetX;
        pts[4] = -halfH;
        pts[5] = -halfD;
        // 2
        pts[6] = bottomHalfWidth + bottomOffsetX;
        pts[7] = halfH;
        pts[8] = -halfD;
        // 3
        pts[9] = -bottomHalfWidth + bottomOffsetX;
        pts[10] = halfH;
        pts[11] = -halfD;
        // 4
        pts[12] = -topHalfWidth + topOffsetX;
        pts[13] = -halfH;
        pts[14] = halfD;
        // 5
        pts[15] = topHalfWidth + topOffsetX;
        pts[16] = -halfH;
        pts[17] = halfD;
        // 6
        pts[18] = bottomHalfWidth + bottomOffsetX;
        pts[19] = halfH;
        pts[20] = halfD;
        // 7
        pts[21] = -bottomHalfWidth + bottomOffsetX;
        pts[22] = halfH;
        pts[23] = halfD;

        return pts;
    }

    private void buildMeshAndScene() {

            mesh = new TriangleMesh();
            mesh.getPoints().setAll(cubePoints);
            mesh.getTexCoords().setAll(0, 0);

            int[] faces = {
                    0,0, 1,0, 2,0, 0,0, 2,0, 3,0,
                    1,0, 5,0, 6,0, 1,0, 6,0, 2,0,
                    5,0, 4,0, 7,0, 5,0, 7,0, 6,0,
                    4,0, 0,0, 3,0, 4,0, 3,0, 7,0,
                    4,0, 5,0, 1,0, 4,0, 1,0, 0,0,
                    3,0, 2,0, 6,0, 3,0, 6,0, 7,0
            };
            mesh.getFaces().setAll(faces);

            meshView = new MeshView(mesh);
            PhongMaterial mat = new PhongMaterial(Color.CORNFLOWERBLUE);
            meshView.setMaterial(mat);
            meshView.setCullFace(javafx.scene.shape.CullFace.BACK); // evitar ver caras internas

            // Rotar para ver varias caras
            meshView.getTransforms().addAll(
                    new Rotate(-30, Rotate.X_AXIS), // inclinar hacia abajo
                    new Rotate(30, Rotate.Y_AXIS)   // girar para ver ancho y profundidad
            );

            // luces
            AmbientLight ambient = new AmbientLight(Color.rgb(120, 120, 120));
            PointLight point = new PointLight(Color.WHITE);
            point.setTranslateX(-400);
            point.setTranslateY(-300);
            point.setTranslateZ(-400);

            Group root = new Group(meshView, ambient, point);

            SubScene subScene = new SubScene(root, 600, 400, true, SceneAntialiasing.BALANCED);
            PerspectiveCamera camera = new PerspectiveCamera(true);
            camera.setTranslateZ(-900); // alejar más la cámara
            camera.setTranslateY(-50);  // subir un poco
            camera.setNearClip(0.1);
            camera.setFarClip(2000.0);
            camera.setFieldOfView(35);  // FOV más natural
            subScene.setCamera(camera);

            anchorPane.getChildren().add(0, subScene);
            AnchorPane.setTopAnchor(subScene, 0.0);
            AnchorPane.setBottomAnchor(subScene, 0.0);
            AnchorPane.setLeftAnchor(subScene, 0.0);
            AnchorPane.setRightAnchor(subScene, 0.0);

            }

    private void updateMesh(double tTotal) {
        double seg1 = 1.0 / 3.0;
        double seg2 = 2.0 / 3.0;

        float[] from;
        float[] to;
        double localT;
        String labelText;

        if (tTotal <= seg1) {
            localT = (seg1 == 0) ? 0 : (tTotal / seg1);
            from = cubePoints;
            to = rectPoints;
            labelText = "Cubo → Rectángulo: " + Math.round(localT * 100) + "%";
        } else if (tTotal <= seg2) {
            localT = (tTotal - seg1) / (seg2 - seg1);
            from = rectPoints;
            to = romboPoints;
            labelText = "Rectángulo → Romboide: " + Math.round(localT * 100) + "%";
        } else {
            localT = (tTotal - seg2) / (1.0 - seg2);
            from = romboPoints;
            to = trapPoints;
            labelText = "Romboide → Trapecio: " + Math.round(localT * 100) + "%";
        }

        // interpolación punto a punto
        float[] newPoints = new float[from.length];
        for (int i = 0; i < from.length; i++) {
            newPoints[i] = (float) ((1.0 - localT) * from[i] + localT * to[i]);
        }

        // aplicar nuevos puntos a la malla
        mesh.getPoints().setAll(newPoints);

        // actualizar etiqueta
        lblMorph.setText(labelText);
    }

    public void onVolver(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/eduardsystems/animacionporcomputadora/animacion3D-view.FXML"));
        Scene scene = new Scene(root);
        Stage stageActual = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stageActual.setScene(scene);
        stageActual.show();
    }
}
