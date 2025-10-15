package com.gjbmloslos.diskschedulingtool.algorithm;

import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import static com.gjbmloslos.diskschedulingtool.config.DiskConfig.DISK_HEAD_DEFAULT;

@NoArgsConstructor
@Data
public abstract class SchedulingAlgorithm {

    Disk disk;
    DiskRequest targetRequest;

    public SchedulingAlgorithm(Disk disk) {
        this.disk = disk;
        disk.setHead(DISK_HEAD_DEFAULT);
        setTargetRequest(null);
    }

    public abstract void performOperation();
    protected abstract void fetchNextRequest();
    protected abstract void moveToNextRequest();
    protected abstract void completeRequest();
}