package com.huawei.secure.android.common.encrypt.keystore.rsa;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyGenParameterSpec$Builder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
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
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RSASignKS {
    static {
    }

    public RSASignKS() {
    }

    private static synchronized KeyPair a(String r4, boolean r5) {
        monitor-enter(RSASignKS.class);
        KeyPair r2 = null;
        if (a(r4) == false) goto L30;
        com.huawei.secure.android.common.encrypt.utils.b.b("RSASignKS", "Key pair exits");     // Catch: Throwable -> L26
        monitor-exit(RSASignKS.class);
        return null;
    L30:
        KeyPairGenerator r1 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");     // Catch: InvalidAlgorithmParameterException -> L16 NoSuchProviderException -> L19 NoSuchAlgorithmException -> L21 Throwable -> L26
        if (r5 == true) goto L13;
        KeyGenParameterSpec r6 = e.a(c.a(b.a(a.a(new KeyGenParameterSpec$Builder(r4, 12), new String[]{"SHA-256", "SHA-512"}), new String[]{"PSS"}), 2048));     // Catch: InvalidAlgorithmParameterException -> L16 NoSuchProviderException -> L19 NoSuchAlgorithmException -> L21 Throwable -> L26
    L12:
        r1.initialize(r6);     // Catch: InvalidAlgorithmParameterException -> L16 NoSuchProviderException -> L19 NoSuchAlgorithmException -> L21 Throwable -> L26
        r2 = r1.generateKeyPair();     // Catch: InvalidAlgorithmParameterException -> L16 NoSuchProviderException -> L19 NoSuchAlgorithmException -> L21 Throwable -> L26
    L24:
        monitor-exit(RSASignKS.class);
        return r2;
    L13:
        r6 = e.a(c.a(b.a(a.a(new KeyGenParameterSpec$Builder(r4, 12), new String[]{"SHA-256", "SHA-512"}), new String[]{"PSS"}), 3072));     // Catch: InvalidAlgorithmParameterException -> L16 NoSuchProviderException -> L19 NoSuchAlgorithmException -> L21 Throwable -> L26
    L19:
        e = move-exception;
        String r7 = "RSASignKS";
        String r8 = "NoSuchProviderException: " + e.getMessage();     // Catch: Throwable -> L26
    L18:
        com.huawei.secure.android.common.encrypt.utils.b.b(r7, r8);     // Catch: Throwable -> L26
    L16:
        e = move-exception;
        r7 = "RSASignKS";
        r8 = "InvalidAlgorithmParameterException: " + e.getMessage();     // Catch: Throwable -> L26
    L21:
        e = move-exception;
        r7 = "RSASignKS";
        r8 = "NoSuchAlgorithmException: " + e.getMessage();     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    private static boolean a(String r4) {
        KeyStore r2 = KeyStore.getInstance("AndroidKeyStore");     // Catch: IOException -> L7 NoSuchAlgorithmException -> L9 UnrecoverableKeyException -> L11 CertificateException -> L13 KeyStoreException -> L15
        r2.load(null);     // Catch: IOException -> L7 NoSuchAlgorithmException -> L9 UnrecoverableKeyException -> L11 CertificateException -> L13 KeyStoreException -> L15
        if (r2.getKey(r4, null) == null) goto L21;
        return true;
    L21:
        return false;
    L7:
        e = e;
        StringBuilder r3 = new StringBuilder();
        String r5 = "IOException: ";
    L17:
        r3.append(r5);
        r3.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSASignKS", r3.toString());
        return false;
    L15:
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
        r5 = "UnrecoverableKeyException: ";
    L13:
        e = e;
        r3 = new StringBuilder();
        r5 = "CertificateException: ";
        goto L17
    }

    private static boolean a(String r3, byte[] r4, byte[] r5, boolean r6) {
        if (TextUtils.isEmpty(r3) == true) goto L27;
        if (r4 == null) goto L27;
        if (r5 == null) goto L27;
        if (isBuildVersionHigherThan22() == true) goto L12;
        String r7 = "sdk version is too low";
    L10:
        com.huawei.secure.android.common.encrypt.utils.b.b("RSASignKS", r7);
        return false;
    L12:
        KeyStore.Entry r8 = b(r3, r6);
        if ((r8 instanceof KeyStore.PrivateKeyEntry) == true) goto L28;
        r7 = "Not an instance of a PrivateKeyEntry";
        goto L10
    L28:
        Signature r9 = Signature.getInstance("SHA256withRSA/PSS");     // Catch: Exception -> L17 InvalidKeyException -> L19 SignatureException -> L21 NoSuchAlgorithmException -> L23
        r9.initVerify(((KeyStore.PrivateKeyEntry) r8).getCertificate());     // Catch: Exception -> L17 InvalidKeyException -> L19 SignatureException -> L21 NoSuchAlgorithmException -> L23
        r9.update(r4);     // Catch: Exception -> L17 InvalidKeyException -> L19 SignatureException -> L21 NoSuchAlgorithmException -> L23
    L30:
        return r9.verify(r5);
    L19:
        e = e;
        StringBuilder r10 = new StringBuilder();
        String r11 = "InvalidKeyException: ";
    L25:
        r10.append(r11);
        r10.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSASignKS", r10.toString());
        return false;
    L23:
        e = e;
        r10 = new StringBuilder();
        r11 = "NoSuchAlgorithmException: ";
    L21:
        e = e;
        r10 = new StringBuilder();
        r11 = "SignatureException: ";
    L17:
        e = e;
        r10 = new StringBuilder();
        r11 = "Exception: ";
    L27:
        r7 = "alias or content or sign value is null";
        goto L10
    }

    private static byte[] a(String r3, byte[] r4, boolean r5) {
        byte[] r0 = new byte[0];
        if (TextUtils.isEmpty(r3) == true) goto L26;
        if (r4 == null) goto L26;
        if (isBuildVersionHigherThan22() == true) goto L11;
        String r6 = "sdk version is too low";
    L9:
        com.huawei.secure.android.common.encrypt.utils.b.b("RSASignKS", r6);
        return r0;
    L11:
        KeyStore.Entry r7 = b(r3, r5);
        if ((r7 instanceof KeyStore.PrivateKeyEntry) == true) goto L27;
        r6 = "Not an instance of a PrivateKeyEntry";
        goto L9
    L27:
        Signature r8 = Signature.getInstance("SHA256withRSA/PSS");     // Catch: Exception -> L16 InvalidKeyException -> L18 SignatureException -> L20 NoSuchAlgorithmException -> L22
        r8.initSign(((KeyStore.PrivateKeyEntry) r7).getPrivateKey());     // Catch: Exception -> L16 InvalidKeyException -> L18 SignatureException -> L20 NoSuchAlgorithmException -> L22
        r8.update(r4);     // Catch: Exception -> L16 InvalidKeyException -> L18 SignatureException -> L20 NoSuchAlgorithmException -> L22
        return r8.sign();
    L18:
        e = e;
        StringBuilder r9 = new StringBuilder();
        String r10 = "InvalidKeyException: ";
    L24:
        r9.append(r10);
        r9.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSASignKS", r9.toString());
        return r0;
    L22:
        e = e;
        r9 = new StringBuilder();
        r10 = "NoSuchAlgorithmException: ";
    L20:
        e = e;
        r9 = new StringBuilder();
        r10 = "SignatureException: ";
    L16:
        e = e;
        r9 = new StringBuilder();
        r10 = "Exception: ";
    L26:
        r6 = "alias or content is null";
        goto L9
    }

    private static KeyStore.Entry b(String r3, boolean r4) {
        if (a(r3) == true) goto L20;
        a(r3, r4);
    L20:
        KeyStore r1 = KeyStore.getInstance("AndroidKeyStore");     // Catch: UnrecoverableEntryException -> L8 IOException -> L10 NoSuchAlgorithmException -> L12 CertificateException -> L14 KeyStoreException -> L16
        r1.load(null);     // Catch: UnrecoverableEntryException -> L8 IOException -> L10 NoSuchAlgorithmException -> L12 CertificateException -> L14 KeyStoreException -> L16
    L22:
        return r1.getEntry(r3, null);
    L10:
        e = e;
        StringBuilder r2 = new StringBuilder();
        String r5 = "IOException: ";
    L18:
        r2.append(r5);
        r2.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("RSASignKS", r2.toString());
        return null;
    L16:
        e = e;
        r2 = new StringBuilder();
        r5 = "KeyStoreException: ";
    L12:
        e = e;
        r2 = new StringBuilder();
        r5 = "NoSuchAlgorithmException: ";
    L8:
        e = e;
        r2 = new StringBuilder();
        r5 = "UnrecoverableEntryException: ";
    L14:
        e = e;
        r2 = new StringBuilder();
        r5 = "CertificateException: ";
        goto L18
    }

    public static boolean isBuildVersionHigherThan22() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        return false;
    }

    @Deprecated
    public static String sign(String r1, String r2) {
        return Base64.encodeToString(sign(r1, r2.getBytes("UTF-8")), 0);
    L4:
        e = move-exception;
        Log.e("RSASignKS", "sign UnsupportedEncodingException : " + e.getMessage());
        return "";
    }

    @Deprecated
    public static byte[] sign(String r1, byte[] r2) {
        return a(r1, r2, false);
    }

    public static String signNew(String r1, String r2) {
        return Base64.encodeToString(signNew(r1, r2.getBytes("UTF-8")), 0);
    L4:
        e = move-exception;
        Log.e("RSASignKS", "sign UnsupportedEncodingException : " + e.getMessage());
        return "";
    }

    public static byte[] signNew(String r1, byte[] r2) {
        return a(r1, r2, true);
    }

    @Deprecated
    public static boolean verifySign(String r3, String r4, String r5) {
        return verifySign(r3, r4.getBytes("UTF-8"), Base64.decode(r5, 0));
    L7:
        e = move-exception;
        Log.e("RSASignKS", "verifySign UnsupportedEncodingException: " + e.getMessage());
    L9:
        return false;
    L5:
        e = move-exception;
        com.huawei.secure.android.common.encrypt.utils.b.b("RSASignKS", "base64 decode Exception" + e.getMessage());
        goto L9
    }

    @Deprecated
    public static boolean verifySign(String r1, byte[] r2, byte[] r3) {
        return a(r1, r2, r3, false);
    }

    public static boolean verifySignNew(String r3, String r4, String r5) {
        return verifySignNew(r3, r4.getBytes("UTF-8"), Base64.decode(r5, 0));
    L7:
        e = move-exception;
        Log.e("RSASignKS", "verifySign UnsupportedEncodingException: " + e.getMessage());
    L9:
        return false;
    L5:
        e = move-exception;
        com.huawei.secure.android.common.encrypt.utils.b.b("RSASignKS", "base64 decode Exception" + e.getMessage());
        goto L9
    }

    public static boolean verifySignNew(String r1, byte[] r2, byte[] r3) {
        return a(r1, r2, r3, true);
    }
}
