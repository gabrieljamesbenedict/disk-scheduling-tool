module com.gjbmloslos.diskschedulingtool {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;


    opens com.gjbmloslos.diskschedulingtool to javafx.fxml;
    exports com.gjbmloslos.diskschedulingtool;
}