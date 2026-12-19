package com.yy.hiidostatis.inner.util.cipher;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static byte[] a(String r1) throws UnsupportedEncodingException {
        return r1.getBytes("UTF-8");
    }

    public static String b(byte[] r4) throws UnsupportedEncodingException {
        StringBuilder r0 = new StringBuilder();
        if (r4 == null) goto L9;
        int r1 = 0;
    L6:
        if (r1 >= r4.length) goto L9;
        r0.append(Integer.toString((r4[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 256, 16).substring(1));
        r1 = r1 + 1;
    L9:
        return r0.toString();
    }

    public static String c(byte[] r2) throws UnsupportedEncodingException {
        return new String(r2, "UTF-8");
    }

    public static String d(String r0, String r1) throws Exception {
        if (r0 != null) goto L6;
        return null;
    L6:
        return c(e(b.c(r0), a(r1)));
    }

    public static byte[] e(byte[] r3, byte[] r4) throws Exception {
        SecureRandom r0 = new SecureRandom();
        DESKeySpec r1 = new DESKeySpec(r4);
        SecretKey r2 = SecretKeyFactory.getInstance("DES").generateSecret(r1);
        Cipher r5 = Cipher.getInstance("DES");
        r5.init(2, r2, r0);
        return r5.doFinal(r3);
    }

    public static String f(String r0, String r1) throws Exception {
        return b.d(g(a(r0), a(r1)));
    }

    public static byte[] g(byte[] r3, byte[] r4) throws Exception {
        SecureRandom r0 = new SecureRandom();
        DESKeySpec r1 = new DESKeySpec(r4);
        SecretKey r2 = SecretKeyFactory.getInstance("DES").generateSecret(r1);
        Cipher r5 = Cipher.getInstance("DES");
        r5.init(1, r2, r0);
        return r5.doFinal(r3);
    }

    public static String h(String r1) throws Exception {
        return b(MessageDigest.getInstance("MD5").digest(a(r1)));
    }
}
