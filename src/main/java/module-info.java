module com.eduardsystems.animacionporcomputadora {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;
    requires java.xml.crypto;
    requires java.management;

    opens com.eduardsystems.animacionporcomputadora to javafx.fxml;
    exports com.eduardsystems.animacionporcomputadora;
    exports com.eduardsystems.animacionporcomputadora.controller;
    opens com.eduardsystems.animacionporcomputadora.controller to javafx.fxml;
    exports com.eduardsystems.animacionporcomputadora.tecnicas;
    opens com.eduardsystems.animacionporcomputadora.tecnicas to javafx.fxml;
}