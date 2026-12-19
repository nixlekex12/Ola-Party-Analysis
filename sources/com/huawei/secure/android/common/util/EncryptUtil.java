package com.huawei.secure.android.common.util;

import android.os.Build;
import android.util.Base64;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class EncryptUtil {
    static {
    }

    public EncryptUtil() {
    }

    @Deprecated
    public static byte[] generateSecureRandom(int r3) {
        byte[] r4 = new byte[r3];
    L7:
        LogsUtil.e("EncryptUtil", "getSecureRandomBytes: NoSuchAlgorithmException");
    L8:
        SecureRandom r1 = null;
    L9:
        if (r1 == null) goto L20;
    L11:
        r1.nextBytes(r4);     // Catch: Exception -> L13 NoSuchAlgorithmException -> L15
        return r4;
    L15:
        String r5 = "getSecureRandomBytes getInstance: NoSuchAlgorithmException";
    L16:
        LogsUtil.e("EncryptUtil", r5);
        return new byte[0];
    L13:
        e = move-exception;
        r5 = "getSecureRandomBytes getInstance: exception : " + e.getMessage();
        goto L16
    L20:
        r1 = SecureRandom.getInstance("SHA1PRNG");     // Catch: Exception -> L13 NoSuchAlgorithmException -> L15
        goto L11
    L4:
        if (Build.VERSION.SDK_INT < 26) goto L8;
        r1 = com.bytedance.sdk.component.sUS.pvs.sUS.a.a();     // Catch: NoSuchAlgorithmException -> L7
        goto L9
    }

    @Deprecated
    public static String generateSecureRandomStr(int r0) {
        return HexUtil.byteArray2HexStr(generateSecureRandom(r0));
    }

    @Deprecated
    public static PrivateKey getPrivateKey(String r5) {
        return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(r5, 0)));
    L6:
        e = move-exception;
        String r6 = "load Key Exception:" + e.getMessage();
    L8:
        LogsUtil.e("EncryptUtil", r6, true);
        return null;
    L11:
        r6 = "base64 decode IllegalArgumentException";
    L10:
        r6 = "base64 decode Exception";
        goto L8
    }

    @Deprecated
    public static RSAPublicKey getPublicKey(String r5) {
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(r5, 0)));
    L6:
        e = move-exception;
        String r6 = "load Key Exception:" + e.getMessage();
    L8:
        LogsUtil.e("EncryptUtil", r6, true);
        return null;
    L11:
        r6 = "base64 decode IllegalArgumentException";
    L10:
        r6 = "base64 decode Exception";
        goto L8
    }
}
