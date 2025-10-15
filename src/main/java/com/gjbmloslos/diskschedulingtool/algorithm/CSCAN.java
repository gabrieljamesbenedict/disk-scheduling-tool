package com.gjbmloslos.diskschedulingtool.algorithm;

import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;

import java.util.ArrayList;
import java.util.Iterator;

import static com.gjbmloslos.diskschedulingtool.DiskSchedulingController.timestamp;

public class CSCAN extends SchedulingAlgorithm {

    ArrayList<DiskRequest> requestArrayList;

    public CSCAN(Disk disk) {
        super(disk);
        requestArrayList = (ArrayList<DiskRequest>) disk.getRequestCollection();
    }

    @Override
    public void performOperation() {
        completeRequest();
        moveToNextRequest();
    }

    @Override
    protected void fetchNextRequest() {

    }

    @Override
    protected void moveToNextRequest() {
        disk.incrementHead();
        if (disk.getHead() == disk.getSize()-1) {
            System.out.println("[INFO] Disk Head Reached End of Disk, Moving Back to Address 0 " + timestamp());
            disk.moveHead(0);
        }
    }

    @Override
    protected void completeRequest() {
        Iterator<DiskRequest> it = requestArrayList.iterator();
        while (it.hasNext()) {
            DiskRequest dr = it.next();
            if (dr.getRequestAddress() != disk.getHead()) continue;
            else {
                it.remove();
                requestArrayList.remove(dr);
                System.out.println("[INFO] Completed Request " + dr.toString() + timestamp());
            }
        }
    }

}
