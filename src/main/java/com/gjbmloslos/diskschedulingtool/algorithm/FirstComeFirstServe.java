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
        disk.setHead(DISK_HEAD_DEFAULT);
        setTargetRequest(null);
    }

    @Override
    public void performOperation() {
        if (targetRequest == null) {
            // No current address to look for

            targetRequest = requestQueue.remove();
            System.out.println("[INFO] Next Request Scheduled: " + targetRequest.toString() + " " + timestamp());

        } else {
            // Has current address to look for

            int targetRequestAddress = targetRequest.getRequestAddress();

            if (targetRequestAddress > disk.getHead()) {
                // Move head upwards
                disk.incrementHead();
            } else if (targetRequestAddress < disk.getHead()) {
                // Move head downwards
                disk.decrementHead();
            } else {
                // Completed disk request
                System.out.println("[INFO] Completed Request " + targetRequest.toString() + timestamp());
                targetRequest = null;
            }

        }
    }
}
