package com.gjbmloslos.diskschedulingtool;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DiskSchedulingController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}