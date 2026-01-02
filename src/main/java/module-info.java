module com.hamza.customannotation {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.hamza.customannotation to javafx.fxml;
    exports com.hamza.customannotation;
}