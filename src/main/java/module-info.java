module com.example.debut {
    // On ne garde que les modules présents dans ton pom.xml
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.kordamp.bootstrapfx.core;

    // Autorise JavaFX à accéder à tes fichiers
    opens com.example.debut to javafx.fxml;
    opens com.example.debut.model to javafx.base;

    exports com.example.debut;
}