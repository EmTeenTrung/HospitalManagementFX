module com.mycompany.hospitalmanagementfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.base;

    opens com.mycompany.hospitalmanagementfx to javafx.fxml;
    exports com.mycompany.hospitalmanagementfx;
}
