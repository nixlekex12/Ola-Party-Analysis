package com.huawei.secure.android.common.encrypt.aes;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class AesGcm {
    private AesGcm() {
    }

    private static int a(byte[] r2) {
        if (r2[12] != 58) goto L5;
        return 12;
    L5:
        return -1;
    }

    private static String a(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return "";
    L5:
        if (r2.length() >= 24) goto L8;
        return "";
    L8:
        return r2.substring(24);
    }

    private static byte[] a(String r4, byte[] r5, byte[] r6) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r7 = "encrypt 5 content is null";
    L5:
        b.b("GCM", r7);
        return new byte[0];
    L7:
        if (r5 != null) goto L10;
        r7 = "encrypt 5 key is null";
        goto L5
    L10:
        if (r5.length >= 16) goto L12;
        r7 = "encrypt 5 key lengh is not right";
        goto L5
    L12:
        if (r6 != null) goto L15;
        r7 = "encrypt 5 iv is null";
        goto L5
    L15:
        if (r6.length >= 12) goto L18;
        r7 = "encrypt 5 iv lengh is not right";
        goto L5
    L18:
        if (isBuildVersionHigherThan19() == true) goto L24;
        r7 = "encrypt 5 build version not higher than 19";
        goto L5
    L24:
        return encrypt(r4.getBytes("UTF-8"), r5, r6);
    L22:
        e = move-exception;
        r7 = "GCM encrypt data error" + e.getMessage();
        goto L5
    }

    private static byte[] a(byte[] r3, byte[] r4) {
        byte[] r0 = new byte[r3.length + r4.length];
        System.arraycopy(r3, 0, r0, 0, r3.length);
        System.arraycopy(r4, 0, r0, r3.length, r4.length);
        return r0;
    }

    private static String b(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L9:
        b.b("GCM", "IV is invalid.");
        return "";
    L5:
        if (r2.length() < 24) goto L9;
        return r2.substring(0, 24);
    }

    private static byte[] b(byte[] r4) {
        byte[] r0 = new byte[r4.length - 12];
        System.arraycopy(r4, 12, r0, 0, r4.length - 12);
        return r0;
    }

    private static byte[] c(byte[] r3) {
        byte[] r1 = new byte[12];
        System.arraycopy(r3, 0, r1, 0, 12);
        return r1;
    }

    public static String decrypt(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r6 = "decrypt 1 content is null";
    L5:
        b.b("GCM", r6);
        return "";
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r6 = "decrypt 1 key is null";
        goto L5
    L11:
        if (isBuildVersionHigherThan19() == true) goto L13;
        r6 = "decrypt 1 build version not higher than 19";
        goto L5
    L13:
        byte[] r7 = HexUtil.hexStr2ByteArray(r5);
        if (r7.length >= 16) goto L17;
        r6 = "decrypt 1 key length is not right";
        goto L5
    L17:
        return decrypt(r4, r7);
    }

    public static String decrypt(String r4, String r5, String r6) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r7 = "decrypt 3 content is null";
    L5:
        b.b("GCM", r7);
        return "";
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r7 = "decrypt 3 key is null";
        goto L5
    L11:
        if (TextUtils.isEmpty(r6) == false) goto L14;
        r7 = "decrypt 3 iv is null";
        goto L5
    L14:
        if (isBuildVersionHigherThan19() == true) goto L16;
        r7 = "decrypt 3 build version not higher than 19";
        goto L5
    L16:
        byte[] r8 = HexUtil.hexStr2ByteArray(r5);
        byte[] r9 = HexUtil.hexStr2ByteArray(r6);
        if (r8.length >= 16) goto L20;
        r7 = "decrypt 3 key length is not right";
        goto L5
    L20:
        if (r9.length >= 12) goto L23;
        r7 = "decrypt 3 iv length is not right";
        goto L5
    L23:
        return decrypt(r4, r8, r9);
    }

    public static String decrypt(String r5, byte[] r6) {
        if (TextUtils.isEmpty(r5) == false) goto L7;
        String r7 = "decrypt 2 content is null";
    L5:
        b.b("GCM", r7);
        return "";
    L7:
        if (r6 != null) goto L10;
        r7 = "decrypt 2 key is null";
        goto L5
    L10:
        if (r6.length >= 16) goto L13;
        r7 = "decrypt 2 key lengh is not right";
        goto L5
    L13:
        if (isBuildVersionHigherThan19() == true) goto L29;
        r7 = "decrypt 2 build version not higher than 19";
        goto L5
    L29:
        SecretKeySpec r0 = new SecretKeySpec(r6, "AES");     // Catch: UnsupportedEncodingException -> L25 Throwable -> L27
        Cipher r8 = Cipher.getInstance("AES/GCM/NoPadding");     // Catch: UnsupportedEncodingException -> L25 Throwable -> L27
        String r3 = b(r5);     // Catch: UnsupportedEncodingException -> L25 Throwable -> L27
        String r9 = a(r5);     // Catch: UnsupportedEncodingException -> L25 Throwable -> L27
        if (TextUtils.isEmpty(r3) == false) goto L20;
        b.b("GCM", "decrypt 2 iv is null");     // Catch: UnsupportedEncodingException -> L25 Throwable -> L27
        return "";
    L20:
        if (TextUtils.isEmpty(r9) == false) goto L23;
        b.b("GCM", "decrypt 2 encrypt content is null");     // Catch: UnsupportedEncodingException -> L25 Throwable -> L27
        return "";
    L23:
        r8.init(2, r0, getGcmAlgorithmParams(HexUtil.hexStr2ByteArray(r3)));     // Catch: UnsupportedEncodingException -> L25 Throwable -> L27
        return new String(r8.doFinal(HexUtil.hexStr2ByteArray(r9)), "UTF-8");
    L27:
        e = move-exception;
        r7 = "GCM decrypt data exception: " + e.getMessage();
        goto L5
    }

    public static String decrypt(String r4, byte[] r5, byte[] r6) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r7 = "decrypt 4 content is null";
    L5:
        b.b("GCM", r7);
        return "";
    L7:
        if (r5 != null) goto L10;
        r7 = "decrypt 4 key is null";
        goto L5
    L10:
        if (r5.length >= 16) goto L12;
        r7 = "decrypt 4 key lengh is not right";
        goto L5
    L12:
        if (r6 != null) goto L15;
        r7 = "decrypt 4 iv is null";
        goto L5
    L15:
        if (r6.length >= 12) goto L18;
        r7 = "decrypt 4 iv lengh is not right";
        goto L5
    L18:
        if (isBuildVersionHigherThan19() == true) goto L24;
        r7 = "decrypt 4 build version not higher than 19";
        goto L5
    L24:
        return new String(decrypt(HexUtil.hexStr2ByteArray(r4), r5, r6), "UTF-8");
    L22:
        e = move-exception;
        r7 = "GCM decrypt data exception: " + e.getMessage();
        goto L5
    }

    public static byte[] decrypt(byte[] r1, byte[] r2) {
        byte[] r0 = c(r1);
        return decrypt(b(r1), r2, r0);
    }

    public static byte[] decrypt(byte[] r4, byte[] r5, byte[] r6) {
        if (r4 != null) goto L8;
        String r7 = "decrypt 6 content is null";
    L5:
        b.b("GCM", r7);
        return new byte[0];
    L8:
        if (r4.length != 0) goto L10;
        r7 = "decrypt 6 content length is 0";
        goto L5
    L10:
        if (r5 != null) goto L13;
        r7 = "decrypt 6 key is null";
        goto L5
    L13:
        if (r5.length >= 16) goto L15;
        r7 = "decrypt 6 key length is error";
        goto L5
    L15:
        if (r6 != null) goto L18;
        r7 = "decrypt 6 iv is null";
        goto L5
    L18:
        if (r6.length >= 12) goto L21;
        r7 = "decrypt 6 iv length is error";
        goto L5
    L21:
        if (isBuildVersionHigherThan19() == true) goto L27;
        r7 = "decrypt 6 build version not higher than 19";
        goto L5
    L27:
        SecretKeySpec r2 = new SecretKeySpec(r5, "AES");     // Catch: GeneralSecurityException -> L25
        Cipher r8 = Cipher.getInstance("AES/GCM/NoPadding");     // Catch: GeneralSecurityException -> L25
        r8.init(2, r2, getGcmAlgorithmParams(r6));     // Catch: GeneralSecurityException -> L25
        return r8.doFinal(r4);
    L25:
        e = move-exception;
        r7 = "GCM decrypt data exception: " + e.getMessage();
        goto L5
    }

    public static String decryptWithCryptHead(String r3, byte[] r4) {
        if (TextUtils.isEmpty(r3) == true) goto L16;
        if (r4 == null) goto L16;
        if (r4.length < 16) goto L16;
        String r5 = AesCbc.c(r3);
        if ("".equals(r5) == false) goto L11;
        return "";
    L11:
        int r0 = r5.indexOf(58);
        if (r0 < 0) goto L15;
        byte[] r1 = HexUtil.hexStr2ByteArray(r5.substring(0, r0));
        return decrypt(HexUtil.byteArray2HexStr(HexUtil.hexStr2ByteArray(r5.substring(r0 + 1))), r4, r1);
    L15:
        b.b("GCM", " gcm cipherText data missing colon");
    L16:
        return "";
    }

    public static String decryptWithCryptHead(byte[] r1, byte[] r2) {
        return new String(decryptWithCryptHeadReturnByte(r1, r2), "UTF-8");
    L4:
        b.b("GCM", "UnsupportedEncodingException");
        return "";
    }

    public static byte[] decryptWithCryptHeadReturnByte(byte[] r5, byte[] r6) {
        if (r5 == null) goto L19;
        if (r6 == null) goto L19;
        if (r6.length < 16) goto L19;
        byte[] r7 = AesCbc.d(r5);
        if (r7.length == 0) goto L11;
        int r1 = a(r7);
        if (r1 < 0) goto L16;
        byte[] r2 = Arrays.copyOf(r7, r1);
        int r3 = (r7.length - r2.length) - 1;
        byte[] r4 = new byte[r3];
        System.arraycopy(r7, r1 + 1, r4, 0, r3);
        return decrypt(r4, r6, r2);
    L16:
        b.b("GCM", " gcm cipherText data missing colon");
        return new byte[0];
    L11:
        return new byte[0];
    L19:
        return new byte[0];
    }

    public static String encrypt(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r6 = "encrypt 1 content is null";
    L5:
        b.b("GCM", r6);
        return "";
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r6 = "encrypt 1 key is null";
        goto L5
    L11:
        if (isBuildVersionHigherThan19() == true) goto L13;
        r6 = "encrypt 1 build version not higher than 19";
        goto L5
    L13:
        byte[] r7 = HexUtil.hexStr2ByteArray(r5);
        if (r7.length >= 16) goto L17;
        r6 = "encrypt 1 key length is not right";
        goto L5
    L17:
        return encrypt(r4, r7);
    }

    public static String encrypt(String r4, String r5, String r6) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r7 = "encrypt 3 content is null";
    L5:
        b.b("GCM", r7);
        return "";
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r7 = "encrypt 3 key is null";
        goto L5
    L11:
        if (TextUtils.isEmpty(r6) == false) goto L14;
        r7 = "encrypt 3 iv is null";
        goto L5
    L14:
        if (isBuildVersionHigherThan19() == true) goto L16;
        r7 = "encrypt 3 build version not higher than 19";
        goto L5
    L16:
        byte[] r8 = HexUtil.hexStr2ByteArray(r5);
        byte[] r9 = HexUtil.hexStr2ByteArray(r6);
        if (r8.length >= 16) goto L20;
        r7 = "encrypt 3 key length is not right";
        goto L5
    L20:
        if (r9.length >= 12) goto L23;
        r7 = "encrypt 3 iv length is not right";
        goto L5
    L23:
        return encrypt(r4, r8, r9);
    }

    public static String encrypt(String r4, byte[] r5) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r6 = "encrypt 2 content is null";
    L5:
        b.b("GCM", r6);
        return "";
    L7:
        if (r5 != null) goto L10;
        r6 = "encrypt 2 key is null";
        goto L5
    L10:
        if (r5.length >= 16) goto L13;
        r6 = "encrypt 2 key lengh is not right";
        goto L5
    L13:
        if (isBuildVersionHigherThan19() == true) goto L15;
        r6 = "encrypt 2 build version not higher than 19";
        goto L5
    L15:
        byte[] r0 = EncryptUtil.generateSecureRandom(12);
        byte[] r7 = a(r4, r5, r0);
        if (r7 != null) goto L18;
    L22:
        return "";
    L18:
        if (r7.length == 0) goto L22;
        return HexUtil.byteArray2HexStr(r0) + HexUtil.byteArray2HexStr(r7);
    }

    public static String encrypt(String r4, byte[] r5, byte[] r6) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r7 = "encrypt 4 content is null";
    L5:
        b.b("GCM", r7);
        return "";
    L7:
        if (r5 != null) goto L10;
        r7 = "encrypt 4 key is null";
        goto L5
    L10:
        if (r5.length >= 16) goto L12;
        r7 = "encrypt 4 key lengh is not right";
        goto L5
    L12:
        if (r6 != null) goto L15;
        r7 = "encrypt 4 iv is null";
        goto L5
    L15:
        if (r6.length >= 12) goto L18;
        r7 = "encrypt 4 iv lengh is not right";
        goto L5
    L18:
        if (isBuildVersionHigherThan19() == true) goto L21;
        r7 = "encrypt 4 build version not higher than 19";
        goto L5
    L21:
        return HexUtil.byteArray2HexStr(a(r4, r5, r6));
    }

    public static byte[] encrypt(byte[] r1, byte[] r2) {
        byte[] r0 = EncryptUtil.generateSecureRandom(12);
        return a(r0, encrypt(r1, r2, r0));
    }

    public static byte[] encrypt(byte[] r4, byte[] r5, byte[] r6) {
        if (r4 != null) goto L8;
        String r7 = "encrypt 6 content is null";
    L5:
        b.b("GCM", r7);
        return new byte[0];
    L8:
        if (r4.length != 0) goto L10;
        r7 = "encrypt 6 content length is 0";
        goto L5
    L10:
        if (r5 != null) goto L13;
        r7 = "encrypt 6 key is null";
        goto L5
    L13:
        if (r5.length >= 16) goto L15;
        r7 = "encrypt 6 key length is error";
        goto L5
    L15:
        if (r6 != null) goto L18;
        r7 = "encrypt 6 iv is null";
        goto L5
    L18:
        if (r6.length >= 12) goto L21;
        r7 = "encrypt 6 iv length is error";
        goto L5
    L21:
        if (isBuildVersionHigherThan19() == true) goto L27;
        r7 = "encrypt 6 build version not higher than 19";
        goto L5
    L27:
        SecretKeySpec r2 = new SecretKeySpec(r5, "AES");     // Catch: GeneralSecurityException -> L25
        Cipher r8 = Cipher.getInstance("AES/GCM/NoPadding");     // Catch: GeneralSecurityException -> L25
        r8.init(1, r2, getGcmAlgorithmParams(r6));     // Catch: GeneralSecurityException -> L25
        return r8.doFinal(r4);
    L25:
        e = move-exception;
        r7 = "GCM encrypt data error" + e.getMessage();
        goto L5
    }

    public static AlgorithmParameterSpec getGcmAlgorithmParams(byte[] r2) {
        return new GCMParameterSpec(TJ.FLAG_FORCESSE3, r2);
    }

    public static boolean isBuildVersionHigherThan19() {
        return true;
    }
}
