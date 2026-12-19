package com.yy.hiyo.applicationroute;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class l {
    public static List<String> a(File r5) throws IOException {
        ArrayList r0 = new ArrayList();
        JarFile r1 = new JarFile(r5);
        Certificate[] r6 = b(r1, r1.getJarEntry("classes.dex"), new byte[Segment.SIZE]);     // Catch: Throwable -> L11 Exception -> L13
        if (r6 == null) goto L9;
        int r2 = r6.length;     // Catch: Throwable -> L11 Exception -> L13
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L9;
        r0.add(c(r6[r3].getEncoded()));     // Catch: Throwable -> L11 Exception -> L13
        r3 = r3 + 1;
        goto L6
    L9:
        r1.close();     // Catch: IOException -> L17
    L29:
    L19:
        return r0;
    L11:
        th = move-exception;
        r1.close();     // Catch: IOException -> L22
    L24:
        throw th;
    L22:
        e = move-exception;
        e.printStackTrace();
    L13:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L11
        r1.close();     // Catch: IOException -> L17
    L17:
        e = move-exception;
        e.printStackTrace();
        goto L19
    }

    private static Certificate[] b(JarFile r3, JarEntry r4, byte[] r5) {
        InputStream r6 = r3.getInputStream(r4);     // Catch: IOException -> L11
    L5:
        if (r6.read(r5, 0, r5.length) != (-1)) goto L5;
        r6.close();     // Catch: IOException -> L11
        if (r4 == null) goto L17;
        return r4.getCertificates();
    L17:
        return null;
    L11:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private static String c(byte[] r7) {
        int r0 = r7.length;
        char[] r1 = new char[r0 * 2];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L14;
        byte r3 = r7[r2];
        int r4 = (r3 >> 4) & 15;
        int r5 = r2 * 2;
        if (r4 < 10) goto L7;
        int r6 = (r4 + 97) - 10;
    L8:
        r1[r5] = (char) r6;
        int r8 = r3 & 15;
        int r9 = r5 + 1;
        if (r8 < 10) goto L11;
        int r10 = (r8 + 97) - 10;
    L12:
        r1[r9] = (char) r10;
        r2 = r2 + 1;
        goto L3
    L11:
        r10 = r8 + 48;
        goto L12
    L7:
        r6 = r4 + 48;
        goto L8
    L14:
        return new String(r1);
    }
}
