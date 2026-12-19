package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class sUS {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.sUS$1, reason: invalid class name */
    static class AnonymousClass1 implements Comparator<File> {
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(File r1, File r2) {
            throw null;
        }
    }

    private static final class pvs implements Comparator<File> {
        private pvs() {
        }

        /* synthetic */ pvs(AnonymousClass1 r1) {
            this();
        }

        private int pvs(long r2, long r4) {
            if (r2 >= r4) goto L6;
            return -1;
        L6:
            if (r2 != r4) goto L9;
            return 0;
        L9:
            return 1;
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(File r1, File r2) {
            return pvs(r1, r2);
        }

        public int pvs(File r3, File r4) {
            return pvs(r3.lastModified(), r4.lastModified());
        }
    }

    public static byte[] Jd(File r7) {
        if (r7 != null) goto L5;
    L24:
        return null;
    L5:
        if (r7.isFile() == false) goto L24;
        if (r7.exists() == false) goto L24;
        if (r7.canRead() == false) goto L24;
        if (r7.length() <= 0) goto L24;
        Long r1 = Long.valueOf(r7.length());     // Catch: Throwable -> L21
        FileInputStream r2 = new FileInputStream(r7);     // Catch: Throwable -> L21
        byte[] r8 = new byte[r1.intValue()];     // Catch: Throwable -> L20
        if (r2.read(r8) != r1.longValue()) goto L33;
        r2.close();     // Catch: Throwable -> L25
    L17:
        return r8;
    L33:
        r2.close();     // Catch: Throwable -> L26
    L22:
        if (r2 == null) goto L24;
    L21:
        r2 = null;
        goto L22
    }

    private static void NB(File r6) throws IOException {
        long r0 = r6.length();
        if (r0 != 0) goto L6;
        sUS(r6);
        return;
    L6:
        RandomAccessFile r2 = null;
        RandomAccessFile r3 = new RandomAccessFile(r6, "rwd");     // Catch: Throwable -> L13
        long r1 = r0 - 1;
        r3.seek(r1);     // Catch: Throwable -> L12
        byte r7 = r3.readByte();     // Catch: Throwable -> L12
        r3.seek(r1);     // Catch: Throwable -> L12
        r3.write(r7);     // Catch: Throwable -> L12
        r3.close();
        return;
    L12:
        r2 = r3;
    L14:
        if (r2 == null) goto L21;
        r2.close();
        return;
    }

    private static String icD(Context r1) {
        if (r1 != null) goto L5;
        return null;
    L5:
        File r2 = r1.getCacheDir();
        if (r2 != null) goto L9;
        return null;
    L9:
        return r2.getPath();
    }

    public static void icD(File r5) throws IOException {
        if (r5.exists() == false) goto L10;
        Ju.pvs("splashLoadAd", "update file modify time");
        long r0 = System.currentTimeMillis();
        if (r5.setLastModified(r0) == true) goto L11;
        NB(r5);
        if (r5.lastModified() >= r0) goto L12;
        new Date(r5.lastModified()).toString();
        r5.getAbsolutePath();
        return;
    L12:
        return;
    L11:
        return;
    }

    public static File pvs(Context r1, boolean r2, String r3) {
        String r0 = r1.getCacheDir().getAbsolutePath();
        if (r2 == false) goto L5;
        r3 = pvs(r1) + "-" + r3;
    L5:
        if (r0 == null) goto L9;
        String r4 = File.separator;
        if (r0.endsWith(r4) == true) goto L9;
        r0 = r0 + r4;
    L9:
        File r5 = new File(r0 + r3);
        if (r5.exists() == true) goto L12;
        r5.mkdirs();
    L12:
        return r5;
    }

    public static File pvs(Context r1, boolean r2, String r3, String r4) {
        String r0 = icD(r1);
        if (r2 == false) goto L5;
        r3 = pvs(r1) + "-" + r3;
    L5:
        if (r0 == null) goto L9;
        String r5 = File.separator;
        if (r0.endsWith(r5) == true) goto L9;
        r0 = r0 + r5;
    L9:
        String r6 = r0 + r3;
        File r7 = new File(r6);
        if (r7.exists() == true) goto L13;
        r7.mkdirs();
    L13:
        return new File(r6, r4);
    }

    public static String pvs(Context r2) {
        String r3 = zM.pvs(r2);
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r3;
    L5:
        if (r3.contains(":") == true) goto L7;
        return r3;
    L7:
        return r3.replace(":", "-");
    }

    public static List<File> pvs(File r2) {
        LinkedList r0 = new LinkedList();
        File[] r3 = r2.listFiles();
        if (r3 == null) goto L6;
        List<File> r1 = Arrays.asList(r3);
        Collections.sort(r1, new pvs(null));
        return r1;
    L6:
        return r0;
    }

    private static void sUS(File r2) throws IOException {
        if (r2.delete() == false) goto L8;
        if (r2.createNewFile() == false) goto L8;
        return;
    L8:
        throw new IOException("Error recreate zero-size file ".concat(String.valueOf(r2)));
    }

    public static void vG(File r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.exists() == true) goto L7;
        return;
    L7:
        if (r5.isFile() == true) goto L26;
        File[] r0 = r5.listFiles();
        if (r0 != null) goto L13;
    L28:
        r5.delete();     // Catch: Throwable -> L25
        return;
    L37:
        return;
    L13:
        if (r0.length <= 0) goto L28;
        int r1 = r0.length;
        int r2 = 0;
    L15:
        if (r2 >= r1) goto L28;
        File r3 = r0[r2];
        if (r3.isDirectory() == false) goto L30;
        vG(r3);
    L20:
        r2 = r2 + 1;
        goto L15
    L30:
        r3.delete();     // Catch: Throwable -> L23
        goto L20
    L26:
        r5.delete();     // Catch: Throwable -> L24
        return;
    }
}
