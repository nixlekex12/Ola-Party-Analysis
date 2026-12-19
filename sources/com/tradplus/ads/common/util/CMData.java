package com.tradplus.ads.common.util;

import android.util.Base64;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class CMData {
    private static char[] hexChar;

    static {
        hexChar = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public CMData() {
    }

    private static String HexEncode(byte[] r5) {
        StringBuilder r0 = new StringBuilder(r5.length * 2);
        int r1 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        byte r3 = r5[r2];
        r0.append(Integer.toHexString((r3 & 240) >>> 4));
        r0.append(Integer.toHexString(r3 & 15));
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString().toLowerCase(Locale.ENGLISH);
    }

    private static String UpHexEncode(byte[] r5) {
        StringBuilder r0 = new StringBuilder(r5.length * 2);
        int r1 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        byte r3 = r5[r2];
        r0.append(Integer.toHexString((r3 & 240) >>> 4));
        r0.append(Integer.toHexString(r3 & 15));
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString().toUpperCase(Locale.US);
    }

    private static String byte2Hex(byte[] r5) {
        StringBuffer r0 = new StringBuffer();
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L10;
        String r2 = Integer.toHexString(r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r2.length() != 1) goto L8;
        r0.append("0");
    L8:
        r0.append(r2);
        r1 = r1 + 1;
        goto L4
    L10:
        return r0.toString();
    }

    public static String getHexM(String r1) {
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: Exception -> L4
        r0.update(r1.getBytes());     // Catch: Exception -> L4
        return toHexString(r0.digest());
    L4:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static String getS256(String r2) {
        MessageDigest r0 = MessageDigest.getInstance("SHA-256");     // Catch: Throwable -> L4 NoSuchAlgorithmException -> L6
        r0.update(r2.getBytes("UTF-8"));     // Catch: Throwable -> L4 NoSuchAlgorithmException -> L6
        return byte2Hex(r0.digest());
    L4:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static String getS256Endcode(String r2) {
        MessageDigest r0 = MessageDigest.getInstance("SHA-256");     // Catch: UnsupportedEncodingException -> L4 Throwable -> L6
        r0.update(r2.getBytes("UTF-8"));     // Catch: UnsupportedEncodingException -> L4 Throwable -> L6
        return Base64.encodeToString(r0.digest(), 2);
    L6:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static String toHexString(byte[] r4) {
        StringBuilder r0 = new StringBuilder(r4.length * 2);
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L7;
        r0.append(hexChar[(r4[r1] & 240) >>> 4]);
        r0.append(hexChar[r4[r1] & 15]);
        r1 = r1 + 1;
        goto L4
    L7:
        return r0.toString();
    }
}
