package com.gjbmloslos.diskschedulingtool.algorithm;

import com.gjbmloslos.diskschedulingtool.disk.Disk;
import com.gjbmloslos.diskschedulingtool.disk.DiskRequest;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
public abstract class SchedulingAlgorithm {

    @Getter
    @Setter
    Disk disk;

    @Getter
    @Setter
    DiskRequest targetRequest;

    public abstract void performOperation();

    public SchedulingAlgorithm(Disk disk) {
        this.disk = disk;
    }
}