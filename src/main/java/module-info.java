module SistemaBancario3A {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;
    opens com.proyecto to javafx.fxml;
    opens com.proyecto.controllers to javafx.fxml;
    opens com.proyecto.models to javafx.base;
    exports com.proyecto;
}
