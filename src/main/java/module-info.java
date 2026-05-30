module com.example.studentrecordmanagement {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.studentrecordmanagement to javafx.fxml;
    exports com.example.studentrecordmanagement;
}