package com.hiyo.hgimage.webpanim.webpanim.decoder;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
class h {
    static int a(int r0, int r1, int r2, int r3) {
        int r4 = Math.min(r1 / r3, r0 / r2);
        if (r4 != 0) goto L5;
        int r5 = 0;
    L6:
        int r6 = Math.max(1, r5);
        com.bumptech.glide.util.m.u("Utils", 2);
        return r6;
    L5:
        r5 = Integer.highestOneBit(r4);
        goto L6
    }

    static byte[] b(InputStream r4) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(16384);
        byte[] r1 = new byte[16384];     // Catch: IOException -> L10
    L4:
        int r2 = r4.read(r1);     // Catch: IOException -> L10
        if (r2 == (-1)) goto L7;
        r0.write(r1, 0, r2);     // Catch: IOException -> L10
        goto L4
    L7:
        r0.flush();     // Catch: IOException -> L10
        return r0.toByteArray();
    L10:
        e = move-exception;
        if (com.bumptech.glide.util.m.u("Utils", 5) == false) goto L19;
        Log.w("Utils", "Error reading data from stream", e);
        return null;
    L19:
        return null;
    }
}
