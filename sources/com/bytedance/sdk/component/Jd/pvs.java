package com.bytedance.sdk.component.Jd;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.utils.Ju;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static String pvs;

    @Deprecated
    public static String icD(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return null;
    L12:
        byte[] r5 = Base64.decode(r3, 0);     // Catch: Exception -> L11
        SecretKeySpec r0 = new SecretKeySpec(r4.getBytes(), "AES");     // Catch: Exception -> L11
        if (TextUtils.isEmpty(pvs) == false) goto L9;
        pvs = pvs("AES/CBC/PKCS5Padding");     // Catch: Exception -> L11
    L9:
        Cipher r6 = Cipher.getInstance(pvs);     // Catch: Exception -> L11
        r6.init(2, r0);     // Catch: Exception -> L11
        return new String(r6.doFinal(r5));
    L11:
        return null;
    }

    public static String icD(String r4, String r5, String r6) {
        if (TextUtils.isEmpty(r4) == false) goto L11;
        return null;
    L11:
        byte[] r7 = Base64.decode(r4, 0);     // Catch: Throwable -> L8
        SecretKeySpec r0 = new SecretKeySpec(r6.getBytes(), "AES");     // Catch: Throwable -> L8
        Cipher r8 = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: Throwable -> L8
        r8.init(2, r0, new IvParameterSpec(r5.getBytes()));     // Catch: Throwable -> L8
        return new String(r8.doFinal(r7));
    L8:
        th = move-exception;
        Ju.icD(th.getMessage());
        return null;
    }

    public static String pvs(String r4) {
        int[] r0 = new int[r4.length()];
        r0[4] = 6;
        r0[5] = 1;
        r0[6] = 1;
        return new String(pvs(r4.getBytes(), r0));
    }

    @Deprecated
    public static String pvs(String r2, String r3) {
        SecretKeySpec r0 = new SecretKeySpec(r3.getBytes(), "AES");     // Catch: Throwable -> L7
        if (TextUtils.isEmpty(pvs) == false) goto L5;
        pvs = pvs("AES/CBC/PKCS5Padding");     // Catch: Throwable -> L7
    L5:
        Cipher r4 = Cipher.getInstance(pvs);     // Catch: Throwable -> L7
        r4.init(1, r0);     // Catch: Throwable -> L7
        return Base64.encodeToString(r4.doFinal(r2.getBytes("utf-8")), 0);
    L7:
        th = move-exception;
        th.getMessage();
        return null;
    }

    public static String pvs(String r3, String r4, String r5) {
        SecretKeySpec r0 = new SecretKeySpec(r5.getBytes(), "AES");
        Cipher r6 = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: Throwable -> L5
        r6.init(1, r0, new IvParameterSpec(r4.getBytes()));     // Catch: Throwable -> L5
        return Base64.encodeToString(r6.doFinal(r3.getBytes("utf-8")), 0);
    L5:
        th = move-exception;
        Ju.icD(th.getMessage());
        return null;
    }

    public static byte[] pvs(byte[] r4, int[] r5) {
        if (r4 != null) goto L4;
    L14:
        return r4;
    L4:
        if (r4.length == 0) goto L14;
        if (r5 == null) goto L14;
        if (r5.length == 0) goto L14;
        byte[] r0 = new byte[r4.length];
        int r1 = 0;
    L11:
        if (r1 >= r4.length) goto L13;
        r0[r1] = (byte) (r4[r1] ^ r5[r1 % r5.length]);
        r1 = r1 + 1;
        goto L11
    L13:
        return r0;
    }
}
