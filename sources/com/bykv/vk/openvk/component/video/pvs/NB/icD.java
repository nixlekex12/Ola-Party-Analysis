package com.bykv.vk.openvk.component.video.pvs.NB;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    public static File icD(String r2, String r3) {
        File r0 = new File(r2);
        if (r0.isFile() == false) goto L6;
        r0.delete();
    L6:
        if (r0.exists() == true) goto L9;
        r0.mkdirs();
    L9:
        return new File(r0, r3 + ".temp");
    }

    public static long pvs(String r2, String r3) {
        File r0 = vG(r2, r3);
        if (r0.exists() == true) goto L5;
        File r4 = icD(r2, r3);
        if (r4.exists() == true) goto L9;
        return 0;
    L9:
        return r4.length();
    L5:
        return r0.length();
    }

    public static void pvs(RandomAccessFile r2, byte[] r3, int r4, int r5, String r6) throws IOException {
        r2.seek(r4);     // Catch: Throwable -> L5
        r2.write(r3, 0, r5);     // Catch: Throwable -> L5
        return;
    }

    public static File vG(String r1, String r2) {
        File r0 = new File(r1);
        if (r0.isFile() == false) goto L6;
        r0.delete();
    L6:
        if (r0.exists() == true) goto L9;
        r0.mkdirs();
    L9:
        return new File(r0, r2);
    }
}
