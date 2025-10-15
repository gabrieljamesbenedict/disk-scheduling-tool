package com.gjbmloslos.diskschedulingtool.disk;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Collection;

@NoArgsConstructor
public class Disk {

    @Getter @Setter int head;
    @Getter @Setter int size;

    @Getter @Setter Collection<DiskRequest> requestCollection;

    public void incrementHead () {
        head++;
        if (head >= size) head = 0;
    }

    public void decrementHead() {
        head--;
        if (head < 0) head = size-1;
    }

    public void moveHead(int position) {
        if (position < 0 || position >= size) {
            System.out.println("Move Head Error: Out of disk size bounds.");
            return;
        }
        setHead(position);
    }
}
