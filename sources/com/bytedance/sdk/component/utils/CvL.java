package com.bytedance.sdk.component.utils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class CvL {
    private static boolean icD(File r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.exists() == false) goto L10;
        return r2.isFile();
    L10:
        if (pvs(r2.getParentFile()) == true) goto L15;
        return false;
    L15:
        return r2.createNewFile();
    L14:
        return false;
    }

    private static boolean icD(String r5) {
        if (r5 != null) goto L5;
        return true;
    L5:
        int r1 = r5.length();
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L11;
        if (Character.isWhitespace(r5.charAt(r3)) == false) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    private static File pvs(String r1) {
        if (icD(r1) == false) goto L7;
        return null;
    L7:
        return new File(r1);
    }

    public static List<File> pvs(File r6, File r7, String r8) throws IOException {
        if (r6 == null) goto L34;
        if (r7 == null) goto L53;
        ArrayList r0 = new ArrayList();
        ZipFile r1 = new ZipFile(r6);
        Enumeration<? extends ZipEntry> r9 = r1.entries();
    L31:
        th = move-exception;
        r1.close();
        throw th;
    L8:
        if (icD(r8) == false) goto L19;
    L10:
        if (r9.hasMoreElements() == false) goto L29;
        ZipEntry r10 = r9.nextElement();     // Catch: Throwable -> L31
        String r2 = r10.getName();     // Catch: Throwable -> L31
        if (r2.contains("../") == true) goto L10;
        if (pvs(r7, r0, r1, r10, r2) == true) goto L10;
        r1.close();
        return r0;
    L29:
        r1.close();
        return r0;
    L19:
        if (r9.hasMoreElements() == false) goto L29;
        ZipEntry r3 = r9.nextElement();     // Catch: Throwable -> L31
        String r4 = r3.getName();     // Catch: Throwable -> L31
        if (r4.contains("../") == true) goto L19;
        if (r4.contains(r8) == false) goto L19;
        if (pvs(r7, r0, r1, r3, r4) == true) goto L19;
        r1.close();
        return r0;
    L53:
        return null;
    L34:
        return null;
    }

    public static List<File> pvs(String r1, String r2) throws IOException {
        return pvs(r1, r2, null);
    }

    public static List<File> pvs(String r0, String r1, String r2) throws IOException {
        return pvs(pvs(r0), pvs(r1), r2);
    }

    private static boolean pvs(File r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.exists() == false) goto L9;
        if (r1.isDirectory() == false) goto L15;
        return true;
    L15:
        return false;
    L9:
        if (r1.mkdirs() == false) goto L16;
        return true;
    L16:
        return false;
    }

    private static boolean pvs(File r2, List<File> r3, ZipFile r4, ZipEntry r5, String r6) throws IOException {
        File r0 = new File(r2, r6);
        r3.add(r0);
        if (r5.isDirectory() == false) goto L7;
        return pvs(r0);
    L7:
        if (icD(r0) == true) goto L37;
        return false;
    L37:
        FileOutputStream r7 = new FileOutputStream(r0);     // Catch: Throwable -> L27
        BufferedInputStream r1 = new BufferedInputStream(r4.getInputStream(r5));     // Catch: Throwable -> L25
        BufferedOutputStream r8 = new BufferedOutputStream(r7);     // Catch: Throwable -> L23
        byte[] r9 = new byte[Segment.SIZE];     // Catch: Throwable -> L21
    L15:
        int r10 = r1.read(r9);     // Catch: Throwable -> L21
        if (r10 == (-1)) goto L19;
        r8.write(r9, 0, r10);     // Catch: Throwable -> L21
        goto L15
    L19:
        r1.close();
        r8.close();
        r7.close();
        return true;
    L21:
        Throwable th = th;
    L30:
        if (r1 == null) goto L32;
        r1.close();
    L32:
        if (r8 == null) goto L34;
        r8.close();
    L34:
        if (r7 == null) goto L36;
        r7.close();
    L36:
        throw th;
    L23:
        th = th;
        r8 = null;
    L29:
        th = th;
    L25:
        th = th;
        r8 = null;
        r1 = null;
    L27:
        th = th;
        r8 = null;
        r7 = null;
        r1 = null;
        goto L29
    }
}
