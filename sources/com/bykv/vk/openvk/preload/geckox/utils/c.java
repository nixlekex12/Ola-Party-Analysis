package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static String a(InputStream r4) {
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L14
        BufferedReader r2 = new BufferedReader(new InputStreamReader(r4));     // Catch: Throwable -> L14
    L35:
        String r3 = r2.readLine();     // Catch: Throwable -> L23
        if (r3 == null) goto L7;
        r1.append(r3);     // Catch: Throwable -> L23
        goto L35
    L7:
        String r0 = r1.toString();     // Catch: Throwable -> L23
        r2.close();     // Catch: Throwable -> L10
    L11:
        if (r4 != null) goto L31;
    L13:
        return r0;
    L31:
        r4.close();     // Catch: Throwable -> L22
    L15:
        if (r2 != null) goto L25;
    L19:
        if (r4 != null) goto L29;
    L21:
        return null;
    L29:
        r4.close();     // Catch: Throwable -> L24
        goto L21
    L25:
        r2.close();     // Catch: Throwable -> L18
    L14:
        r2 = null;
        goto L15
    }

    public static void a(InputStream r3, OutputStream r4) throws IOException {
        BufferedInputStream r0 = new BufferedInputStream(r3);
        BufferedOutputStream r5 = new BufferedOutputStream(r4);
        byte[] r6 = new byte[Segment.SHARE_MINIMUM];
    L3:
        int r1 = r0.read(r6);
        if (r1 == (-1)) goto L6;
        r5.write(r6, 0, r1);
        goto L3
    L6:
        r5.flush();
    }

    public static boolean a(File r4) {
        if (r4 != null) goto L5;
    L9:
        return true;
    L5:
        if (r4.exists() == false) goto L9;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"delete file，pid:", Integer.valueOf(Process.myPid()), ", thread:", Thread.currentThread().toString(), ", file:" + r4.getAbsolutePath()});
        return d(r4);
    }

    public static List<File> b(File r5) {
        if (r5.exists() == true) goto L5;
    L18:
        return null;
    L5:
        if (r5.isDirectory() == false) goto L18;
        File[] r6 = r5.listFiles();
        if (r6 == null) goto L18;
        if (r6.length == 0) goto L18;
        List<File> r7 = Arrays.asList(r6);
        final HashMap r0 = new HashMap();
        Iterator<File> r1 = r7.iterator();
    L14:
        if (r1.hasNext() == false) goto L16;
        File r2 = r1.next();
        r0.put(r2, Long.valueOf(r2.lastModified()));
        goto L14
    L16:
        Collections.sort(r7, new AnonymousClass1(r0));
        return r7;
    }

    public static boolean c(File r5) {
        if (r5.isDirectory() == false) goto L12;
        String[] r0 = r5.list();
        int r2 = 0;
    L6:
        if (r2 >= r0.length) goto L12;
        if (c(new File(r5, r0[r2])) == false) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return false;
    L12:
        return r5.delete();
    }

    private static boolean d(File r7) {
        if (r7 != null) goto L5;
    L26:
        return true;
    L5:
        if (r7.exists() == false) goto L26;
        if (r7.isDirectory() == false) goto L20;
        File[] r1 = r7.listFiles();
        if (r1 == null) goto L20;
        int r3 = r1.length;
        int r4 = 0;
        boolean r5 = true;
    L12:
        if (r4 >= r3) goto L21;
        File r6 = r1[r4];
        if (r5 == true) goto L16;
    L18:
        r5 = false;
    L19:
        r4 = r4 + 1;
        goto L12
    L16:
        if (d(r6) == false) goto L18;
        r5 = true;
    L21:
        if (r5 == true) goto L23;
    L25:
        return false;
    L23:
        if (r7.delete() == false) goto L25;
        return true;
    L20:
        r5 = true;
        goto L21
    }
}
