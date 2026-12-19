package com.xiaomi.push;

import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    public static final String[] a = null;

    static {
        a = new String[]{"jpg", "png", "bmp", "gif", "webp"};
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0062: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:22:0x0062 */
    public static String a(File r6) {
        StringWriter r0 = new StringWriter();
        Closeable r1 = null;
        InputStreamReader r2 = new InputStreamReader(new BufferedInputStream(new FileInputStream(r6)));     // Catch: Throwable -> L14 IOException -> L16
    L26:
        char[] r3 = new char[2048];     // Catch: IOException -> L12 Throwable -> L21
    L6:
        int r4 = r2.read(r3);     // Catch: IOException -> L12 Throwable -> L21
        if (r4 == (-1)) goto L9;
        r0.write(r3, 0, r4);     // Catch: IOException -> L12 Throwable -> L21
        goto L6
    L9:
        String r7 = r0.toString();     // Catch: IOException -> L12 Throwable -> L21
        a(r2);
        a(r0);
        return r7;
    L12:
        e = e;
    L18:
        com.xiaomi.channel.commonutils.logger.b.c("read file :" + r6.getAbsolutePath() + " failure :" + e.getMessage());     // Catch: Throwable -> L21
        a(r2);
        a(r0);
        return null;
    L21:
        th = th;
        r1 = r2;
    L23:
        a(r1);
        a(r0);
        throw th;
    L16:
        e = e;
        r2 = null;
    L14:
        th = th;
        goto L23
    }

    public static void a(Closeable r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    public static void a(File r4, String r5) {
        if (r4.exists() == true) goto L5;
        com.xiaomi.channel.commonutils.logger.b.c("mkdir " + r4.getAbsolutePath());
        r4.getParentFile().mkdirs();
    L5:
        BufferedWriter r0 = null;
        BufferedWriter r1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(r4)));     // Catch: Throwable -> L13 IOException -> L15
        r1.write(r5);     // Catch: Throwable -> L9 IOException -> L11
        a(r1);
    L21:
        return;
    L11:
        e = e;
        r0 = r1;
    L16:
        com.xiaomi.channel.commonutils.logger.b.c("write file :" + r4.getAbsolutePath() + " failure :" + e.getMessage());     // Catch: Throwable -> L13
        a(r0);
    L9:
        th = th;
        r0 = r1;
    L19:
        a(r0);
        throw th;
    L13:
        th = th;
    L15:
        e = e;
        goto L16
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m580a(File r3) {
    L17:
        return false;
    L4:
        if (r3.isDirectory() == false) goto L7;
        return false;
    L7:
        if (r3.exists() == false) goto L10;
        return true;
    L10:
        File r1 = r3.getParentFile();     // Catch: Throwable -> L17
        if (r1.exists() == false) goto L13;
    L15:
        return r3.createNewFile();
    L13:
        if (r1.mkdirs() == true) goto L15;
        return false;
    }

    public static byte[] a(InputStream r5) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r2 = new byte[Segment.SIZE];
    L17:
        int r4 = r5.read(r2, 0, Segment.SIZE);     // Catch: Throwable -> L10 Exception -> L12
        if (r4 <= 0) goto L7;
        r0.write(r2, 0, r4);     // Catch: Throwable -> L10 Exception -> L12
        goto L17
    L7:
        byte[] r1 = r0.toByteArray();     // Catch: Throwable -> L10 Exception -> L12
    L8:
        a(r5);
        a(r0);
        return r1;
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
        r1 = null;
    L10:
        th = move-exception;
        a(r5);
        a(r0);
        throw th;
    }
}
