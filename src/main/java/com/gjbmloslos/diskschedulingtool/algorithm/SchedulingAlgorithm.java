package com.gjbmloslos.diskschedulingtool.algorithm;

import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;
import javafx.scene.layout.VBox;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import static com.gjbmloslos.diskschedulingtool.config.DiskConfig.DISK_HEAD_DEFAULT;
import static com.gjbmloslos.diskschedulingtool.config.DiskConfig.DISK_SIZE;

@NoArgsConstructor
@Data
public abstract class SchedulingAlgorithm {

    Disk disk;
    DiskRequest targetRequest;

    public SchedulingAlgorithm(Disk disk) {
        this.disk = disk;
        disk.setHead(DISK_SIZE/2);
        setTargetRequest(null);
    }

    public DiskRequest performOperation() {
        DiskRequest dr = null;
        if (targetRequest == null) {
            fetchNextRequest();
        } else {
            moveToNextRequest();
            if (targetRequest.getRequestAddress() == disk.getHead()) {
                dr = completeRequest();
            }
        }

        return dr;
    }


    protected abstract void fetchNextRequest();
    protected abstract void moveToNextRequest();
    protected abstract DiskRequest completeRequest();
}