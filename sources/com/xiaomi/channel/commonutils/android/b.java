package com.xiaomi.channel.commonutils.android;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static final byte[] a = null;

    static {
        a = new byte[]{100, 23, 84, 114, 72, 0, 4, 97, 73, 97, 2, 52, 84, 102, 18, 32};
    }

    private static Cipher a(byte[] r2, int r3) {
        SecretKeySpec r0 = new SecretKeySpec(r2, "AES");
        IvParameterSpec r4 = new IvParameterSpec(a);
        Cipher r1 = Cipher.getInstance("AES/CBC/PKCS5Padding");
        r1.init(r3, r0, r4);
        return r1;
    }

    public static byte[] a(byte[] r1, byte[] r2) {
        return a(r1, 2).doFinal(r2);
    }

    public static byte[] b(byte[] r1, byte[] r2) {
        return a(r1, 1).doFinal(r2);
    }
}
