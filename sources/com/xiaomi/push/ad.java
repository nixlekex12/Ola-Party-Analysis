package com.xiaomi.push;

import android.text.TextUtils;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class ad {
    public static String a(int r5) {
        Random r0 = new Random();
        StringBuffer r1 = new StringBuffer();
        int r2 = 0;
    L3:
        if (r2 >= r5) goto L6;
        r1.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(r0.nextInt(62)));
        r2 = r2 + 1;
        goto L3
    L6:
        return r1.toString();
    }

    public static String a(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L9;
        return "";
    L9:
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L8
        r0.update(m249a(r4));     // Catch: NoSuchAlgorithmException -> L8
        return String.format("%1$032X", new Object[]{new BigInteger(1, r0.digest())});
    L11:
        return r4;
    }

    public static String a(String r5, int r6) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return "";
    L6:
        StringBuilder r0 = new StringBuilder();
        int r1 = r5.length();
        if (r6 <= 0) goto L9;
        if (r1 < r6) goto L9;
    L15:
        int r2 = 0;
    L16:
        if (r2 >= r1) goto L23;
        int r3 = r2 + 1;
        if ((r3 % r6) != 0) goto L20;
        r0.append("*");
    L21:
        r2 = r3;
        goto L16
    L20:
        r0.append(r5.charAt(r2));
        goto L21
    L23:
        return r0.toString();
    L9:
        r6 = r1 / 3;
        if (r6 > 1) goto L13;
        r6 = 1;
    L13:
        if (r6 <= 3) goto L15;
        r6 = 3;
        goto L15
    }

    public static String a(Collection<?> r0, String r1) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return a(r0.iterator(), r1);
    }

    public static String a(Iterator<?> r3, String r4) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.hasNext() == true) goto L9;
        return "";
    L9:
        Object r0 = r3.next();
        if (r3.hasNext() == false) goto L12;
        StringBuffer r1 = new StringBuffer(256);
        if (r0 == null) goto L17;
        r1.append(r0);
    L17:
        if (r3.hasNext() == false) goto L24;
        if (r4 == null) goto L20;
        r1.append(r4);
    L20:
        Object r2 = r3.next();
        if (r2 == null) goto L17;
        r1.append(r2);
        goto L17
    L24:
        return r1.toString();
    L12:
        return r0.toString();
    }

    public static String a(Object[] r2, String r3) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return a(r2, r3, 0, r2.length);
    }

    public static String a(Object[] r3, String r4, int r5, int r6) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        int r1 = r6 - r5;
        if (r1 > 0) goto L11;
        return "";
    L11:
        Object r0 = r3[r5];
        if (r0 != null) goto L14;
        int r2 = 16;
    L15:
        StringBuffer r7 = new StringBuffer(r1 * (r2 + r4.length()));
        int r8 = r5;
    L16:
        if (r8 >= r6) goto L24;
        if (r8 <= r5) goto L19;
        r7.append(r4);
    L19:
        Object r9 = r3[r8];
        if (r9 == null) goto L22;
        r7.append(r9);
    L22:
        r8 = r8 + 1;
        goto L16
    L24:
        return r7.toString();
    L14:
        r2 = r0.toString().length();
        goto L15
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static byte[] m249a(String r1) {
        return r1.getBytes("UTF-8");
    L5:
        return r1.getBytes();
    }

    public static String b(String r4) {
        if (r4 != null) goto L8;
        return null;
    L8:
        MessageDigest r0 = MessageDigest.getInstance("SHA1");     // Catch: NoSuchAlgorithmException -> L7
        r0.update(m249a(r4));     // Catch: NoSuchAlgorithmException -> L7
        return String.format("%1$032X", new Object[]{new BigInteger(1, r0.digest())});
    L10:
        return r4;
    }
}
