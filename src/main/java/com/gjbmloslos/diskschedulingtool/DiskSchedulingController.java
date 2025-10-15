package com.gjbmloslos.diskschedulingtool;

import com.gjbmloslos.diskschedulingtool.algorithm.*;
import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;
import javafx.fxml.FXML;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Random;

import static com.gjbmloslos.diskschedulingtool.config.DiskConfig.DISK_SIZE;
import static com.gjbmloslos.diskschedulingtool.config.DiskConfig.REQUEST_AMOUNT;

public class DiskSchedulingController {

    public static int time = 0;
    public static String timestamp() {
        return "(" +time + "s)";
    }

    Disk disk;
    SchedulingAlgorithm algorithm;

    @FXML
    public void initialize() {

        String algorithmChosen = "CSCAN";

        disk = new Disk(DISK_SIZE);
        switch(algorithmChosen) {
            case "FCFS" -> {
                disk.setRequestCollection(new ArrayDeque<>());
                algorithm = new FirstComeFirstServe(disk);
            }
            case "SSTF" -> {
                disk.setRequestCollection(new ArrayList<>());
                algorithm = new ShortestSeekTimeFirst(disk);
            }
            case "SCAN" -> {
                disk.setRequestCollection(new ArrayList<>());
                algorithm = new SCAN(disk);
            }
            case "CSCAN" -> {
                disk.setRequestCollection(new ArrayList<>());
                algorithm = new CSCAN(disk);
            }
            default -> {
                System.out.println("[FATAL] Unknown Algorithm Chosen " + timestamp());
                return;
            }
        }

        Random rand = new Random();
        for (int i = 0 ; i < REQUEST_AMOUNT; i++) {
            DiskRequest dr = new DiskRequest(i, rand.nextInt(disk.getSize()));
            disk.getRequestCollection().add(dr);
            System.out.println("[INFO] Created New Request: " + dr.toString() + " " + timestamp());
        }


        while (disk.hasDiskRequests()) {
            algorithm.performOperation();
            time++;
        }

        System.out.println("[INFO] Completed All Requests " + timestamp());

    }

}