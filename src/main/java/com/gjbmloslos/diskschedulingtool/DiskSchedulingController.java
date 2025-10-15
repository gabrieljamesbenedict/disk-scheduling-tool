package com.gjbmloslos.diskschedulingtool;

import com.gjbmloslos.diskschedulingtool.algorithm.*;
import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Random;

import static com.gjbmloslos.diskschedulingtool.config.DiskConfig.DISK_SIZE;
import static com.gjbmloslos.diskschedulingtool.config.DiskConfig.REQUEST_AMOUNT;

public class DiskSchedulingController {

    @FXML
    VBox DiskRequestContainer;
    @FXML
    ComboBox<String> algorithmPicker;
    @FXML
    TextField reqAmount;
    @FXML
    VBox logger;

    Collection<DiskRequest> diskRequestCollection = new ArrayList<>();

    public static int time = 0;
    public static String timestamp() {
        return "(" +time + "s)";
    }

    Disk disk;
    SchedulingAlgorithm algorithm;

    @FXML
    public void initialize() {

        algorithmPicker.getItems().addAll("FCFS", "SSTF", "SCAN", "CSCAN");
        disk = new Disk(DISK_SIZE);
        disk.setRequestCollection(new ArrayList<>());

    }

    @FXML
    public void generateDiskRequests() {
        time = 0;
        logger.getChildren().clear();
        diskRequestCollection.clear();

        int amount = Integer.parseInt(reqAmount.getText());
        DiskRequestContainer.getChildren().clear();
        System.out.println("[INFO] Cleared All Disk Requests " + timestamp());
        //logger.getChildren().add(new Label("[INFO] Cleared All Disk Requests " + timestamp()));
        Random rand = new Random();
        for (int i = 0 ; i < amount; i++) {
            DiskRequest dr = new DiskRequest(i, rand.nextInt(disk.getSize()));
            disk.getRequestCollection().add(dr);
            System.out.println("[INFO] Created New Request: " + dr.toString() + " " + timestamp());
            //logger.getChildren().add(new Label("[INFO] Created New Request: " + dr.toString() + " " + timestamp()));
            DiskRequestContainer.getChildren().add(new Label(dr.toString()));

            diskRequestCollection.add(dr);
        }
    }

    @FXML
    public void startAlgorithm() {

        String result = "";

        time = 0;
        logger.getChildren().clear();
        disk.setRequestCollection(new ArrayList<>(diskRequestCollection));

        switch(algorithmPicker.getSelectionModel().getSelectedItem()) {
            case "FCFS" -> {
                algorithm = new FirstComeFirstServe(disk, logger);
            }
            case "SSTF" -> {
                algorithm = new ShortestSeekTimeFirst(disk, logger);
            }
            case "SCAN" -> {
                algorithm = new SCAN(disk, logger);
            }
            case "CSCAN" -> {
                algorithm = new CSCAN(disk, logger);
            }
            default -> {
                System.out.println("[FATAL] Unknown Algorithm Chosen " + timestamp());
                return;
            }
        }


        while (disk.hasDiskRequests()) {
            DiskRequest completed = algorithm.performOperation();
            if (completed != null) result += "Request#"+completed.getId() + " -> ";
            time++;
        }
        result += "Done\nTotal Seek Time: " + time;

        System.out.println("[INFO] Completed All Requests " + timestamp());
        System.out.println(result);
        logger.getChildren().add(new Label("[INFO] Completed All Requests " + timestamp()));
        logger.getChildren().add(new Label(result));
    }

}