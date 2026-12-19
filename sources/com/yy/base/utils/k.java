package com.yy.base.utils;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class k {
    public static String a(String r3, String r4) throws Exception {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.length() == 0) goto L13;
        if (r4 != null) goto L7;
        return null;
    L7:
        if (r4.length() == 0) goto L15;
        DESedeKeySpec r0 = new DESedeKeySpec(r4.getBytes());
        SecretKey r5 = SecretKeyFactory.getInstance("desede").generateSecret(r0);
        Cipher r1 = Cipher.getInstance("desede/CBC/PKCS5Padding");
        r1.init(2, r5, new IvParameterSpec("01234567".getBytes()));
        return new String(r1.doFinal(b.a(r3, 2)), "utf-8");
    L15:
        return null;
    L13:
        return null;
    }

    public static String b(String r3, String r4) throws Exception {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.length() == 0) goto L13;
        if (r4 != null) goto L7;
        return null;
    L7:
        if (r4.length() == 0) goto L15;
        DESedeKeySpec r0 = new DESedeKeySpec(r4.getBytes());
        SecretKey r5 = SecretKeyFactory.getInstance("desede").generateSecret(r0);
        Cipher r1 = Cipher.getInstance("desede/CBC/PKCS5Padding");
        r1.init(1, r5, new IvParameterSpec("01234567".getBytes()));
        return b.f(r1.doFinal(r3.getBytes("utf-8")), 2);
    L15:
        return null;
    L13:
        return null;
    }
}
