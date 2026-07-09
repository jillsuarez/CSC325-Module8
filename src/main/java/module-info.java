module com.example.csc325mod8 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.csc325mod8 to javafx.fxml;
    exports com.example.csc325mod8;
}