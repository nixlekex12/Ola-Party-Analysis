package com.huawei.secure.android.common.encrypt.aes;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCbc {
    private AesCbc() {
    }

    private static int a(byte[] r2) {
        if (r2[16] != 58) goto L5;
        return 16;
    L5:
        return -1;
    }

    private static String a(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L10;
        return "";
    L10:
        return r4.substring(0, 6) + r4.substring(12, 16) + r4.substring(26, 32) + r4.substring(48);
    L7:
        e = move-exception;
        b.b("CBC", "get encryptword exception : " + e.getMessage());
        return "";
    }

    private static String a(String r5, String r6) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L11:
        return "";
    L5:
        if (TextUtils.isEmpty(r6) == true) goto L11;
        return r6.substring(0, 6) + r5.substring(0, 6) + r6.substring(6, 10) + r5.substring(6, 16) + r6.substring(10, 16) + r5.substring(16) + r6.substring(16);
    L9:
        e = move-exception;
        b.b("CBC", "mix exception: " + e.getMessage());
        goto L11
    }

    private static byte[] a(String r4, byte[] r5, byte[] r6) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r7 = "encrypt 5 content is null";
    L5:
        b.b("CBC", r7);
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
        if (r6.length >= 16) goto L21;
        r7 = "encrypt 5 iv lengh is not right";
        goto L5
    L21:
        return encrypt(r4.getBytes("UTF-8"), r5, r6);
    L19:
        e = move-exception;
        r7 = " cbc encrypt data error" + e.getMessage();
        goto L5
    }

    private static byte[] a(byte[] r3, byte[] r4) {
        byte[] r0 = new byte[r3.length + r4.length];
        System.arraycopy(r3, 0, r0, 0, r3.length);
        System.arraycopy(r4, 0, r0, r3.length, r4.length);
        return r0;
    }

    private static String b(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L10;
        return "";
    L10:
        return r4.substring(6, 12) + r4.substring(16, 26) + r4.substring(32, 48);
    L7:
        e = move-exception;
        b.b("CBC", "getIv exception : " + e.getMessage());
        return "";
    }

    private static byte[] b(byte[] r4) {
        byte[] r0 = new byte[r4.length - 16];
        System.arraycopy(r4, 16, r0, 0, r4.length - 16);
        return r0;
    }

    static String c(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return "";
    L6:
        if (r3.indexOf("security:") != (-1)) goto L9;
        return "";
    L9:
        return r3.substring(9);
    }

    private static byte[] c(byte[] r3) {
        byte[] r1 = new byte[16];
        System.arraycopy(r3, 0, r1, 0, 16);
        return r1;
    }

    static byte[] d(byte[] r4) {
        String r0 = new String(r4, "UTF-8");     // Catch: UnsupportedEncodingException -> L4
    L7:
        if (r0.startsWith("security:") == true) goto L11;
        return new byte[0];
    L11:
        if (r4.length <= 9) goto L15;
        int r1 = r4.length - 9;
        byte[] r3 = new byte[r1];
        System.arraycopy(r4, 9, r3, 0, r1);
        return r3;
    L15:
        return new byte[0];
    L4:
        e = move-exception;
        b.b("CBC", "stripCryptHead: exception : " + e.getMessage());
        r0 = "";
        goto L7
    }

    public static String decrypt(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r6 = "decrypt 1 content is null";
    L5:
        b.b("CBC", r6);
        return "";
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L10;
        r6 = "decrypt 1 key is null";
        goto L5
    L10:
        byte[] r7 = HexUtil.hexStr2ByteArray(r5);
        if (r7.length >= 16) goto L14;
        r6 = "decrypt 1 key length is not right";
        goto L5
    L14:
        return decrypt(r4, r7);
    }

    public static String decrypt(String r4, String r5, String r6) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r7 = "decrypt 3 content is null";
    L5:
        b.b("CBC", r7);
        return "";
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r7 = "decrypt 3 key is null";
        goto L5
    L11:
        if (TextUtils.isEmpty(r6) == false) goto L13;
        r7 = "decrypt 3 iv is null";
        goto L5
    L13:
        byte[] r8 = HexUtil.hexStr2ByteArray(r5);
        byte[] r9 = HexUtil.hexStr2ByteArray(r6);
        if (r8.length >= 16) goto L17;
        r7 = "decrypt 3 key length is not right";
        goto L5
    L17:
        if (r9.length >= 16) goto L20;
        r7 = "decrypt 3 iv length is not right";
        goto L5
    L20:
        return decrypt(r4, r8, r9);
    }

    public static String decrypt(String r4, byte[] r5) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r6 = "decrypt 2 content is null";
    L5:
        b.b("CBC", r6);
        return "";
    L7:
        if (r5 != null) goto L10;
        r6 = "decrypt 2 key is null";
        goto L5
    L10:
        if (r5.length >= 16) goto L12;
        r6 = "decrypt 2 key lengh is not right";
        goto L5
    L12:
        String r0 = b(r4);
        String r7 = a(r4);
        if (TextUtils.isEmpty(r0) == false) goto L16;
        r6 = "decrypt 2 iv is null";
        goto L5
    L16:
        if (TextUtils.isEmpty(r7) == false) goto L19;
        r6 = "decrypt 2 encrypt content is null";
        goto L5
    L19:
        return decrypt(r7, r5, HexUtil.hexStr2ByteArray(r0));
    }

    public static String decrypt(String r4, byte[] r5, byte[] r6) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r7 = "decrypt 4 content is null";
    L5:
        b.b("CBC", r7);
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
        if (r6.length >= 16) goto L21;
        r7 = "decrypt 4 iv lengh is not right";
        goto L5
    L21:
        return new String(decrypt(HexUtil.hexStr2ByteArray(r4), r5, r6), "UTF-8");
    L19:
        e = move-exception;
        r7 = " cbc decrypt data error" + e.getMessage();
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
        b.b("CBC", r7);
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
        if (r6.length >= 16) goto L20;
        r7 = "decrypt 6 iv length is error";
        goto L5
    L20:
        SecretKeySpec r2 = new SecretKeySpec(r5, "AES");
        Cipher r8 = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: BadPaddingException -> L23 IllegalBlockSizeException -> L25 InvalidAlgorithmParameterException -> L27 InvalidKeyException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        r8.init(2, r2, new IvParameterSpec(r6));     // Catch: BadPaddingException -> L23 IllegalBlockSizeException -> L25 InvalidAlgorithmParameterException -> L27 InvalidKeyException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        return r8.doFinal(r4);
    L27:
        e = e;
        StringBuilder r9 = new StringBuilder();
        String r10 = "InvalidAlgorithmParameterException: ";
    L35:
        r9.append(r10);
        r9.append(e.getMessage());
        String r11 = r9.toString();
    L36:
        b.b("CBC", r11);
        return new byte[0];
    L29:
        e = e;
        r9 = new StringBuilder();
        r10 = "InvalidKeyException: ";
    L33:
        e = e;
        r9 = new StringBuilder();
        r10 = "NoSuchAlgorithmException: ";
    L23:
        e = move-exception;
        b.b("CBC", "BadPaddingException: " + e.getMessage());
        r11 = "key is not right";
    L25:
        e = e;
        r9 = new StringBuilder();
        r10 = "IllegalBlockSizeException: ";
    L31:
        e = e;
        r9 = new StringBuilder();
        r10 = "NoSuchPaddingException: ";
        goto L35
    }

    public static String decryptWithCryptHead(String r3, byte[] r4) {
        if (TextUtils.isEmpty(r3) == true) goto L16;
        if (r4 == null) goto L16;
        if (r4.length < 16) goto L16;
        String r5 = c(r3);
        if ("".equals(r5) == false) goto L11;
        return "";
    L11:
        int r0 = r5.indexOf(58);
        if (r0 < 0) goto L15;
        byte[] r1 = HexUtil.hexStr2ByteArray(r5.substring(0, r0));
        return decrypt(HexUtil.byteArray2HexStr(HexUtil.hexStr2ByteArray(r5.substring(r0 + 1))), r4, r1);
    L15:
        b.b("CBC", " cbc cipherText data missing colon");
    L16:
        return "";
    }

    public static String decryptWithCryptHead(byte[] r1, byte[] r2) {
        return new String(decryptWithCryptHeadReturnByte(r1, r2), "UTF-8");
    L4:
        b.b("CBC", "decryptWithCryptHead UnsupportedEncodingException ");
        return "";
    }

    public static byte[] decryptWithCryptHeadReturnByte(byte[] r5, byte[] r6) {
        if (r5 == null) goto L19;
        if (r6 == null) goto L19;
        if (r6.length < 16) goto L19;
        byte[] r7 = d(r5);
        if (r7.length == 0) goto L11;
        int r1 = a(r7);
        if (r1 < 0) goto L16;
        byte[] r2 = Arrays.copyOf(r7, r1);
        int r3 = (r7.length - r2.length) - 1;
        byte[] r4 = new byte[r3];
        System.arraycopy(r7, r1 + 1, r4, 0, r3);
        return decrypt(r4, r6, r2);
    L16:
        b.b("CBC", " cbc cipherText data missing colon");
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
        b.b("CBC", r6);
        return "";
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L10;
        r6 = "encrypt 1 key is null";
        goto L5
    L10:
        byte[] r7 = HexUtil.hexStr2ByteArray(r5);
        if (r7.length >= 16) goto L14;
        r6 = "encrypt 1 key length is not right";
        goto L5
    L14:
        return encrypt(r4, r7);
    }

    public static String encrypt(String r4, String r5, String r6) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r7 = "encrypt 3 content is null";
    L5:
        b.b("CBC", r7);
        return "";
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r7 = "encrypt 3 key is null";
        goto L5
    L11:
        if (TextUtils.isEmpty(r6) == false) goto L13;
        r7 = "encrypt 3 iv is null";
        goto L5
    L13:
        byte[] r8 = HexUtil.hexStr2ByteArray(r5);
        byte[] r9 = HexUtil.hexStr2ByteArray(r6);
        if (r8.length >= 16) goto L17;
        r7 = "encrypt 3 key length is not right";
        goto L5
    L17:
        if (r9.length >= 16) goto L20;
        r7 = "encrypt 3 iv length is not right";
        goto L5
    L20:
        return encrypt(r4, r8, r9);
    }

    public static String encrypt(String r4, byte[] r5) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r6 = "encrypt 2 content is null";
    L5:
        b.b("CBC", r6);
        return "";
    L7:
        if (r5 != null) goto L10;
        r6 = "encrypt 2 key is null";
        goto L5
    L10:
        if (r5.length >= 16) goto L12;
        r6 = "encrypt 2 key lengh is not right";
        goto L5
    L12:
        byte[] r0 = EncryptUtil.generateSecureRandom(16);
        byte[] r7 = a(r4, r5, r0);
        if (r7 != null) goto L15;
    L19:
        return "";
    L15:
        if (r7.length == 0) goto L19;
        return a(HexUtil.byteArray2HexStr(r0), HexUtil.byteArray2HexStr(r7));
    }

    public static String encrypt(String r4, byte[] r5, byte[] r6) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        String r7 = "encrypt 4 content is null";
    L5:
        b.b("CBC", r7);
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
        if (r6.length >= 16) goto L18;
        r7 = "encrypt 4 iv lengh is not right";
        goto L5
    L18:
        return HexUtil.byteArray2HexStr(a(r4, r5, r6));
    }

    public static byte[] encrypt(byte[] r1, byte[] r2) {
        byte[] r0 = EncryptUtil.generateSecureRandom(16);
        return a(r0, encrypt(r1, r2, r0));
    }

    public static byte[] encrypt(byte[] r4, byte[] r5, byte[] r6) {
        if (r4 != null) goto L8;
        String r7 = "encrypt 6 content is null";
    L5:
        b.b("CBC", r7);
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
        if (r6.length >= 16) goto L20;
        r7 = "encrypt 6 iv length is error";
        goto L5
    L20:
        SecretKeySpec r2 = new SecretKeySpec(r5, "AES");
        Cipher r8 = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: BadPaddingException -> L23 IllegalBlockSizeException -> L25 InvalidAlgorithmParameterException -> L27 InvalidKeyException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        r8.init(1, r2, new IvParameterSpec(r6));     // Catch: BadPaddingException -> L23 IllegalBlockSizeException -> L25 InvalidAlgorithmParameterException -> L27 InvalidKeyException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        return r8.doFinal(r4);
    L27:
        e = e;
        StringBuilder r9 = new StringBuilder();
        String r10 = "InvalidAlgorithmParameterException: ";
    L35:
        r9.append(r10);
        r9.append(e.getMessage());
        b.b("CBC", r9.toString());
        return new byte[0];
    L29:
        e = e;
        r9 = new StringBuilder();
        r10 = "InvalidKeyException: ";
    L33:
        e = e;
        r9 = new StringBuilder();
        r10 = "NoSuchAlgorithmException: ";
    L23:
        e = e;
        r9 = new StringBuilder();
        r10 = "BadPaddingException: ";
    L25:
        e = e;
        r9 = new StringBuilder();
        r10 = "IllegalBlockSizeException: ";
    L31:
        e = e;
        r9 = new StringBuilder();
        r10 = "NoSuchPaddingException: ";
        goto L35
    }
}
