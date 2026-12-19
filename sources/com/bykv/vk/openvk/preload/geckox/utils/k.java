package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    private static byte[] a;
    private static byte[] b;

    static {
        a = new byte[]{80, 75, 3, 4};
        b = new byte[]{80, 75, 5, 6};
    }

    public static void a(InputStream r8, String r9, String r10) throws Exception {
        Closeable r0 = null;
        String r11 = new File(r9).getCanonicalPath();     // Catch: Throwable -> L53
        ZipInputStream r1 = new ZipInputStream(r8);     // Catch: Throwable -> L53
        boolean r4 = false;
    L58:
        ZipEntry r5 = r1.getNextEntry();     // Catch: Throwable -> L51
        if (r5 == null) goto L42;
        String r6 = r5.getName();     // Catch: Throwable -> L51
        if (r6.startsWith("__MACOSX/") == false) goto L10;
    L15:
        boolean r7 = true;
    L16:
        if (r7 == true) goto L41;
        if (r6.startsWith(r10 + File.separator) == false) goto L40;
        if (r5.isDirectory() == false) goto L26;
        File r12 = new File(r11, r6);     // Catch: Throwable -> L51
        if (r12.getCanonicalPath().startsWith(r11) == false) goto L25;
        r12.mkdirs();     // Catch: Throwable -> L51
        goto L41
    L25:
        throw new RuntimeException("directory traversal, dir:" + r6 + ", channel:" + r10);     // Catch: Throwable -> L51
    L26:
        String r13 = new File(r11, r6).getCanonicalPath();     // Catch: Throwable -> L51
        if (r13.startsWith(r11) == false) goto L38;
        File r14 = new File(r13);     // Catch: Throwable -> L51
        r14.getParentFile().mkdirs();     // Catch: Throwable -> L51
        FileOutputStream r15 = new FileOutputStream(r14);     // Catch: Throwable -> L34
        c.a(r1, r15);     // Catch: Throwable -> L32
        CloseableUtils.close(r15);     // Catch: Throwable -> L51
    L32:
        th = th;
        r0 = r15;
    L35:
        CloseableUtils.close(r0);     // Catch: Throwable -> L51
        throw th;     // Catch: Throwable -> L51
    L34:
        th = th;
        goto L35
    L38:
        throw new RuntimeException("directory traversal, file name:".concat(r6));     // Catch: Throwable -> L51
    L40:
        throw new RuntimeException("the zip package outermost folder is not named by channel channel:".concat(String.valueOf(r10)));     // Catch: Throwable -> L51
    L41:
        r4 = true;
        goto L58
    L10:
        if (r6.equals(".DS_Store") == true) goto L15;
        if (r6.contains("../") == true) goto L15;
        r7 = false;
        goto L16
    L42:
        if (r4 == true) goto L49;
        r8.reset();     // Catch: Throwable -> L51
        if (a(r8) == true) goto L48;
        throw new RuntimeException("not zip file  channel:".concat(String.valueOf(r10)));     // Catch: Throwable -> L51
    L48:
        throw new RuntimeException("unzip file: channel:".concat(String.valueOf(r10)));     // Catch: Throwable -> L51
    L49:
        CloseableUtils.close(r1);
        return;
    L51:
        th = th;
        r0 = r1;
    L54:
        CloseableUtils.close(r0);
        throw th;
    L53:
        th = th;
        goto L54
    }

    private static boolean a(InputStream r4) throws Exception {
        byte[] r1 = new byte[4];     // Catch: Throwable -> L14
        boolean r2 = false;
        if (r4.read(r1, 0, 4) == 4) goto L6;
        CloseableUtils.close(r4);
        return false;
    L6:
        if (Arrays.equals(a, r1) == true) goto L9;
        if (Arrays.equals(b, r1) == true) goto L9;
    L10:
        CloseableUtils.close(r4);
        return r2;
    L9:
        r2 = true;
    L14:
        th = move-exception;
        CloseableUtils.close(r4);
        throw th;
    }
}
