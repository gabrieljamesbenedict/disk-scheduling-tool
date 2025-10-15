package com.gjbmloslos.diskschedulingtool.algorithm;

import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;

import java.util.Queue;

import static com.gjbmloslos.diskschedulingtool.DiskSchedulingController.timestamp;
import static com.gjbmloslos.diskschedulingtool.config.DiskConfig.DISK_HEAD_DEFAULT;

public class FirstComeFirstServe extends SchedulingAlgorithm {

    Queue<DiskRequest> requestQueue;

    public FirstComeFirstServe(Disk disk) {
        super(disk);
        requestQueue = (Queue<DiskRequest>) disk.getRequestCollection();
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
        targetRequest = requestQueue.remove();
        System.out.println("[INFO] Next Request Scheduled: " + targetRequest.toString() + " " + timestamp());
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
    protected void completeRequest() {
        System.out.println("[INFO] Completed Request " + targetRequest.toString() + timestamp());
        targetRequest = null;
    }

}
