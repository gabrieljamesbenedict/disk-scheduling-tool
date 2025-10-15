package com.gjbmloslos.diskschedulingtool.algorithm;

import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Queue;

import static com.gjbmloslos.diskschedulingtool.DiskSchedulingController.timestamp;
import static com.gjbmloslos.diskschedulingtool.config.DiskConfig.DISK_HEAD_DEFAULT;

public class FirstComeFirstServe extends SchedulingAlgorithm {

    ArrayList<DiskRequest> requestQueue;
    VBox logger;

    public FirstComeFirstServe(Disk disk, VBox logger) {
        super(disk);
        requestQueue = (ArrayList<DiskRequest>) disk.getRequestCollection();
        this.logger = logger;
    }

    @Override
    public void performOperation() {
        if (targetRequest == null) {
            fetchNextRequest();
        } else {
            moveToNextRequest();
            if (targetRequest.getRequestAddress() == disk.getHead()) {
                completeRequest();
            }
        }
    }

    @Override
    protected void fetchNextRequest() {
        targetRequest = requestQueue.get(0);
        System.out.println("[INFO] Next Request Scheduled: " + targetRequest.toString() + " " + timestamp());
        logger.getChildren().add(new Label("[INFO] Next Request Scheduled: " + targetRequest.toString() + " " + timestamp()));
    }

    @Override
    protected void moveToNextRequest() {
        if (targetRequest.getRequestAddress() > disk.getHead()) {
            disk.incrementHead();
        } else if (targetRequest.getRequestAddress() < disk.getHead()) {
            disk.decrementHead();
        }
    }

    @Override
    protected DiskRequest completeRequest() {
        System.out.println("[INFO] Completed Request " + targetRequest.toString() + timestamp());
        logger.getChildren().add(new Label("[INFO] Completed Request " + targetRequest.toString() + " " + timestamp()));
        requestQueue.remove(targetRequest);
        DiskRequest dr = targetRequest;
        targetRequest = null;
        return dr;
    }

}
