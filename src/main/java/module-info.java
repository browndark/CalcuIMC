module com.bruno.calcuimc {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.bruno.calcuimc to javafx.fxml;
    exports com.bruno.calcuimc;
    exports com.bruno.calcuimc.model;
    opens com.bruno.calcuimc.model to javafx.fxml;
}