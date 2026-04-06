module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires java.desktop;
    requires atlantafx.base;
    requires jbcrypt;

    opens com.example.demo to javafx.fxml;
    exports com.example.demo;
}