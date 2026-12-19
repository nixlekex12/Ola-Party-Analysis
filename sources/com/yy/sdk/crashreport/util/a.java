package com.yy.sdk.crashreport.util;

import android.util.Log;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static final char[] a = null;

    static {
        a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public static String a(String r5) throws Exception {
        byte[] r0 = SecureRandom.getInstance("SHA1PRNG").generateSeed(16);
        IvParameterSpec r1 = new IvParameterSpec(r0);
        Cipher r2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
        r2.init(1, d("Joyy@crash.Duowan-com!1567654321"), r1);
        return c(e(r0, r2.doFinal(r5.getBytes(Charset.forName("UTF-8")))));
    }

    public static String b(String r2) {
        return a(r2);
    L4:
        Log.e("AesUtils", "AesUtils.aesEncrypt fail@encryptStr:{} error:" + r2);
        if (r2.isEmpty() == false) goto L10;
        return "";
    L10:
        return r2;
    }

    public static String c(byte[] r8) {
        int r0 = r8.length;
        char[] r1 = new char[r0 << 1];
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r0) goto L6;
        int r4 = r3 + 1;
        char[] r5 = a;
        byte r6 = r8[r2];
        r1[r3] = r5[(r6 & 240) >>> 4];
        r3 = r4 + 1;
        r1[r4] = r5[r6 & 15];
        r2 = r2 + 1;
        goto L3
    L6:
        return new String(r1);
    }

    private static SecretKeySpec d(String r3) {
        MessageDigest r0 = MessageDigest.getInstance("SHA-256");     // Catch: Exception -> L4
        byte[] r4 = r3.getBytes("UTF-8");     // Catch: Exception -> L4
        r0.update(r4, 0, r4.length);     // Catch: Exception -> L4
        return new SecretKeySpec(r0.digest(), "AES");
    L4:
        return null;
    }

    public static byte[] e(byte[] r3, byte[] r4) {
        byte[] r0 = new byte[r3.length + r4.length];
        System.arraycopy(r3, 0, r0, 0, r3.length);
        System.arraycopy(r4, 0, r0, r3.length, r4.length);
        return r0;
    }
}
