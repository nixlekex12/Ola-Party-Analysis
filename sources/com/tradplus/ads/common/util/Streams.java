package com.tradplus.ads.common.util;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class Streams {
    public Streams() {
    }

    public static void closeStream(Closeable r0) {
        if (r0 != null) goto L7;
        return;
    L7:
        r0.close();     // Catch: IOException -> L6
        return;
    }

    public static void copyContent(InputStream r3, OutputStream r4) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L10;
        byte[] r0 = new byte[16384];
    L5:
        int r1 = r3.read(r0);
        if (r1 == (-1)) goto L8;
        r4.write(r0, 0, r1);
        goto L5
    L8:
        return;
    L10:
        throw new IOException("Unable to copy from or to a null stream.");
    }

    public static void copyContent(InputStream r6, OutputStream r7, long r8) {
        if (r6 == null) goto L14;
        if (r7 == null) goto L14;
        byte[] r0 = new byte[16384];
        long r1 = 0;
    L5:
        int r3 = r6.read(r0);
        if (r3 == (-1)) goto L12;
        r1 = r1 + ((long) r3);
        if (r1 >= r8) goto L11;
        r7.write(r0, 0, r3);
        goto L5
    L11:
        throw new IOException("Error copying content: attempted to copy " + r1 + " bytes, with " + r8 + " maximum.");
    L12:
        return;
    L14:
        throw new IOException("Unable to copy from or to a null stream.");
    }

    public static void readStream(InputStream r4, byte[] r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        int r2 = r4.read(r5, r1, r0);
        if (r2 == (-1)) goto L7;
        r1 = r1 + r2;
        r0 = r0 - r2;
        if (r0 > 0) goto L3;
        return;
    }
}
