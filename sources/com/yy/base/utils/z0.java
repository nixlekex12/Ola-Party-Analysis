package com.yy.base.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public class z0 {
    private static String a(byte[] r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return b(r2, 0, r2.length);
    }

    private static String b(byte[] r4, int r5, int r6) {
        if (r4 == null) goto L14;
        if (r5 < 0) goto L19;
        if (r6 < 0) goto L20;
        StringBuilder r0 = new StringBuilder(r6 * 2);
        int r7 = r6 + r5;
    L7:
        if (r5 >= r7) goto L13;
        String r1 = Integer.toHexString(r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r1.length() != 1) goto L11;
        r1 = "0" + r1;
    L11:
        r0.append(r1);
        r5 = r5 + 1;
        goto L7
    L13:
        return r0.toString();
    L20:
        return null;
    L19:
        return null;
    L14:
        return null;
    }

    private static String c(byte[] r5) {
        if (r5 != null) goto L4;
        return null;
    L4:
        if (r5.length == 0) goto L20;
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L8:
        if (r1 >= r5.length) goto L14;
        String r2 = Integer.toHexString(r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r2.length() != 1) goto L12;
        r0.append('0');
    L12:
        r0.append(r2);
        r1 = r1 + 1;
        goto L8
    L14:
        return r0.toString();
    L20:
        return null;
    }

    private static String d(String r2, String r3) {
        if (r2 != null) goto L5;
        return "";
    L5:
        if (r2.length() == 0) goto L21;
        if (r3 != null) goto L8;
        return "";
    L8:
        if (r3.length() == 0) goto L23;
        MessageDigest r4 = MessageDigest.getInstance(r3);     // Catch: Exception -> L12
        r4.update(r2.getBytes("UTF-8"));     // Catch: Exception -> L12
        String r5 = c(r4.digest());     // Catch: Exception -> L12
    L14:
        if (r5 != null) goto L17;
        return "";
    L17:
        return r5;
    L12:
        e = move-exception;
        com.yy.base.a.c("SHAUtils", "digest error! " + e.toString(), new Object[0]);
        r5 = "";
        goto L14
    L23:
        return "";
    L21:
        return "";
    }

    public static String e(File r9) throws IOException {
        String r1 = null;
        if (r9 != null) goto L5;
    L24:
        return null;
    L5:
        if (r9.exists() == false) goto L24;
        FileInputStream r2 = new FileInputStream(r9);
        MappedByteBuffer r10 = r2.getChannel().map(FileChannel.MapMode.READ_ONLY, 0, r9.length());
        MessageDigest r3 = MessageDigest.getInstance("SHA-1");     // Catch: Throwable -> L13 Exception -> L15
        r3.update(r10);     // Catch: Throwable -> L13 Exception -> L15
        r1 = a(r3.digest());     // Catch: Throwable -> L13 Exception -> L15
        r2.close();     // Catch: Exception -> L11
    L27:
    L18:
        return r1;
    L15:
        e = move-exception;
        com.yy.base.a.c("SHAUtils", "digest error! " + e.toString(), new Object[0]);     // Catch: Throwable -> L13
        r2.close();     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.a.d("SHAUtils", e);
    L13:
        th = move-exception;
        r2.close();     // Catch: Exception -> L21
    L23:
        throw th;
    L21:
        e = move-exception;
        com.yy.base.a.d("SHAUtils", e);
        goto L23
    }

    public static String f(String r1) throws IOException {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (r1.length() != 0) goto L7;
        return null;
    L7:
        return e(new File(r1));
    }

    public static String g(String r1) {
        return d(r1, "SHA-256");
    }
}
