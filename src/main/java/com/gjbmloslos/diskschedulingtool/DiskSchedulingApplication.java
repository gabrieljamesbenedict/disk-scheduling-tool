package com.gjbmloslos.diskschedulingtool;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.io.IOException;

public class DiskSchedulingApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(DiskSchedulingApplication.class.getResource("disk-scheduling.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Disk Scheduling Tool");
        stage.setScene(scene);
        stage.setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) {
                try {
                    stop();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        });
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}