package com.yy.base.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public class n0 {
    protected static MessageDigest a;

    static {
        a = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.a.c("MD5Utils", "get message digest failed! " + e.toString(), new Object[0]);
    }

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

    public static String c(File r3) {
        if (r3 != null) goto L9;
        return "";
    L9:
        return e(r3);
    L7:
        com.yy.base.a.q("MD5Utils", "get file [%s] md5 error", new Object[]{r3.getAbsoluteFile()});
        return "";
    }

    public static String d(String r3) {
        if (p1.E(r3) == false) goto L9;
        return "";
    L9:
        return f(r3);
    L7:
        com.yy.base.a.q("MD5Utils", "get file [%s] md5 error", new Object[]{r3});
        return "";
    }

    public static String e(File r10) throws IOException {
        StringBuilder r0 = null;
        if (r10 != null) goto L5;
    L27:
        return null;
    L5:
        if (r10.exists() == false) goto L27;
        char[] r1 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        FileInputStream r2 = new FileInputStream(r10);
        FileChannel r9 = r2.getChannel();
        MappedByteBuffer r11 = r9.map(FileChannel.MapMode.READ_ONLY, 0, r10.length());     // Catch: Throwable -> L16 Exception -> L18
        MessageDigest r3 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L16 Exception -> L18
        r3.update(r11);     // Catch: Throwable -> L16 Exception -> L18
        byte[] r12 = r3.digest();     // Catch: Throwable -> L16 Exception -> L18
        StringBuilder r4 = new StringBuilder(r12.length * 2);     // Catch: Throwable -> L16 Exception -> L18
        int r5 = r12.length;     // Catch: Exception -> L14 Throwable -> L16
        int r6 = 0;
    L10:
        if (r6 >= r5) goto L13;
        byte r7 = r12[r6];     // Catch: Exception -> L14 Throwable -> L16
        char r8 = r1[(r7 & 240) >> 4];     // Catch: Exception -> L14 Throwable -> L16
        char r13 = r1[r7 & 15];     // Catch: Exception -> L14 Throwable -> L16
        r4.append(r8);     // Catch: Exception -> L14 Throwable -> L16
        r4.append(r13);     // Catch: Exception -> L14 Throwable -> L16
        r6 = r6 + 1;
        goto L10
    L13:
        r9.close();
        r2.close();
    L21:
        if (r4 != null) goto L33;
        return "";
    L33:
        return r4.toString();
    L14:
        e = e;
        r0 = r4;
    L19:
        com.yy.base.a.d("MD5Utils", e);     // Catch: Throwable -> L16
        r9.close();
        r2.close();
        r4 = r0;
    L16:
        th = move-exception;
        r9.close();
        r2.close();
        throw th;
    L18:
        e = e;
        goto L19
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

    public static String g(String r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return h(r0.getBytes());
    }

    public static String h(byte[] r2) {
        if (r2 != null) goto L12;
        return null;
    L12:
        MessageDigest r1 = a;     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.update(r2);     // Catch: Throwable -> L9
        return a(a.digest());
    L14:
        return null;
    L9:
        th = move-exception;
        com.yy.base.a.d("MD5Utils", th);
        return null;
    }

    public static String i(String r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return j(r0.getBytes());
    }

    public static String j(byte[] r2) {
        if (r2 != null) goto L12;
        return null;
    L12:
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.update(r2);     // Catch: Throwable -> L9
        return a(r1.digest());
    L14:
        return null;
    L9:
        th = move-exception;
        com.yy.base.a.d("MD5Utils", th);
        return null;
    }
}
