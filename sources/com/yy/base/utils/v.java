package com.yy.base.utils;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class v {
    public static byte[] a(InputStream r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if ((r6 instanceof BufferedInputStream) == true) goto L8;
        r6 = new BufferedInputStream(r6);
    L8:
        byte[] r2 = new byte[32768];
        ByteArrayOutputStream r3 = new ByteArrayOutputStream(2048);
    L24:
        int r5 = r6.read(r2, 0, 32768);     // Catch: Throwable -> L16 Exception -> L18
        if (r5 <= 0) goto L13;
        r3.write(r2, 0, r5);     // Catch: Throwable -> L16 Exception -> L18
        goto L24
    L13:
        byte[] r7 = r3.toByteArray();     // Catch: Throwable -> L16 Exception -> L18
        b(r3);
        return r7;
    L18:
        e = move-exception;
        com.yy.base.a.e(e);     // Catch: Throwable -> L16
        b(r3);
        return null;
    L16:
        th = move-exception;
        b(r3);
        throw th;
    }

    public static void b(Closeable r0) {
        if (r0 == null) goto L10;
        r0.close();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.a.e(e);
        return;
    }
}
