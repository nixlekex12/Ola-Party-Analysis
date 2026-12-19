package com.huawei.secure.android.common.encrypt.utils;

import android.os.Build;
import android.util.Base64;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.prng.SP800SecureRandomBuilder;

/* JADX INFO: loaded from: classes4.dex */
public class EncryptUtil {
    private static boolean c = false;
    private static boolean d = true;

    static {
    }

    public EncryptUtil() {
    }

    private static SecureRandom a() {
        b.a("EncryptUtil", "generateSecureRandomNew ");
    L7:
        b.b("EncryptUtil", "getSecureRandomBytes: NoSuchAlgorithmException");
    L8:
        SecureRandom r1 = null;
    L10:
        if (r1 == null) goto L23;
    L14:
        AESEngine r4 = new AESEngine();     // Catch: Throwable -> L12 NoSuchAlgorithmException -> L19
        byte[] r7 = new byte[32];     // Catch: Throwable -> L12 NoSuchAlgorithmException -> L19
        r1.nextBytes(r7);     // Catch: Throwable -> L12 NoSuchAlgorithmException -> L19
        return new SP800SecureRandomBuilder(r1, true).setEntropyBitsRequired(384).buildCTR(r4, 256, r7, false);
    L19:
        b.b("EncryptUtil", "NoSuchAlgorithmException");
    L20:
        return r1;
    L12:
        th = move-exception;
        if (d == false) goto L20;
        b.b("EncryptUtil", "exception : " + th.getMessage() + " , you should implementation bcprov-jdk15on library");
        d = false;
        goto L20
    L23:
        r1 = SecureRandom.getInstance("SHA1PRNG");     // Catch: Throwable -> L12 NoSuchAlgorithmException -> L19
        goto L14
    L4:
        if (Build.VERSION.SDK_INT < 26) goto L8;
        r1 = com.bytedance.sdk.component.sUS.pvs.sUS.a.a();     // Catch: NoSuchAlgorithmException -> L7
        goto L10
    }

    private static byte[] a(int r1) {
        SecureRandom r0 = a();
        if (r0 == null) goto L5;
        byte[] r2 = new byte[r1];
        r0.nextBytes(r2);
        return r2;
    L5:
        return new byte[0];
    }

    public static SecureRandom genSecureRandom() {
        if (c == true) goto L13;
        SecureRandom r0 = null;
    L10:
        b.b("EncryptUtil", "genSecureRandom: NoSuchAlgorithmException");
    L11:
        return r0;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L8;
        r0 = com.bytedance.sdk.component.sUS.pvs.sUS.a.a();     // Catch: NoSuchAlgorithmException -> L10
    L14:
        goto L11
    L8:
        r0 = SecureRandom.getInstance("SHA1PRNG");     // Catch: NoSuchAlgorithmException -> L10
        goto L14
    L13:
        return a();
    }

    public static byte[] generateSecureRandom(int r4) {
        if (c == true) goto L20;
        byte[] r5 = new byte[r4];
        SecureRandom r1 = null;
    L9:
        b.b("EncryptUtil", "getSecureRandomBytes: NoSuchAlgorithmException");
    L10:
        if (r1 == null) goto L23;
    L12:
        r1.nextBytes(r5);     // Catch: Exception -> L14 NoSuchAlgorithmException -> L16
        return r5;
    L16:
        String r6 = "getSecureRandomBytes getInstance: NoSuchAlgorithmException";
    L17:
        b.b("EncryptUtil", r6);
        return new byte[0];
    L14:
        e = move-exception;
        r6 = "getSecureRandomBytes getInstance: exception : " + e.getMessage();
        goto L17
    L23:
        r1 = SecureRandom.getInstance("SHA1PRNG");     // Catch: Exception -> L14 NoSuchAlgorithmException -> L16
        goto L12
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        r1 = com.bytedance.sdk.component.sUS.pvs.sUS.a.a();     // Catch: NoSuchAlgorithmException -> L9
        goto L10
    L20:
        return a(r4);
    }

    public static String generateSecureRandomStr(int r0) {
        return HexUtil.byteArray2HexStr(generateSecureRandom(r0));
    }

    public static PrivateKey getPrivateKey(String r4) {
        PKCS8EncodedKeySpec r1 = new PKCS8EncodedKeySpec(Base64.decode(r4, 0));     // Catch: GeneralSecurityException -> L6
        return KeyFactory.getInstance("RSA").generatePrivate(r1);
    L6:
        e = e;
        StringBuilder r2 = new StringBuilder();
        String r3 = "load Key Exception:";
    L8:
        r2.append(r3);
        r2.append(e.getMessage());
        String r5 = r2.toString();
    L9:
        b.b("EncryptUtil", r5);
        return null;
    L13:
        r5 = "base64 decode IllegalArgumentException";
    L11:
        e = e;
        r2 = new StringBuilder();
        r3 = "base64 decode Exception";
        goto L8
    }

    public static RSAPublicKey getPublicKey(String r4) {
        byte[] r5 = Base64.decode(r4, 0);     // Catch: Exception -> L11 IllegalArgumentException -> L13
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(r5));
    L6:
        e = e;
        StringBuilder r1 = new StringBuilder();
        String r3 = "load Key Exception:";
    L8:
        r1.append(r3);
        r1.append(e.getMessage());
        String r6 = r1.toString();
    L9:
        b.b("EncryptUtil", r6);
        return null;
    L13:
        r6 = "base64 decode IllegalArgumentException";
    L11:
        e = e;
        r1 = new StringBuilder();
        r3 = "base64 decode Exception";
        goto L8
    }

    public static boolean isBouncycastleFlag() {
        return c;
    }

    public static void setBouncycastleFlag(boolean r2) {
        b.c("EncryptUtil", "setBouncycastleFlag: " + r2);
        c = r2;
    }
}
