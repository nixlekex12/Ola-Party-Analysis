package com.xiaomi.push;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class ac {
    private static String a(byte r2) {
        int r0 = r2 & 127;
        if (r2 >= 0) goto L5;
        int r3 = TJ.FLAG_FORCESSE3;
    L6:
        int r1 = r0 + r3;
        StringBuilder r4 = new StringBuilder();
        if (r1 >= 16) goto L9;
        String r5 = "0";
    L10:
        r4.append(r5);
        r4.append(Integer.toHexString(r1).toLowerCase());
        return r4.toString();
    L9:
        r5 = "";
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public static String a(String r4) {
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L9
        StringBuffer r1 = new StringBuffer();
        int r3 = 0;
        r0.update(r4.getBytes(), 0, r4.length());
        byte[] r5 = r0.digest();
    L5:
        if (r3 >= r5.length) goto L8;
        r1.append(a(r5[r3]));
        r3 = r3 + 1;
        goto L5
    L8:
        return r1.toString();
    L9:
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static byte[] m248a(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L9;
        return null;
    L9:
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: Exception -> L8
        r0.update(r1.getBytes());     // Catch: Exception -> L8
        return r0.digest();
    L11:
        return null;
    }

    public static String b(String r2) {
        return a(r2).subSequence(8, 24).toString();
    }
}
