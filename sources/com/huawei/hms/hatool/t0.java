package com.huawei.hms.hatool;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.zip.Deflater;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public final class t0 {
    public static String a(File r6) {
        FileInputStream r2 = null;
        FileInputStream r3 = new FileInputStream(r6);     // Catch: Throwable -> L19 IOException -> L29 FileNotFoundException -> L30
    L33:
        p0 r7 = new p0(Segment.SHARE_MINIMUM);     // Catch: Throwable -> L15 IOException -> L17 FileNotFoundException -> L18
        byte[] r4 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L15 IOException -> L17 FileNotFoundException -> L18
    L5:
        int r5 = r3.read(r4);     // Catch: Throwable -> L15 IOException -> L17 FileNotFoundException -> L18
        if (r5 == (-1)) goto L9;
        r7.a(r4, r5);     // Catch: Throwable -> L15 IOException -> L17 FileNotFoundException -> L18
        goto L5
    L9:
        if (r7.b() != 0) goto L12;
        a(r3);
        return "";
    L12:
        String r8 = new String(r7.a(), "UTF-8");     // Catch: Throwable -> L15 IOException -> L17 FileNotFoundException -> L18
        a(r3);
        return r8;
    L18:
        r2 = r3;
    L17:
        r2 = r3;
    L15:
        th = th;
        r2 = r3;
    L27:
        a(r2);
        throw th;
    L19:
        th = th;
    L24:
        y.f("hmsSdk", "getInfoFromFile(): No files need to be read");     // Catch: Throwable -> L19
        a(r2);
        return "";
    L21:
        y.f("hmsSdk", "getInfoFromFile(): stream.read or new string exception");     // Catch: Throwable -> L19
        a(r2);
        return "";
    }

    public static String a(InputStream r4) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r1 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L10
    L4:
        int r2 = r4.read(r1);     // Catch: Throwable -> L10
        if (r2 == (-1)) goto L7;
        r0.write(r1, 0, r2);     // Catch: Throwable -> L10
        goto L4
    L7:
        String r5 = r0.toString("UTF-8");     // Catch: Throwable -> L10
        a(r0);
        return r5;
    L10:
        th = move-exception;
        a(r0);
        throw th;
    }

    public static void a(Closeable r1) {
        if (r1 == null) goto L9;
        r1.close();     // Catch: IOException -> L5
        return;
    L5:
        y.f("hmsSdk", "closeQuietly(): Exception when closing the closeable!");
        return;
    }

    public static void a(File r3, String r4) {
        FileOutputStream r1 = null;
        FileOutputStream r2 = new FileOutputStream(r3);     // Catch: Throwable -> L10 IOException -> L21 FileNotFoundException -> L22
    L26:
        r2.write(r4.getBytes("UTF-8"));     // Catch: Throwable -> L6 IOException -> L8 FileNotFoundException -> L9
        r2.flush();     // Catch: Throwable -> L6 IOException -> L8 FileNotFoundException -> L9
    L17:
        a(r2);
        return;
    L9:
        r1 = r2;
    L8:
        r1 = r2;
    L6:
        th = th;
        r1 = r2;
    L19:
        a(r1);
        throw th;
    L10:
        th = th;
    L14:
        String r5 = "saveInfoToFile(): No files need to be read";
    L13:
        y.f("hmsSdk", r5);     // Catch: Throwable -> L10
        r2 = r1;
    L12:
        r5 = "saveInfoToFile(): io exc from write info to file!";
        goto L13
    }

    public static void a(OutputStream r1) {
        if (r1 == null) goto L9;
        r1.close();     // Catch: IOException -> L5
        return;
    L5:
        y.f("hmsSdk", "closeStream(): Exception: close OutputStream error!");
        return;
    }

    public static void a(HttpURLConnection r2) {
        r2.getInputStream().close();     // Catch: Exception -> L5
    L6:
        r2.disconnect();
        y.a("hmsSdk", " connHttp disconnect");
        return;
    L5:
        y.f("hmsSdk", "closeQuietly(): Exception when connHttp.getInputStream()!,There may be no network, or no INTERNET permission");
        goto L6
    }

    public static byte[] a(byte[] r4) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        Deflater r1 = new Deflater();
        r1.setInput(r4);
        r1.finish();
        byte[] r5 = new byte[Segment.SHARE_MINIMUM];
    L4:
        if (r1.finished() == true) goto L6;
        r0.write(r5, 0, r1.deflate(r5));
        goto L4
    L6:
        byte[] r6 = r0.toByteArray();
        r1.end();
        a(r0);
        return r6;
    }
}
