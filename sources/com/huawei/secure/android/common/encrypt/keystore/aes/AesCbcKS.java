package com.huawei.secure.android.common.encrypt.keystore.aes;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec$Builder;
import android.text.TextUtils;
import com.appsflyer.e;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public class AesCbcKS {
    private static Map<String, SecretKey> g;

    static {
        g = new HashMap();
    }

    public AesCbcKS() {
    }

    private static synchronized SecretKey a(String r5) {
        monitor-enter(AesCbcKS.class);
        com.huawei.secure.android.common.encrypt.utils.b.c("CBCKS", "load key");     // Catch: Throwable -> L33
        SecretKey r1 = null;
        KeyStore r2 = KeyStore.getInstance("AndroidKeyStore");     // Catch: Exception -> L13 NoSuchProviderException -> L16 InvalidAlgorithmParameterException -> L18 UnrecoverableKeyException -> L20 NoSuchAlgorithmException -> L22 CertificateException -> L24 IOException -> L26 KeyStoreException -> L28 Throwable -> L33
        r2.load(null);     // Catch: Exception -> L13 NoSuchProviderException -> L16 InvalidAlgorithmParameterException -> L18 UnrecoverableKeyException -> L20 NoSuchAlgorithmException -> L22 CertificateException -> L24 IOException -> L26 KeyStoreException -> L28 Throwable -> L33
        Key r3 = r2.getKey(r5, null);     // Catch: Exception -> L13 NoSuchProviderException -> L16 InvalidAlgorithmParameterException -> L18 UnrecoverableKeyException -> L20 NoSuchAlgorithmException -> L22 CertificateException -> L24 IOException -> L26 KeyStoreException -> L28 Throwable -> L33
        if (r3 != null) goto L9;
    L11:
        com.huawei.secure.android.common.encrypt.utils.b.c("CBCKS", "generate key");     // Catch: Exception -> L13 NoSuchProviderException -> L16 InvalidAlgorithmParameterException -> L18 UnrecoverableKeyException -> L20 NoSuchAlgorithmException -> L22 CertificateException -> L24 IOException -> L26 KeyStoreException -> L28 Throwable -> L33
        KeyGenerator r4 = KeyGenerator.getInstance("AES", "AndroidKeyStore");     // Catch: Exception -> L13 NoSuchProviderException -> L16 InvalidAlgorithmParameterException -> L18 UnrecoverableKeyException -> L20 NoSuchAlgorithmException -> L22 CertificateException -> L24 IOException -> L26 KeyStoreException -> L28 Throwable -> L33
        r4.init(e.a(c.a(b.a(a.a(new KeyGenParameterSpec$Builder(r5, 3), new String[]{"CBC"}), new String[]{"PKCS7Padding"}), 256)));     // Catch: Exception -> L13 NoSuchProviderException -> L16 InvalidAlgorithmParameterException -> L18 UnrecoverableKeyException -> L20 NoSuchAlgorithmException -> L22 CertificateException -> L24 IOException -> L26 KeyStoreException -> L28 Throwable -> L33
        r1 = r4.generateKey();     // Catch: Exception -> L13 NoSuchProviderException -> L16 InvalidAlgorithmParameterException -> L18 UnrecoverableKeyException -> L20 NoSuchAlgorithmException -> L22 CertificateException -> L24 IOException -> L26 KeyStoreException -> L28 Throwable -> L33
    L38:
    L41:
    L43:
    L45:
    L47:
    L49:
    L30:
        g.put(r5, r1);     // Catch: Throwable -> L33
        monitor-exit(AesCbcKS.class);
        return r1;
    L9:
        if ((r3 instanceof SecretKey) == false) goto L11;
        r1 = (SecretKey) r3;     // Catch: Exception -> L13 NoSuchProviderException -> L16 InvalidAlgorithmParameterException -> L18 UnrecoverableKeyException -> L20 NoSuchAlgorithmException -> L22 CertificateException -> L24 IOException -> L26 KeyStoreException -> L28 Throwable -> L33
    L22:
        e = move-exception;
        String r6 = "NoSuchAlgorithmException: " + e.getMessage();     // Catch: Throwable -> L33
        String r7 = "CBCKS";
    L15:
        com.huawei.secure.android.common.encrypt.utils.b.b(r7, r6);     // Catch: Throwable -> L33
    L20:
        e = move-exception;
        r6 = "UnrecoverableKeyException: " + e.getMessage();     // Catch: Throwable -> L33
        r7 = "CBCKS";
    L24:
        e = move-exception;
        r6 = "CertificateException: " + e.getMessage();     // Catch: Throwable -> L33
        r7 = "CBCKS";
    L16:
        e = move-exception;
        r6 = "NoSuchProviderException: " + e.getMessage();     // Catch: Throwable -> L33
        r7 = "CBCKS";
    L26:
        e = move-exception;
        r6 = "IOException: " + e.getMessage();     // Catch: Throwable -> L33
        r7 = "CBCKS";
    L28:
        e = move-exception;
        r6 = "KeyStoreException: " + e.getMessage();     // Catch: Throwable -> L33
        r7 = "CBCKS";
    L18:
        e = move-exception;
        r6 = "InvalidAlgorithmParameterException: " + e.getMessage();     // Catch: Throwable -> L33
        r7 = "CBCKS";
    L13:
        e = move-exception;
        r6 = "Exception: " + e.getMessage();     // Catch: Throwable -> L33
        r7 = "CBCKS";
    L33:
        th = move-exception;
        throw th;
    }

    private static boolean a() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        return false;
    }

    private static SecretKey b(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return null;
    L7:
        if (g.get(r1) != null) goto L10;
        a(r1);
    L10:
        return g.get(r1);
    }

    public static String decrypt(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L13:
        String r5 = "alias or encrypt content is null";
    L11:
        com.huawei.secure.android.common.encrypt.utils.b.b("CBCKS", r5);
        return "";
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        return new String(decrypt(r3, HexUtil.hexStr2ByteArray(r4)), "UTF-8");
    L10:
        r5 = "encrypt: UnsupportedEncodingException";
        goto L11
    }

    public static byte[] decrypt(String r7, byte[] r8) {
        byte[] r0 = new byte[0];
        if (TextUtils.isEmpty(r7) == true) goto L36;
        if (r8 == null) goto L36;
        if (a() == true) goto L12;
        String r9 = "sdk version is too low";
    L9:
        com.huawei.secure.android.common.encrypt.utils.b.b("CBCKS", r9);
        return r0;
    L12:
        if (r8.length > 16) goto L14;
        r9 = "Decrypt source data is invalid.";
        goto L9
    L14:
        SecretKey r10 = b(r7);
        if (r10 != null) goto L17;
        r9 = "decrypt secret key is null";
        goto L9
    L17:
        byte[] r1 = Arrays.copyOf(r8, 16);
        Cipher r4 = Cipher.getInstance("AES/CBC/PKCS7Padding");     // Catch: Exception -> L20 BadPaddingException -> L22 IllegalBlockSizeException -> L24 InvalidAlgorithmParameterException -> L26 InvalidKeyException -> L28 NoSuchPaddingException -> L30 NoSuchAlgorithmException -> L32
        r4.init(2, r10, new IvParameterSpec(r1));     // Catch: Exception -> L20 BadPaddingException -> L22 IllegalBlockSizeException -> L24 InvalidAlgorithmParameterException -> L26 InvalidKeyException -> L28 NoSuchPaddingException -> L30 NoSuchAlgorithmException -> L32
        return r4.doFinal(r8, 16, r8.length - 16);
    L26:
        e = e;
        StringBuilder r11 = new StringBuilder();
        String r2 = "InvalidAlgorithmParameterException: ";
    L34:
        r11.append(r2);
        r11.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("CBCKS", r11.toString());
        return r0;
    L28:
        e = e;
        r11 = new StringBuilder();
        r2 = "InvalidKeyException: ";
    L32:
        e = e;
        r11 = new StringBuilder();
        r2 = "NoSuchAlgorithmException: ";
    L22:
        e = e;
        r11 = new StringBuilder();
        r2 = "BadPaddingException: ";
    L24:
        e = e;
        r11 = new StringBuilder();
        r2 = "IllegalBlockSizeException: ";
    L30:
        e = e;
        r11 = new StringBuilder();
        r2 = "NoSuchPaddingException: ";
    L20:
        e = e;
        r11 = new StringBuilder();
        r2 = "Exception: ";
    L36:
        r9 = "alias or encrypt content is null";
        goto L9
    }

    public static String encrypt(String r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L10;
        String r5 = "encrypt 1 content is null";
    L5:
        com.huawei.secure.android.common.encrypt.utils.b.b("CBCKS", r5);
        return "";
    L10:
        return HexUtil.byteArray2HexStr(encrypt(r3, r4.getBytes("UTF-8")));
    L9:
        r5 = "encrypt: UnsupportedEncodingException";
        goto L5
    }

    public static byte[] encrypt(String r5, byte[] r6) {
        byte[] r1 = new byte[0];
        if (TextUtils.isEmpty(r5) == true) goto L37;
        if (r6 == null) goto L37;
        if (a() == true) goto L38;
        String r7 = "sdk version is too low";
    L9:
        com.huawei.secure.android.common.encrypt.utils.b.b("CBCKS", r7);
        return r1;
    L38:
        Cipher r2 = Cipher.getInstance("AES/CBC/PKCS7Padding");     // Catch: Exception -> L23 InvalidKeyException -> L25 IllegalBlockSizeException -> L27 BadPaddingException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        SecretKey r8 = b(r5);     // Catch: Exception -> L23 InvalidKeyException -> L25 IllegalBlockSizeException -> L27 BadPaddingException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        if (r8 != null) goto L15;
        com.huawei.secure.android.common.encrypt.utils.b.b("CBCKS", "encrypt secret key is null");     // Catch: Exception -> L23 InvalidKeyException -> L25 IllegalBlockSizeException -> L27 BadPaddingException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        return r1;
    L15:
        r2.init(1, r8);     // Catch: Exception -> L23 InvalidKeyException -> L25 IllegalBlockSizeException -> L27 BadPaddingException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        byte[] r9 = r2.doFinal(r6);     // Catch: Exception -> L23 InvalidKeyException -> L25 IllegalBlockSizeException -> L27 BadPaddingException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        byte[] r10 = r2.getIV();     // Catch: Exception -> L23 InvalidKeyException -> L25 IllegalBlockSizeException -> L27 BadPaddingException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        if (r10 != null) goto L18;
    L21:
        com.huawei.secure.android.common.encrypt.utils.b.b("CBCKS", "IV is invalid.");     // Catch: Exception -> L23 InvalidKeyException -> L25 IllegalBlockSizeException -> L27 BadPaddingException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        return r1;
    L18:
        if (r10.length != 16) goto L21;
        byte[] r3 = Arrays.copyOf(r10, r10.length + r9.length);     // Catch: Exception -> L23 InvalidKeyException -> L25 IllegalBlockSizeException -> L27 BadPaddingException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        System.arraycopy(r9, 0, r3, r10.length, r9.length);     // Catch: Exception -> L23 InvalidKeyException -> L25 IllegalBlockSizeException -> L27 BadPaddingException -> L29 NoSuchPaddingException -> L31 NoSuchAlgorithmException -> L33
        return r3;
    L25:
        e = e;
        StringBuilder r11 = new StringBuilder();
        String r0 = "InvalidKeyException: ";
    L35:
        r11.append(r0);
        r11.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("CBCKS", r11.toString());
        return r1;
    L33:
        e = e;
        r11 = new StringBuilder();
        r0 = "NoSuchAlgorithmException: ";
    L29:
        e = e;
        r11 = new StringBuilder();
        r0 = "BadPaddingException: ";
    L27:
        e = e;
        r11 = new StringBuilder();
        r0 = "IllegalBlockSizeException: ";
    L31:
        e = e;
        r11 = new StringBuilder();
        r0 = "NoSuchPaddingException: ";
    L23:
        e = e;
        r11 = new StringBuilder();
        r0 = "Exception: ";
    L37:
        r7 = "alias or encrypt content is null";
        goto L9
    }
}
