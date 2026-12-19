package com.yy.hiidostatis.inner.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static final String a(String r7) {
        File r3 = new File(r7);     // Catch: Throwable -> L20
        if (r3.exists() == true) goto L6;
        return null;
    L6:
        FileInputStream r8 = new FileInputStream(r3);     // Catch: Throwable -> L20
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();     // Catch: Throwable -> L19
        byte[] r5 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L30
    L10:
        int r6 = r8.read(r5);     // Catch: Throwable -> L30
        if (r6 == (-1)) goto L13;
        r4.write(r5, 0, r6);     // Catch: Throwable -> L30
        goto L10
    L13:
        String r2 = new String(r4.toByteArray(), "UTF-8").trim();     // Catch: Throwable -> L30
        r8.close();     // Catch: IOException -> L16
        r4.close();     // Catch: IOException -> L16
    L18:
        return r2;
    L16:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("FileUtil", e.getMessage(), new Object[0]);
    L21:
        if (r8 != null) goto L31;
    L25:
        if (r4 == null) goto L29;
        r4.close();     // Catch: IOException -> L23
    L23:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("FileUtil", e.getMessage(), new Object[0]);
    L29:
        return null;
    L31:
        r8.close();     // Catch: IOException -> L23
    L19:
        r4 = null;
    L20:
        r8 = null;
        r4 = null;
        goto L21
    }

    public static final void b(String r4, String r5) {
        FileOutputStream r2 = null;
        File r3 = new File(r4);     // Catch: Throwable -> L13
        if (r3.getParentFile().exists() == true) goto L6;
        r3.getParentFile().mkdir();     // Catch: Throwable -> L13
    L6:
        FileOutputStream r6 = new FileOutputStream(r3);     // Catch: Throwable -> L13
        r6.write(r5.getBytes("UTF-8"));     // Catch: Throwable -> L12
        r6.flush();     // Catch: Throwable -> L12
        r6.close();     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("FileUtil", th.getMessage(), new Object[0]);
        return;
    L12:
        r2 = r6;
    L14:
        if (r2 == null) goto L29;
        r2.close();     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("FileUtil", th.getMessage(), new Object[0]);
        return;
    }

    public static boolean c(String r2, String r3) {
        PrintWriter r0 = null;
        PrintWriter r1 = new PrintWriter(r2);     // Catch: Throwable -> L7
        r1.print(r3);     // Catch: Throwable -> L6
        r1.flush();     // Catch: Throwable -> L6
        r1.close();
        return true;
    L6:
        r0 = r1;
    L8:
        if (r0 == null) goto L10;
        r0.close();
    L10:
        return false;
    }
}
