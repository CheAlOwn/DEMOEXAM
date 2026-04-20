module com.chealown.oooshoes {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.chealown.oooshoes to javafx.fxml;
    exports com.chealown.oooshoes;
}