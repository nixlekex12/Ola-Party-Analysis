package com.huawei.hms.framework.common;

import android.database.Cursor;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public class IoUtils {
    private static final int BUFF_SIZE = 4096;
    private static final int MAX_SIZE = 16777216;

    private IoUtils() {
    }

    public static void close(Cursor r0) {
        if (r0 == null) goto L5;
        r0.close();
        return;
    }

    public static void closeSecure(Closeable r2) {
        if (r2 != null) goto L10;
        Logger.w("IOUtil", "closeable is null");
        return;
    L10:
        r2.close();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        Logger.w("IOUtil", "closeSecure IOException", e);
    }

    public static void closeSecure(InputStream r0) {
        closeSecure(r0);
    }

    public static void closeSecure(OutputStream r0) {
        closeSecure(r0);
    }

    public static void closeSecure(Reader r0) {
        closeSecure(r0);
    }

    public static void closeSecure(Writer r0) {
        closeSecure(r0);
    }

    public static long copy(InputStream r8, OutputStream r9) throws IOException {
        if (ContextHolder.getAppContext() == null) goto L5;
        String r0 = ContextHolder.getAppContext().getPackageName();
    L6:
        byte[] r1 = new byte[4096];
        long r2 = 0;
    L7:
        int r5 = r8.read(r1);
        if ((-1) == r5) goto L17;
        if (r2 <= 16777216) goto L16;
        if ("com.huawei.health".equals(r0) == true) goto L16;
        throw new IOException("input data too large for byte.");
    L16:
        r9.write(r1, 0, r5);
        r2 = r2 + ((long) r5);
        goto L7
    L17:
        return r2;
    L5:
        r0 = "";
        goto L6
    }

    public static byte[] toByteArray(InputStream r1) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        copy(r1, r0);
        return r0.toByteArray();
    }
}
