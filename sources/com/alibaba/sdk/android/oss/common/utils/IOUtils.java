package com.alibaba.sdk.android.oss.common.utils;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public class IOUtils {
    public IOUtils() {
    }

    public static byte[] readStreamAsBytesArray(InputStream r5) throws IOException {
        if (r5 == null) goto L5;
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
        byte[] r2 = new byte[4096];
    L7:
        int r3 = r5.read(r2);
        if (r3 <= (-1)) goto L10;
        r1.write(r2, 0, r3);
        goto L7
    L10:
        r1.flush();
        safeClose(r1);
        return r1.toByteArray();
    L5:
        return new byte[0];
    }

    public static byte[] readStreamAsBytesArray(InputStream r8, int r9) throws IOException {
        if (r8 == null) goto L5;
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
        byte[] r2 = new byte[4096];
        long r3 = 0;
    L7:
        long r5 = r9;
        if (r3 >= r5) goto L12;
        int r6 = r8.read(r2, 0, Math.min(2048, (int) (r5 - r3)));
        if (r6 <= (-1)) goto L12;
        r1.write(r2, 0, r6);
        r3 = r3 + ((long) r6);
    L12:
        r1.flush();
        safeClose(r1);
        return r1.toByteArray();
    L5:
        return new byte[0];
    }

    public static String readStreamAsString(InputStream r5, String r6) throws IOException {
        if (r5 != null) goto L5;
        return "";
    L5:
        BufferedReader r0 = null;
        StringWriter r1 = new StringWriter();
        char[] r2 = new char[4096];
        BufferedReader r3 = new BufferedReader(new InputStreamReader(r5, r6));     // Catch: Throwable -> L15
    L21:
        int r7 = r3.read(r2);     // Catch: Throwable -> L13
        if (r7 <= 0) goto L10;
        r1.write(r2, 0, r7);     // Catch: Throwable -> L13
        goto L21
    L10:
        String r8 = r1.toString();     // Catch: Throwable -> L13
        safeClose(r5);
        r3.close();
        r1.close();
        return r8;
    L13:
        th = th;
        r0 = r3;
    L16:
        safeClose(r5);
        if (r0 == null) goto L19;
        r0.close();
    L19:
        r1.close();
        throw th;
    L15:
        th = th;
        goto L16
    }

    public static void safeClose(InputStream r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static void safeClose(OutputStream r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }
}
