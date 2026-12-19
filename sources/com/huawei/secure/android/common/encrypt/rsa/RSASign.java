package com.huawei.secure.android.common.encrypt.rsa;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RSASign {
    static {
    }

    public RSASign() {
    }

    private static String a(String r1, String r2, boolean r3) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L13:
        b.b("RSASign", "sign content or key is null");
        return "";
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L13;
        PrivateKey r4 = EncryptUtil.getPrivateKey(r2);
        if (r3 == false) goto L12;
        return newSign(r1, r4);
    L12:
        return sign(r1, r4);
    }

    private static String a(String r1, PrivateKey r2, boolean r3) {
        return Base64.encodeToString(sign(r1.getBytes("UTF-8"), r2, r3), 0);
    L4:
        e = move-exception;
        b.b("RSASign", "sign UnsupportedEncodingException: " + e.getMessage());
        return "";
    }

    private static boolean a(String r1, String r2, String r3, boolean r4) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L15:
        b.b("RSASign", "content or public key or sign value is null");
        return false;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L15;
        if (TextUtils.isEmpty(r2) == true) goto L15;
        RSAPublicKey r5 = EncryptUtil.getPublicKey(r3);
        if (r4 == false) goto L14;
        return newVerifySign(r1, r2, r5);
    L14:
        return verifySign(r1, r2, r5);
    }

    private static boolean a(String r3, String r4, PublicKey r5, boolean r6) {
        return verifySign(r3.getBytes("UTF-8"), Base64.decode(r4, 0), r5, r6);
    L7:
        e = e;
        StringBuilder r7 = new StringBuilder();
        String r8 = "verifySign UnsupportedEncodingException: ";
    L9:
        r7.append(r8);
        r7.append(e.getMessage());
        b.b("RSASign", r7.toString());
        return false;
    L5:
        e = e;
        r7 = new StringBuilder();
        r8 = "base64 decode Exception : ";
        goto L9
    }

    public static boolean isBuildVersionHigherThan23() {
        if (Build.VERSION.SDK_INT <= 23) goto L5;
        return true;
    L5:
        return false;
    }

    public static String newSign(String r1, String r2) {
        if (isBuildVersionHigherThan23() == true) goto L7;
        b.b("RSASign", "sdk version is too low");
        return "";
    L7:
        return a(r1, r2, true);
    }

    public static String newSign(String r1, PrivateKey r2) {
        if (isBuildVersionHigherThan23() == true) goto L7;
        b.b("RSASign", "sdk version is too low");
        return "";
    L7:
        return a(r1, r2, true);
    }

    public static boolean newVerifySign(String r1, String r2, String r3) {
        if (isBuildVersionHigherThan23() == true) goto L7;
        b.b("RSASign", "sdk version is too low");
        return false;
    L7:
        return a(r1, r2, r3, true);
    }

    public static boolean newVerifySign(String r1, String r2, PublicKey r3) {
        if (isBuildVersionHigherThan23() == true) goto L7;
        b.b("RSASign", "sdk version is too low");
        return false;
    L7:
        return a(r1, r2, r3, true);
    }

    @Deprecated
    public static String sign(String r1, String r2) {
        return a(r1, r2, false);
    }

    @Deprecated
    public static String sign(String r1, PrivateKey r2) {
        return a(r1, r2, false);
    }

    public static byte[] sign(ByteBuffer r9, PrivateKey r10, boolean r11) {
        byte[] r0 = new byte[0];
        if (r9 == null) goto L27;
        if (r10 == null) goto L27;
        if (RSAEncrypt.isPrivateKeyLengthRight((RSAPrivateKey) r10) == false) goto L27;
        if (r11 == false) goto L12;
        Signature r12 = Signature.getInstance("SHA256WithRSA/PSS");     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
        r12.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
    L13:
        r12.initSign(r10);     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
        r12.update(r9);     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
        r0 = r12.sign();     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
        b.c("RSASign", "result is : " + Arrays.toString(r0));     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
    L31:
        return r0;
    L12:
        r12 = Signature.getInstance("SHA256WithRSA");     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
    L17:
        e = e;
        StringBuilder r13 = new StringBuilder();
        String r14 = "sign InvalidAlgorithmParameterException: ";
    L25:
        r13.append(r14);
        r13.append(e.getMessage());
        b.b("RSASign", r13.toString());
        return r0;
    L21:
        e = e;
        r13 = new StringBuilder();
        r14 = "sign InvalidKeyException: ";
    L23:
        e = e;
        r13 = new StringBuilder();
        r14 = "sign NoSuchAlgorithmException: ";
    L19:
        e = e;
        r13 = new StringBuilder();
        r14 = "sign SignatureException: ";
    L15:
        e = e;
        r13 = new StringBuilder();
        r14 = "sign Exception: ";
    L27:
        b.b("RSASign", "content or privateKey is null , or length is too short");
        return r0;
    }

    public static byte[] sign(byte[] r9, PrivateKey r10, boolean r11) {
        byte[] r0 = new byte[0];
        if (r9 == null) goto L27;
        if (r10 == null) goto L27;
        if (RSAEncrypt.isPrivateKeyLengthRight((RSAPrivateKey) r10) == false) goto L27;
        if (r11 == false) goto L12;
        Signature r12 = Signature.getInstance("SHA256WithRSA/PSS");     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
        r12.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
    L13:
        r12.initSign(r10);     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
        r12.update(r9);     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
    L31:
        return r12.sign();
    L12:
        r12 = Signature.getInstance("SHA256WithRSA");     // Catch: Exception -> L15 InvalidAlgorithmParameterException -> L17 SignatureException -> L19 InvalidKeyException -> L21 NoSuchAlgorithmException -> L23
    L17:
        e = e;
        StringBuilder r13 = new StringBuilder();
        String r14 = "sign InvalidAlgorithmParameterException: ";
    L25:
        r13.append(r14);
        r13.append(e.getMessage());
        b.b("RSASign", r13.toString());
        return r0;
    L21:
        e = e;
        r13 = new StringBuilder();
        r14 = "sign InvalidKeyException: ";
    L23:
        e = e;
        r13 = new StringBuilder();
        r14 = "sign NoSuchAlgorithmException: ";
    L19:
        e = e;
        r13 = new StringBuilder();
        r14 = "sign SignatureException: ";
    L15:
        e = e;
        r13 = new StringBuilder();
        r14 = "sign Exception: ";
    L27:
        b.b("RSASign", "content or privateKey is null , or length is too short");
        return r0;
    }

    @Deprecated
    public static boolean verifySign(String r1, String r2, String r3) {
        return a(r1, r2, r3, false);
    }

    @Deprecated
    public static boolean verifySign(String r1, String r2, PublicKey r3) {
        return a(r1, r2, r3, false);
    }

    public static boolean verifySign(ByteBuffer r9, byte[] r10, PublicKey r11, boolean r12) {
        if (r9 == null) goto L22;
        if (r11 == null) goto L22;
        if (r10 == null) goto L22;
        if (RSAEncrypt.isPublicKeyLengthRight((RSAPublicKey) r11) == false) goto L22;
        if (r12 == false) goto L13;
        Signature r13 = Signature.getInstance("SHA256WithRSA/PSS");     // Catch: Exception -> L16 GeneralSecurityException -> L18
        r13.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));     // Catch: Exception -> L16 GeneralSecurityException -> L18
    L14:
        r13.initVerify(r11);     // Catch: Exception -> L16 GeneralSecurityException -> L18
        r13.update(r9);     // Catch: Exception -> L16 GeneralSecurityException -> L18
        return r13.verify(r10);
    L13:
        r13 = Signature.getInstance("SHA256WithRSA");     // Catch: Exception -> L16 GeneralSecurityException -> L18
    L18:
        e = e;
        StringBuilder r14 = new StringBuilder();
        String r15 = "check sign exception: ";
    L20:
        r14.append(r15);
        r14.append(e.getMessage());
        b.b("RSASign", r14.toString());
        return false;
    L16:
        e = e;
        r14 = new StringBuilder();
        r15 = "exception : ";
    L22:
        b.b("RSASign", "content or publicKey is null , or length is too short");
        return false;
    }

    public static boolean verifySign(byte[] r9, byte[] r10, PublicKey r11, boolean r12) {
        if (r9 == null) goto L22;
        if (r11 == null) goto L22;
        if (r10 == null) goto L22;
        if (RSAEncrypt.isPublicKeyLengthRight((RSAPublicKey) r11) == false) goto L22;
        if (r12 == false) goto L13;
        Signature r13 = Signature.getInstance("SHA256WithRSA/PSS");     // Catch: Exception -> L16 GeneralSecurityException -> L18
        r13.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));     // Catch: Exception -> L16 GeneralSecurityException -> L18
    L14:
        r13.initVerify(r11);     // Catch: Exception -> L16 GeneralSecurityException -> L18
        r13.update(r9);     // Catch: Exception -> L16 GeneralSecurityException -> L18
        return r13.verify(r10);
    L13:
        r13 = Signature.getInstance("SHA256WithRSA");     // Catch: Exception -> L16 GeneralSecurityException -> L18
    L18:
        e = e;
        StringBuilder r14 = new StringBuilder();
        String r15 = "check sign exception: ";
    L20:
        r14.append(r15);
        r14.append(e.getMessage());
        b.b("RSASign", r14.toString());
        return false;
    L16:
        e = e;
        r14 = new StringBuilder();
        r15 = "exception : ";
    L22:
        b.b("RSASign", "content or publicKey is null , or length is too short");
        return false;
    }
}
