package com.bytedance.sdk.open.tiktok.utils;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class Md5Utils {
    private static final char[] hexDigits = null;

    static {
        hexDigits = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public Md5Utils() {
    }

    public static String hexDigest(String r0) {
        return hexDigest(r0.getBytes());
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public static String hexDigest(byte[] r7) {
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: Exception -> L8
        r0.update(r7);     // Catch: Exception -> L8
        byte[] r8 = r0.digest();     // Catch: Exception -> L8
        char[] r1 = new char[32];     // Catch: Exception -> L8
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r2 >= 16) goto L6;
        byte r4 = r8[r2];     // Catch: Exception -> L8
        int r5 = r3 + 1;     // Catch: Exception -> L8
        char[] r6 = hexDigits;     // Catch: Exception -> L8
        r1[r3] = r6[(r4 >>> 4) & 15];     // Catch: Exception -> L8
        r3 = r5 + 1;     // Catch: Exception -> L8
        r1[r5] = r6[r4 & 15];     // Catch: Exception -> L8
        r2 = r2 + 1;     // Catch: Exception -> L8
        goto L4
    L6:
        return new String(r1);
    L8:
        e = move-exception;
        e.printStackTrace();
        return null;
    }
}
