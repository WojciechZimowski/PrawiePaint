module org.example.drawingapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.drawingapp to javafx.fxml;
    exports org.example.drawingapp;
}