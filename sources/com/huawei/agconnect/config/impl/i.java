package com.huawei.agconnect.config.impl;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
class i {
    public static SecretKey a(byte[] r2, byte[] r3, byte[] r4, byte[] r5, int r6) throws NoSuchAlgorithmException, InvalidKeySpecException {
        if (r2.length != 16) goto L11;
        if (r3.length != 16) goto L11;
        if (r4.length != 16) goto L11;
        String r7 = Hex.encodeHexString(a(r2, r3, r4));
        return new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(r7.toCharArray(), r5, r6, TJ.FLAG_FORCESSE3)).getEncoded(), "AES");
    L11:
        throw new IllegalArgumentException("invalid data for generating the key.");
    }

    static byte[] a(SecretKey r5, byte[] r6) throws GeneralSecurityException {
        if (r5 == null) goto L7;
        if (r6 == null) goto L7;
        byte[] r0 = Arrays.copyOfRange(r6, 1, 17);
        Cipher r2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
        r2.init(2, r5, new IvParameterSpec(r0));
        return r2.doFinal(r6, r0.length + 1, (r6.length - r0.length) - 1);
    L7:
        throw new NullPointerException("key or cipherText must not be null.");
    }

    private static byte[] a(byte[] r3, int r4) {
        if (r3 == null) goto L12;
        int r0 = 0;
    L5:
        if (r0 >= r3.length) goto L10;
        if (r4 >= 0) goto L8;
        r3[r0] = (byte) (r3[r0] << (-r4));
    L9:
        r0 = r0 + 1;
        goto L5
    L8:
        r3[r0] = (byte) (r3[r0] >> r4);
        goto L9
    L10:
        return r3;
    L12:
        throw new NullPointerException("bytes must not be null.");
    }

    private static byte[] a(byte[] r4, byte[] r5) {
        if (r4 == null) goto L14;
        if (r5 == null) goto L14;
        if (r4.length != r5.length) goto L12;
        byte[] r0 = new byte[r4.length];
        int r1 = 0;
    L8:
        if (r1 >= r4.length) goto L10;
        r0[r1] = (byte) (r4[r1] ^ r5[r1]);
        r1 = r1 + 1;
        goto L8
    L10:
        return r0;
    L12:
        throw new IllegalArgumentException("left and right must be the same length.");
    L14:
        throw new NullPointerException("left or right must not be null.");
    }

    public static byte[] a(byte[] r1, byte[] r2, byte[] r3) {
        return a(a(a(a(r1, -4), r2), 6), r3);
    }
}
