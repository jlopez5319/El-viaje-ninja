module org.example.elviaje_del_ninja {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens org.example.elviaje_del_ninja.app to javafx.fxml;
    opens org.example.elviaje_del_ninja.controller to javafx.fxml;
    opens org.example.elviaje_del_ninja.model to javafx.base;

    exports org.example.elviaje_del_ninja.app;
    exports org.example.elviaje_del_ninja.controller;
    exports org.example.elviaje_del_ninja.model;
}
