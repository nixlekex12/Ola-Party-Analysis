package com.huawei.secure.android.common.encrypt.keystore.rsa;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyGenParameterSpec$Builder;
import android.text.TextUtils;
import android.util.Base64;
import com.appsflyer.e;
import com.huawei.secure.android.common.encrypt.keystore.aes.c;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RSAEncryptKS {
    static {
    }

    public RSAEncryptKS() {
    }

    private static synchronized KeyPair a(String r4, boolean r5) {
        monitor-enter(RSAEncryptKS.class);
        KeyPair r2 = null;
        if (b(r4) == false) goto L9;
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", "Key pair exits");     // Catch: Throwable -> L29
        monitor-exit(RSAEncryptKS.class);
        return null;
    L9:
        com.huawei.secure.android.common.encrypt.utils.b.c("RSAEncryptKS", "generate key pair.");     // Catch: Throwable -> L29
        KeyPairGenerator r1 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");     // Catch: Exception -> L17 InvalidAlgorithmParameterException -> L20 NoSuchProviderException -> L22 NoSuchAlgorithmException -> L24 Throwable -> L29
        if (r5 == true) goto L14;
        KeyGenParameterSpec r6 = e.a(c.a(com.huawei.secure.android.common.encrypt.keystore.aes.b.a(a.a(new KeyGenParameterSpec$Builder(r4, 2), new String[]{"SHA-256", "SHA-512"}), new String[]{"OAEPPadding"}), 2048));     // Catch: Exception -> L17 InvalidAlgorithmParameterException -> L20 NoSuchProviderException -> L22 NoSuchAlgorithmException -> L24 Throwable -> L29
    L13:
        r1.initialize(r6);     // Catch: Exception -> L17 InvalidAlgorithmParameterException -> L20 NoSuchProviderException -> L22 NoSuchAlgorithmException -> L24 Throwable -> L29
        r2 = r1.generateKeyPair();     // Catch: Exception -> L17 InvalidAlgorithmParameterException -> L20 NoSuchProviderException -> L22 NoSuchAlgorithmException -> L24 Throwable -> L29
    L27:
        monitor-exit(RSAEncryptKS.class);
        return r2;
    L14:
        r6 = e.a(c.a(com.huawei.secure.android.common.encrypt.keystore.aes.b.a(a.a(new KeyGenParameterSpec$Builder(r4, 2), new String[]{"SHA-256", "SHA-512"}), new String[]{"OAEPPadding"}), 3072));     // Catch: Exception -> L17 InvalidAlgorithmParameterException -> L20 NoSuchProviderException -> L22 NoSuchAlgorithmException -> L24 Throwable -> L29
    L17:
        e = move-exception;
        String r7 = "RSAEncryptKS";
        String r8 = "Exception: " + e.getMessage();     // Catch: Throwable -> L29
    L19:
        com.huawei.secure.android.common.encrypt.utils.b.b(r7, r8);     // Catch: Throwable -> L29
    L22:
        e = move-exception;
        r7 = "RSAEncryptKS";
        r8 = "NoSuchProviderException: " + e.getMessage();     // Catch: Throwable -> L29
    L20:
        e = move-exception;
        r7 = "RSAEncryptKS";
        r8 = "InvalidAlgorithmParameterException: " + e.getMessage();     // Catch: Throwable -> L29
    L24:
        e = move-exception;
        r7 = "RSAEncryptKS";
        r8 = "NoSuchAlgorithmException: " + e.getMessage();     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }

    private static PrivateKey a(String r4) {
        if (b(r4) == true) goto L21;
        return null;
    L21:
        KeyStore r1 = KeyStore.getInstance("AndroidKeyStore");     // Catch: Exception -> L7 IOException -> L9 NoSuchAlgorithmException -> L11 UnrecoverableKeyException -> L13 CertificateException -> L15 KeyStoreException -> L17
        r1.load(null);     // Catch: Exception -> L7 IOException -> L9 NoSuchAlgorithmException -> L11 UnrecoverableKeyException -> L13 CertificateException -> L15 KeyStoreException -> L17
    L23:
        return (PrivateKey) r1.getKey(r4, null);
    L9:
        e = e;
        StringBuilder r2 = new StringBuilder();
        String r3 = "IOException: ";
    L19:
        r2.append(r3);
        r2.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", r2.toString());
        return null;
    L17:
        e = e;
        r2 = new StringBuilder();
        r3 = "KeyStoreException: ";
    L11:
        e = e;
        r2 = new StringBuilder();
        r3 = "NoSuchAlgorithmException: ";
    L13:
        e = e;
        r2 = new StringBuilder();
        r3 = "UnrecoverableKeyException: ";
    L15:
        e = e;
        r2 = new StringBuilder();
        r3 = "CertificateException: ";
    L7:
        e = e;
        r2 = new StringBuilder();
        r3 = "Exception: ";
        goto L19
    }

    private static boolean a() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        return false;
    }

    private static byte[] a(String r7, byte[] r8, boolean r9) {
        byte[] r0 = new byte[0];
        if (TextUtils.isEmpty(r7) == true) goto L34;
        if (r8 == null) goto L34;
        if (a() == true) goto L11;
        String r10 = "sdk version is too low";
    L9:
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", r10);
        return r0;
    L11:
        PublicKey r11 = b(r7, r9);
        if (r11 != null) goto L35;
        r10 = "Public key is null";
        goto L9
    L35:
        Cipher r12 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");     // Catch: Exception -> L18 BadPaddingException -> L20 IllegalBlockSizeException -> L22 InvalidAlgorithmParameterException -> L24 InvalidKeyException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        r12.init(1, r11, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));     // Catch: Exception -> L18 BadPaddingException -> L20 IllegalBlockSizeException -> L22 InvalidAlgorithmParameterException -> L24 InvalidKeyException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        return r12.doFinal(r8);
    L24:
        e = e;
        StringBuilder r13 = new StringBuilder();
        String r14 = "InvalidAlgorithmParameterException: ";
    L32:
        r13.append(r14);
        r13.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", r13.toString());
        return r0;
    L26:
        e = e;
        r13 = new StringBuilder();
        r14 = "InvalidKeyException: ";
    L30:
        e = e;
        r13 = new StringBuilder();
        r14 = "NoSuchAlgorithmException: ";
    L20:
        e = e;
        r13 = new StringBuilder();
        r14 = "BadPaddingException: ";
    L22:
        e = e;
        r13 = new StringBuilder();
        r14 = "IllegalBlockSizeException: ";
    L28:
        e = e;
        r13 = new StringBuilder();
        r14 = "NoSuchPaddingException: ";
    L18:
        e = e;
        r13 = new StringBuilder();
        r14 = "Exception: ";
    L34:
        r10 = "alias or content is null";
        goto L9
    }

    private static PublicKey b(String r1, boolean r2) {
        if (b(r1) == true) goto L5;
        a(r1, r2);
    L5:
        Certificate r3 = c(r1);
        if (r3 != null) goto L8;
        return null;
    L8:
        return r3.getPublicKey();
    }

    private static boolean b(String r4) {
        KeyStore r2 = KeyStore.getInstance("AndroidKeyStore");     // Catch: Exception -> L7 IOException -> L9 NoSuchAlgorithmException -> L11 UnrecoverableKeyException -> L13 CertificateException -> L15 KeyStoreException -> L17
        r2.load(null);     // Catch: Exception -> L7 IOException -> L9 NoSuchAlgorithmException -> L11 UnrecoverableKeyException -> L13 CertificateException -> L15 KeyStoreException -> L17
        if (r2.getKey(r4, null) == null) goto L23;
        return true;
    L23:
        return false;
    L9:
        e = e;
        StringBuilder r3 = new StringBuilder();
        String r5 = "IOException: ";
    L19:
        r3.append(r5);
        r3.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", r3.toString());
        return false;
    L17:
        e = e;
        r3 = new StringBuilder();
        r5 = "KeyStoreException: ";
    L11:
        e = e;
        r3 = new StringBuilder();
        r5 = "NoSuchAlgorithmException: ";
    L13:
        e = e;
        r3 = new StringBuilder();
        r5 = "UnrecoverableKeyException: ";
    L15:
        e = e;
        r3 = new StringBuilder();
        r5 = "CertificateException: ";
    L7:
        e = e;
        r3 = new StringBuilder();
        r5 = "Exception: ";
        goto L19
    }

    private static Certificate c(String r4) {
        KeyStore r2 = KeyStore.getInstance("AndroidKeyStore");     // Catch: Exception -> L5 IOException -> L7 NoSuchAlgorithmException -> L9 CertificateException -> L11 KeyStoreException -> L13
        r2.load(null);     // Catch: Exception -> L5 IOException -> L7 NoSuchAlgorithmException -> L9 CertificateException -> L11 KeyStoreException -> L13
    L19:
        return r2.getCertificate(r4);
    L7:
        e = e;
        StringBuilder r3 = new StringBuilder();
        String r5 = "IOException: ";
    L15:
        r3.append(r5);
        r3.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", r3.toString());
        return null;
    L13:
        e = e;
        r3 = new StringBuilder();
        r5 = "KeyStoreException: ";
    L9:
        e = e;
        r3 = new StringBuilder();
        r5 = "NoSuchAlgorithmException: ";
    L11:
        e = e;
        r3 = new StringBuilder();
        r5 = "CertificateException: ";
    L5:
        e = e;
        r3 = new StringBuilder();
        r5 = "Exception: ";
        goto L15
    }

    @Deprecated
    public static String decrpyt(String r3, String r4) {
        return new String(decrpyt(r3, Base64.decode(r4, 0)), "UTF-8");
    L7:
        e = e;
        StringBuilder r5 = new StringBuilder();
        String r1 = "UnsupportedEncodingException: ";
    L9:
        r5.append(r1);
        r5.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", r5.toString());
        return "";
    L5:
        e = e;
        r5 = new StringBuilder();
        r1 = "Exception: ";
        goto L9
    }

    @Deprecated
    public static byte[] decrpyt(String r8, byte[] r9) {
        byte[] r0 = new byte[0];
        if (TextUtils.isEmpty(r8) == true) goto L34;
        if (r9 == null) goto L34;
        if (a() == true) goto L11;
        String r10 = "sdk version is too low";
    L9:
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", r10);
        return r0;
    L11:
        PrivateKey r11 = a(r8);
        if (r11 != null) goto L35;
        r10 = "Private key is null";
        goto L9
    L35:
        Cipher r1 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");     // Catch: Exception -> L18 BadPaddingException -> L20 IllegalBlockSizeException -> L22 InvalidAlgorithmParameterException -> L24 InvalidKeyException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        r1.init(2, r11, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));     // Catch: Exception -> L18 BadPaddingException -> L20 IllegalBlockSizeException -> L22 InvalidAlgorithmParameterException -> L24 InvalidKeyException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        return r1.doFinal(r9);
    L24:
        e = e;
        StringBuilder r12 = new StringBuilder();
        String r2 = "InvalidAlgorithmParameterException: ";
    L32:
        r12.append(r2);
        r12.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", r12.toString());
        return r0;
    L26:
        e = e;
        r12 = new StringBuilder();
        r2 = "InvalidKeyException: ";
    L30:
        e = e;
        r12 = new StringBuilder();
        r2 = "NoSuchAlgorithmException: ";
    L20:
        e = e;
        r12 = new StringBuilder();
        r2 = "BadPaddingException: ";
    L22:
        e = e;
        r12 = new StringBuilder();
        r2 = "IllegalBlockSizeException: ";
    L28:
        e = e;
        r12 = new StringBuilder();
        r2 = "NoSuchPaddingException: ";
    L18:
        e = e;
        r12 = new StringBuilder();
        r2 = "Exception: ";
    L34:
        r10 = "alias or encrypted content is null";
        goto L9
    }

    public static String decrpytNew(String r3, String r4) {
        return new String(decrpytNew(r3, Base64.decode(r4, 0)), "UTF-8");
    L7:
        e = e;
        StringBuilder r5 = new StringBuilder();
        String r1 = "UnsupportedEncodingException: ";
    L9:
        r5.append(r1);
        r5.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", r5.toString());
        return "";
    L5:
        e = e;
        r5 = new StringBuilder();
        r1 = "Exception: ";
        goto L9
    }

    public static byte[] decrpytNew(String r0, byte[] r1) {
        return decrpyt(r0, r1);
    }

    @Deprecated
    public static String encrypt(String r1, String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L12;
        return Base64.encodeToString(encrypt(r1, r2.getBytes("UTF-8")), 0);
    L6:
        e = move-exception;
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", "UnsupportedEncodingException: " + e.getMessage());
        return "";
    L12:
        return "";
    }

    @Deprecated
    public static byte[] encrypt(String r1, byte[] r2) {
        return a(r1, r2, false);
    }

    public static String encryptNew(String r1, String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L12;
        return Base64.encodeToString(encryptNew(r1, r2.getBytes("UTF-8")), 0);
    L6:
        e = move-exception;
        com.huawei.secure.android.common.encrypt.utils.b.b("RSAEncryptKS", "UnsupportedEncodingException: " + e.getMessage());
        return "";
    L12:
        return "";
    }

    public static byte[] encryptNew(String r1, byte[] r2) {
        return a(r1, r2, true);
    }
}
