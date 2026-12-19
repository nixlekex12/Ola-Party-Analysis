package com.bykv.vk.openvk.component.video.pvs.icD;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
class so {
    private final RandomAccessFile pvs;

    static class pvs extends Exception {
        pvs(Throwable r1) {
            super(r1);
        }
    }

    so(File r2, String r3) throws pvs {
        this.pvs = new RandomAccessFile(r2, r3);     // Catch: FileNotFoundException -> L5
        return;
    L5:
        e = move-exception;
        throw new pvs(e);
    }

    int pvs(byte[] r2) throws pvs {
        return this.pvs.read(r2);
    L4:
        e = move-exception;
        throw new pvs(e);
    }

    void pvs() {
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(this.pvs);
    }

    void pvs(long r2) throws pvs {
        this.pvs.seek(r2);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new pvs(e);
    }

    void pvs(byte[] r2, int r3, int r4) throws pvs {
        this.pvs.write(r2, r3, r4);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new pvs(e);
    }
}
