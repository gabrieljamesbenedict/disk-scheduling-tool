package com.gjbmloslos.diskschedulingtool.algorithm;

import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import lombok.extern.flogger.Flogger;

import java.util.ArrayList;

import static com.gjbmloslos.diskschedulingtool.DiskSchedulingController.timestamp;

public class ShortestSeekTimeFirst extends SchedulingAlgorithm {

    ArrayList<DiskRequest> requestArrayList;
    VBox logger;

    public ShortestSeekTimeFirst(Disk disk, VBox logger) {
        super(disk);
        requestArrayList = (ArrayList<DiskRequest>) disk.getRequestCollection();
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
        targetRequest = requestArrayList.stream()
                .sorted(
                        (a, b) -> Math.abs(a.getRequestAddress()-disk.getHead()) - Math.abs(b.getRequestAddress()-disk.getHead())
                ).toList().get(0);
        requestArrayList.remove(targetRequest);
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
        logger.getChildren().add(new Label("[INFO] Completed Request " + targetRequest.toString() + timestamp()));
        DiskRequest dr = targetRequest;
        targetRequest = null;
        return dr;
    }

}
