package com.xiaomi.push.service;

import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
public class bk {
    private static RSAPublicKey a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final byte[] f726a = null;

    static {
        byte[] r0 = {48, -127, -97, 48, 13, 6, 9, 42, -122, 72, -122, -9, 13, 1, 1, 1, 5, 0, 3, -127, -115, 0, 48, -127, -119, 2, -127, -127, 0, -109, -38, -114, 26, -72, 78, 16, 70, -90, 113, -30, 36, 85, -3, -43, 123, 61, -98, 4, -16, 67, 19, -90, -73, -5, -89, 36, 44, -27, 59, -123, 72, -73, -48, 49, 13, 16, 50, -27, -82, 18, -28, 84, 0, -41, 16, 69, -39, 7, 82, 56, 79, -37, 40, 85, 107, 98, 33, 123, -34, -49, 111, -11, 49, 28, 117, -74, 114, -122, -29, -84, 82, 22, -122, 42, -40, -79, 18, -116, -42, 101, -70, 44, 11, 62, -49, -3, -22, -2, 66, 90, -116, -75, -99, 34, 121, 69, 10, -81, -57, 89, -23, -36, -60, -81, 67, -114, 10, 79, 100, 29, 47, -24, 110, -66, -7, 87, 16, -125, -91, -43, -103, 67, -20, 41, 117, -37, -11, 2, 3, 1, 0, 1};
        f726a = r0;
        a = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(r0));     // Catch: Throwable -> L5
        return;
    L5:
        com.xiaomi.channel.commonutils.logger.b.d("rsa key pair init failure!!!");
    }

    public static String a(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return null;
    L8:
        Cipher r0 = Cipher.getInstance("RSA/ECB/PKCS1Padding");     // Catch: Throwable -> L7
        r0.init(1, a);     // Catch: Throwable -> L7
        return Base64.encodeToString(a(r0, 1, r4.getBytes("UTF-8"), a.getModulus().bitLength()), 2);
    L10:
        return null;
    }

    private static byte[] a(Cipher r4, int r5, byte[] r6, int r7) {
        if (r4 == null) goto L22;
        if (r6 == null) goto L29;
        int r8 = r7 / 8;
        if (r5 == 2) goto L24;
        r8 = r8 - 11;
    L24:
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();     // Catch: Exception -> L19
        int r1 = 0;
        int r2 = 0;
    L11:
        if (r6.length <= r1) goto L17;
        if ((r6.length - r1) <= r8) goto L15;
        byte[] r3 = r4.doFinal(r6, r1, r8);     // Catch: Exception -> L19
    L16:
        r9.write(r3, 0, r3.length);     // Catch: Exception -> L19
        r2 = r2 + 1;     // Catch: Exception -> L19
        r1 = r2 * r8;     // Catch: Exception -> L19
        goto L11
    L15:
        r3 = r4.doFinal(r6, r1, r6.length - r1);     // Catch: Exception -> L19
        goto L16
    L17:
        return r9.toByteArray();
    L19:
        e = move-exception;
        throw new RuntimeException(e);
    L29:
        return null;
    L22:
        return null;
    }
}
