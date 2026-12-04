module org.example.elviaje_del_ninja {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.elviaje_del_ninja to javafx.fxml;
    exports org.example.elviaje_del_ninja;
}