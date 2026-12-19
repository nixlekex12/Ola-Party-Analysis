package com.yy.base.utils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class t {
    public static void a(String[] r8, String r9) {
        ZipOutputStream r10 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(r9)));     // Catch: Exception -> L12
        byte[] r1 = new byte[Segment.SHARE_MINIMUM];     // Catch: Exception -> L12
        int r3 = 0;
    L4:
        if (r3 >= r8.length) goto L10;
        BufferedInputStream r5 = new BufferedInputStream(new FileInputStream(r8[r3]), Segment.SHARE_MINIMUM);     // Catch: Exception -> L12
        String r6 = r8[r3];     // Catch: Exception -> L12
        r10.putNextEntry(new ZipEntry(r6.substring(r6.lastIndexOf("/") + 1)));     // Catch: Exception -> L12
    L6:
        int r4 = r5.read(r1, 0, Segment.SHARE_MINIMUM);     // Catch: Exception -> L12
        if (r4 == (-1)) goto L9;
        r10.write(r1, 0, r4);     // Catch: Exception -> L12
        goto L6
    L9:
        r5.close();     // Catch: Exception -> L12
        r3 = r3 + 1;     // Catch: Exception -> L12
        goto L4
    L10:
        r10.close();     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
    }
}
