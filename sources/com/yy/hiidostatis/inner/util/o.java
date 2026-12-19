package com.yy.hiidostatis.inner.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class o {
    private static void a(String r7, String r8, ZipOutputStream r9) throws Exception {
        if (r9 != null) goto L5;
        return;
    L5:
        File r1 = new File(r7 + r8);
        FileInputStream r2 = null;
    L31:
        th = th;
    L32:
        if (r2 != null) goto L40;
    L37:
        throw th;
    L40:
        r2.close();     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);
        goto L37
    L7:
        if (r1.isFile() == false) goto L17;
        ZipEntry r10 = new ZipEntry(r8);     // Catch: Throwable -> L31
        FileInputStream r11 = new FileInputStream(r1);     // Catch: Throwable -> L31
        r9.putNextEntry(r10);     // Catch: Throwable -> L15
        byte[] r12 = new byte[100000];     // Catch: Throwable -> L15
    L10:
        int r3 = r11.read(r12);     // Catch: Throwable -> L15
        if (r3 == (-1)) goto L13;
        r9.write(r12, 0, r3);     // Catch: Throwable -> L15
        goto L10
    L13:
        r11.close();     // Catch: Throwable -> L15
        r9.closeEntry();     // Catch: Throwable -> L15
        r2 = r11;
    L25:
        if (r2 == null) goto L47;
        r2.close();     // Catch: Throwable -> L28
        return;
    L28:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);
        return;
    L47:
        return;
    L15:
        th = th;
        r2 = r11;
        goto L32
    L17:
        String[] r4 = r1.list();     // Catch: Throwable -> L31
        if (r4.length > 0) goto L20;
        r9.putNextEntry(new ZipEntry(r8 + File.separator));     // Catch: Throwable -> L31
        r9.closeEntry();     // Catch: Throwable -> L31
    L20:
        int r5 = 0;
    L22:
        if (r5 >= r4.length) goto L25;
        a(r7, r8 + File.separator + r4[r5], r9);     // Catch: Throwable -> L31
        r5 = r5 + 1;
        goto L22
    }

    public static void b(String r2, String r3) throws Exception {
        ZipOutputStream r0 = new ZipOutputStream(new FileOutputStream(r3));
        File r4 = new File(r2);
        a(r4.getParent() + File.separator, r4.getName(), r0);
        r0.finish();
        r0.close();
    }
}
