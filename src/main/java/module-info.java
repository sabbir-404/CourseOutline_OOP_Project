module oop.courseoutline {
    requires javafx.controls;
    requires javafx.fxml;


    opens oop.courseoutline to javafx.fxml;
    exports oop.courseoutline;
}