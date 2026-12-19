package com.heytap.mcssdk.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public class GzipUtil {
    public GzipUtil() {
    }

    public static byte[] compress(String r6) {
        if (r6 == null) goto L42;
        if (r6.length() == 0) goto L42;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        ByteArrayInputStream r1 = new ByteArrayInputStream(r6.getBytes());
        GZIPOutputStream r2 = new GZIPOutputStream(r0);     // Catch: Throwable -> L18 IOException -> L20
    L45:
        byte[] r7 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L16 Throwable -> L32
    L10:
        int r3 = r1.read(r7);     // Catch: IOException -> L16 Throwable -> L32
        if (r3 <= 0) goto L14;
        r2.write(r7, 0, r3);     // Catch: IOException -> L16 Throwable -> L32
        r2.flush();     // Catch: IOException -> L16 Throwable -> L32
        goto L10
    L14:
        r1.close();     // Catch: IOException -> L28
        r2.close();     // Catch: IOException -> L28
        r0.close();     // Catch: IOException -> L28
    L31:
        return r0.toByteArray();
    L16:
        IOException e = e;
    L22:
        LogUtil.e(e);     // Catch: Throwable -> L32
        r1.close();     // Catch: IOException -> L28
        if (r2 == null) goto L26;
        r2.close();     // Catch: IOException -> L28
    L26:
        r0.close();     // Catch: IOException -> L28
    L32:
        Throwable th = th;
    L43:
        r1.close();     // Catch: IOException -> L38
        if (r2 == null) goto L36;
        r2.close();     // Catch: IOException -> L38
    L36:
        r0.close();     // Catch: IOException -> L38
    L40:
        throw th;
    L38:
        e = move-exception;
        e.printStackTrace();
    L28:
        e = move-exception;
        e.printStackTrace();
    L20:
        e = move-exception;
        r2 = null;
        e = e;
    L18:
        th = move-exception;
        r2 = null;
        th = th;
    L42:
        return "".getBytes();
    }

    public static String uncompress(byte[] r6) {
        if (r6 != null) goto L4;
        return "";
    L4:
        if (r6.length == 0) goto L50;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        ByteArrayInputStream r1 = new ByteArrayInputStream(r6);
        GZIPInputStream r7 = null;
        GZIPInputStream r2 = new GZIPInputStream(r1);     // Catch: Throwable -> L18 IOException -> L20
    L44:
        byte[] r8 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L16 Throwable -> L31
    L10:
        int r3 = r2.read(r8);     // Catch: IOException -> L16 Throwable -> L31
        if (r3 <= 0) goto L14;
        r0.write(r8, 0, r3);     // Catch: IOException -> L16 Throwable -> L31
        r0.flush();     // Catch: IOException -> L16 Throwable -> L31
        goto L10
    L14:
        r2.close();     // Catch: IOException -> L27
        r1.close();     // Catch: IOException -> L27
        r0.close();     // Catch: IOException -> L27
    L30:
        return r0.toString();
    L16:
        IOException e = e;
    L22:
        LogUtil.e(e);     // Catch: Throwable -> L31
        if (r2 == null) goto L25;
        r2.close();     // Catch: IOException -> L27
    L25:
        r1.close();     // Catch: IOException -> L27
        r0.close();     // Catch: IOException -> L27
    L31:
        Throwable th = th;
    L32:
        if (0 != 0) goto L42;
    L34:
        r1.close();     // Catch: IOException -> L36
        r0.close();     // Catch: IOException -> L36
    L38:
        throw th;
    L36:
        e = move-exception;
        e.printStackTrace();
        goto L38
    L42:
        r7.close();     // Catch: IOException -> L36
    L20:
        e = move-exception;
        r2 = null;
        e = e;
    L18:
        th = move-exception;
        th = th;
    L27:
        e = move-exception;
        e.printStackTrace();
        goto L30
    L50:
        return "";
    }
}
