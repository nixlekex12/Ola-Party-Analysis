package com.heytap.mcssdk.utils;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DESUtil {
    public DESUtil() {
    }

    public static String decrypt(String r2, String r3) {
        Cipher r0 = Cipher.getInstance("DES");
        r0.init(2, getDesKey(r3));
        return new String(r0.doFinal(Base64.decode(r2, 0)), Charset.defaultCharset()).trim();
    }

    public static String encrypt(String r3, String r4) {
        SecureRandom r0 = new SecureRandom();
        Cipher r1 = Cipher.getInstance("DES");
        r1.init(1, getDesKey(r4), r0);
        return new String(Base64.encode(r1.doFinal(r3.getBytes("UTF-8")), 0), Charset.defaultCharset()).trim();
    }

    private static Key getDesKey(String r2) {
        DESKeySpec r0 = new DESKeySpec(Base64.decode(r2, 0));
        return SecretKeyFactory.getInstance("DES").generateSecret(r0);
    }
}
