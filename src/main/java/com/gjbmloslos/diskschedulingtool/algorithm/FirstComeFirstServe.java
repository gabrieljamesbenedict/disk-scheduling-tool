package com.gjbmloslos.diskschedulingtool.algorithm;

import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;

import java.util.Queue;

public class FirstComeFirstServe extends SchedulingAlgorithm {

    Queue<DiskRequest> requestQueue;

    FirstComeFirstServe () {
        requestQueue = (Queue<DiskRequest>) disk.getRequestCollection();
        disk.setHead(0);
        setTargetRequest(null);
    }

    @Override
    public void findNextDiskRequest() {
        if (targetRequest == null) {
            // No current address to look for

            targetRequest = requestQueue.remove();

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
                targetRequest = null;
            }

        }
    }
}
