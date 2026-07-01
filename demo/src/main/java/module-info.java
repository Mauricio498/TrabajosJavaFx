module demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens demo.Estudiante to javafx.fxml;
    exports demo.Estudiante;

    opens demo to javafx.fxml;
    exports demo;
}
