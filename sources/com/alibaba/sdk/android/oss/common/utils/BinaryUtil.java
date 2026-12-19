package com.alibaba.sdk.android.oss.common.utils;

import android.util.Base64;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class BinaryUtil {
    public BinaryUtil() {
    }

    public static String calculateBase64Md5(String r0) throws IOException {
        return toBase64String(calculateMd5(r0));
    }

    public static String calculateBase64Md5(byte[] r0) {
        return toBase64String(calculateMd5(r0));
    }

    public static byte[] calculateMd5(String r4) throws IOException {
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L8
        byte[] r1 = new byte[10240];     // Catch: NoSuchAlgorithmException -> L8
        FileInputStream r2 = new FileInputStream(new File(r4));     // Catch: NoSuchAlgorithmException -> L8
    L3:
        int r5 = r2.read(r1);     // Catch: NoSuchAlgorithmException -> L8
        if (r5 == (-1)) goto L6;
        r0.update(r1, 0, r5);     // Catch: NoSuchAlgorithmException -> L8
        goto L3
    L6:
        r2.close();     // Catch: NoSuchAlgorithmException -> L8
        return r0.digest();
    L9:
        throw new RuntimeException("MD5 algorithm not found.");
    }

    public static byte[] calculateMd5(byte[] r1) {
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L5
        r0.update(r1);
        return r0.digest();
    L6:
        throw new RuntimeException("MD5 algorithm not found.");
    }

    public static String calculateMd5Str(String r0) throws IOException {
        return getMd5StrFromBytes(calculateMd5(r0));
    }

    public static String calculateMd5Str(byte[] r0) {
        return getMd5StrFromBytes(calculateMd5(r0));
    }

    private static String convertHashToString(byte[] r4) {
        String r0 = "";
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L7;
        r0 = r0 + Integer.toString((r4[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 256, 16).substring(1);
        r1 = r1 + 1;
        goto L4
    L7:
        return r0.toLowerCase();
    }

    public static String fileToSHA1(String r6) {
        FileInputStream r0 = null;
        FileInputStream r1 = new FileInputStream(r6);     // Catch: Throwable -> L17 Exception -> L21
    L36:
        byte[] r7 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L14 Exception -> L16
        MessageDigest r2 = MessageDigest.getInstance("SHA-1");     // Catch: Throwable -> L14 Exception -> L16
        int r4 = 0;
    L7:
        if (r4 == (-1)) goto L11;
        r4 = r1.read(r7);     // Catch: Throwable -> L14 Exception -> L16
        if (r4 <= 0) goto L7;
        r2.update(r7, 0, r4);     // Catch: Throwable -> L14 Exception -> L16
        goto L7
    L11:
        String r8 = convertHashToString(r2.digest());     // Catch: Throwable -> L14 Exception -> L16
        r1.close();     // Catch: Exception -> L25
    L13:
        return r8;
    L14:
        th = th;
        r0 = r1;
    L18:
        if (r0 != null) goto L32;
    L20:
        throw th;
    L32:
        r0.close();     // Catch: Exception -> L26
    L22:
        if (r1 != null) goto L28;
    L24:
        return null;
    L28:
        r1.close();     // Catch: Exception -> L27
    L21:
        r1 = null;
    L17:
        th = th;
        goto L18
    }

    public static byte[] fromBase64String(String r1) {
        return Base64.decode(r1, 0);
    }

    public static String getMd5StrFromBytes(byte[] r5) {
        if (r5 != null) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder();
        int r2 = 0;
    L7:
        if (r2 >= r5.length) goto L10;
        r0.append(String.format("%02x", new Object[]{Byte.valueOf(r5[r2])}));
        r2 = r2 + 1;
        goto L7
    L10:
        return r0.toString();
    }

    public static String toBase64String(byte[] r2) {
        return new String(Base64.encode(r2, 0)).trim();
    }
}
