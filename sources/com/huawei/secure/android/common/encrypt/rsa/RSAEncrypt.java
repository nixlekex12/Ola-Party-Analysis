package com.huawei.secure.android.common.encrypt.rsa;

import android.text.TextUtils;
import android.util.Base64;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RSAEncrypt {
    public RSAEncrypt() {
    }

    public static String decrypt(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L9:
        b.b("RSAEncrypt", "content or private key is null");
        return "";
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        return decrypt(r1, EncryptUtil.getPrivateKey(r2));
    }

    public static String decrypt(String r4, PrivateKey r5) {
        if (TextUtils.isEmpty(r4) == true) goto L16;
        if (r5 == null) goto L16;
        if (isPrivateKeyLengthRight((RSAPrivateKey) r5) == false) goto L16;
        return new String(decrypt(Base64.decode(r4, 0), r5), "UTF-8");
    L12:
        e = e;
        StringBuilder r6 = new StringBuilder();
        String r0 = "RSA decrypt exception : ";
    L14:
        r6.append(r0);
        r6.append(e.getMessage());
        b.b("RSAEncrypt", r6.toString());
        return "";
    L10:
        e = e;
        r6 = new StringBuilder();
        r0 = "exception : ";
    L16:
        b.b("RSAEncrypt", "content or privateKey is null , or length is too short");
        return "";
    }

    public static byte[] decrypt(byte[] r4, PrivateKey r5) {
        byte[] r0 = new byte[0];
        if (r4 == null) goto L13;
        if (r5 == null) goto L13;
        if (isPrivateKeyLengthRight((RSAPrivateKey) r5) == false) goto L13;
        Cipher r2 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");     // Catch: GeneralSecurityException -> L10
        r2.init(2, r5);     // Catch: GeneralSecurityException -> L10
        return r2.doFinal(r4);
    L10:
        e = move-exception;
        b.b("RSAEncrypt", "RSA decrypt exception : " + e.getMessage());
        return r0;
    L13:
        b.b("RSAEncrypt", "content or privateKey is null , or length is too short");
        return r0;
    }

    public static String encrypt(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L9:
        b.b("RSAEncrypt", "content or public key is null");
        return "";
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        return encrypt(r1, EncryptUtil.getPublicKey(r2));
    }

    public static String encrypt(String r3, PublicKey r4) {
        if (TextUtils.isEmpty(r3) == true) goto L15;
        if (r4 == null) goto L15;
        if (isPublicKeyLengthRight((RSAPublicKey) r4) == false) goto L15;
        return Base64.encodeToString(encrypt(r3.getBytes("UTF-8"), r4), 0);
    L12:
        String r5 = "encrypt: UnsupportedEncodingException";
    L13:
        b.b("RSAEncrypt", r5);
        return "";
    L10:
        e = move-exception;
        r5 = "exception : " + e.getMessage();
    L15:
        b.b("RSAEncrypt", "content or PublicKey is null , or length is too short");
        return "";
    }

    public static byte[] encrypt(byte[] r4, PublicKey r5) {
        byte[] r0 = new byte[0];
        if (r4 == null) goto L14;
        if (r5 == null) goto L14;
        if (isPublicKeyLengthRight((RSAPublicKey) r5) == false) goto L14;
        Cipher r2 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");     // Catch: GeneralSecurityException -> L10
        r2.init(1, r5);     // Catch: GeneralSecurityException -> L10
        return r2.doFinal(r4);
    L10:
        e = move-exception;
        String r6 = "RSA encrypt exception : " + e.getMessage();
    L12:
        b.b("RSAEncrypt", r6);
        return r0;
    L14:
        r6 = "content or PublicKey is null , or length is too short";
        goto L12
    }

    public static Map<String, Key> generateRSAKeyPair(int r3) throws NoSuchAlgorithmException {
        HashMap r0 = new HashMap(2);
        if (r3 >= 2048) goto L6;
        b.b("RSAEncrypt", "generateRSAKeyPair: key length is too short");
        return r0;
    L6:
        SecureRandom r1 = EncryptUtil.genSecureRandom();
        KeyPairGenerator r2 = KeyPairGenerator.getInstance("RSA");
        r2.initialize(r3, r1);
        KeyPair r4 = r2.generateKeyPair();
        PublicKey r5 = r4.getPublic();
        PrivateKey r6 = r4.getPrivate();
        r0.put("publicKey", r5);
        r0.put("privateKey", r6);
        return r0;
    }

    public static boolean isPrivateKeyLengthRight(RSAPrivateKey r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.getModulus().bitLength() < 2048) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean isPublicKeyLengthRight(RSAPublicKey r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.getModulus().bitLength() < 2048) goto L9;
        return true;
    L9:
        return false;
    }
}
