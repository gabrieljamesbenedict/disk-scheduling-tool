package com.gjbmloslos.diskschedulingtool.algorithm;

import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;

import java.util.ArrayList;
import java.util.Iterator;

import static com.gjbmloslos.diskschedulingtool.DiskSchedulingController.timestamp;

public class SCAN extends SchedulingAlgorithm {

    ArrayList<DiskRequest> requestArrayList;
    boolean direction = true;

    public SCAN(Disk disk) {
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
        if (direction) {
            disk.incrementHead();
            if (disk.getHead() == disk.getSize()-1) {
                System.out.println("[INFO] Disk Head Direction Changed to Right" + timestamp());
                direction = false;
            }
        } else {
            disk.decrementHead();
            if (disk.getHead() == 0) {
                System.out.println("[INFO] Disk Head Direction Changed to Left" + timestamp());
                direction = true;
            }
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
