package com.zing.zalo.zalosdk.core.helper;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes10.dex */
public class StringHelper {
    public StringHelper() {
    }

    public static String formatPrice(long r5) {
        String r6 = String.valueOf(r5);
        if (r6.length() <= 3) goto L14;
        int r7 = r6.length() - 3;
        String r1 = r6.substring(r7);
    L5:
        r7 = r7 - 3;
        if (r7 < 0) goto L8;
        r1 = r6.substring(r7, r7 + 3) + "." + r1;
        goto L5
    L8:
        int r8 = r7 + 3;
        if (r8 <= 0) goto L12;
        return r6.substring(0, r8) + "." + r1;
    L12:
        return r1;
    L14:
        return r6;
    }

    public static String md5(String r6) {
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L12
        r0.update(r6.getBytes());     // Catch: NoSuchAlgorithmException -> L12
        byte[] r7 = r0.digest();     // Catch: NoSuchAlgorithmException -> L12
        StringBuilder r1 = new StringBuilder();     // Catch: NoSuchAlgorithmException -> L12
        int r2 = r7.length;     // Catch: NoSuchAlgorithmException -> L12
        int r3 = 0;
    L4:
        if (r3 >= r2) goto L10;
        String r4 = Integer.toHexString(r7[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);     // Catch: NoSuchAlgorithmException -> L12
    L7:
        if (r4.length() >= 2) goto L9;
        r4 = "0" + r4;     // Catch: NoSuchAlgorithmException -> L12
        goto L7
    L9:
        r1.append(r4);     // Catch: NoSuchAlgorithmException -> L12
        r3 = r3 + 1;     // Catch: NoSuchAlgorithmException -> L12
        goto L4
    L10:
        return r1.toString();
    L12:
        e = move-exception;
        e.printStackTrace();
        return "";
    }
}
