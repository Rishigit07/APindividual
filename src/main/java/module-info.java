module studentregistration {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    
    opens com.studentregistration to javafx.fxml;
    opens com.studentregistration.controller to javafx.fxml;
    opens com.studentregistration.model to javafx.base;
    
    exports com.studentregistration;
    exports com.studentregistration.controller;
    exports com.studentregistration.model;
}
