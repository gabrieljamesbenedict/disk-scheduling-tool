module com.gjbmloslos.diskschedulingtool {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires java.logging;
    requires java.sql;


    opens com.gjbmloslos.diskschedulingtool to javafx.fxml;
    exports com.gjbmloslos.diskschedulingtool;
}