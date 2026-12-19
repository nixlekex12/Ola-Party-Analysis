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
import javax.crypto.spec.GCMParameterSpec;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class AesGcmKS {
    private static Map<String, SecretKey> g;

    static {
        g = new HashMap();
    }

    public AesGcmKS() {
    }

    private static SecretKey a(String r5) {
        com.huawei.secure.android.common.encrypt.utils.b.c("GCMKS", "load key");
        SecretKey r2 = null;
        KeyStore r3 = KeyStore.getInstance("AndroidKeyStore");     // Catch: Exception -> L8 NoSuchProviderException -> L10 InvalidAlgorithmParameterException -> L12 UnrecoverableKeyException -> L14 NoSuchAlgorithmException -> L16 CertificateException -> L18 IOException -> L20 KeyStoreException -> L22
        r3.load(null);     // Catch: Exception -> L8 NoSuchProviderException -> L10 InvalidAlgorithmParameterException -> L12 UnrecoverableKeyException -> L14 NoSuchAlgorithmException -> L16 CertificateException -> L18 IOException -> L20 KeyStoreException -> L22
        Key r4 = r3.getKey(r5, null);     // Catch: Exception -> L8 NoSuchProviderException -> L10 InvalidAlgorithmParameterException -> L12 UnrecoverableKeyException -> L14 NoSuchAlgorithmException -> L16 CertificateException -> L18 IOException -> L20 KeyStoreException -> L22
        if ((r4 instanceof SecretKey) == false) goto L6;
        r2 = (SecretKey) r4;     // Catch: Exception -> L8 NoSuchProviderException -> L10 InvalidAlgorithmParameterException -> L12 UnrecoverableKeyException -> L14 NoSuchAlgorithmException -> L16 CertificateException -> L18 IOException -> L20 KeyStoreException -> L22
    L27:
    L25:
        g.put(r5, r2);
        return r2;
    L6:
        com.huawei.secure.android.common.encrypt.utils.b.c("GCMKS", "generate key");     // Catch: Exception -> L8 NoSuchProviderException -> L10 InvalidAlgorithmParameterException -> L12 UnrecoverableKeyException -> L14 NoSuchAlgorithmException -> L16 CertificateException -> L18 IOException -> L20 KeyStoreException -> L22
        KeyGenerator r0 = KeyGenerator.getInstance("AES", "AndroidKeyStore");     // Catch: Exception -> L8 NoSuchProviderException -> L10 InvalidAlgorithmParameterException -> L12 UnrecoverableKeyException -> L14 NoSuchAlgorithmException -> L16 CertificateException -> L18 IOException -> L20 KeyStoreException -> L22
        r0.init(e.a(c.a(b.a(a.a(new KeyGenParameterSpec$Builder(r5, 3), new String[]{"GCM"}), new String[]{"NoPadding"}), 256)));     // Catch: Exception -> L8 NoSuchProviderException -> L10 InvalidAlgorithmParameterException -> L12 UnrecoverableKeyException -> L14 NoSuchAlgorithmException -> L16 CertificateException -> L18 IOException -> L20 KeyStoreException -> L22
        r2 = r0.generateKey();     // Catch: Exception -> L8 NoSuchProviderException -> L10 InvalidAlgorithmParameterException -> L12 UnrecoverableKeyException -> L14 NoSuchAlgorithmException -> L16 CertificateException -> L18 IOException -> L20 KeyStoreException -> L22
    L20:
        e = e;
        StringBuilder r6 = new StringBuilder();
        String r7 = "IOException : ";
    L24:
        r6.append(r7);
        r6.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", r6.toString());
    L12:
        e = e;
        r6 = new StringBuilder();
        r7 = "InvalidAlgorithmParameterException : ";
    L22:
        e = e;
        r6 = new StringBuilder();
        r7 = "KeyStoreException : ";
    L16:
        e = e;
        r6 = new StringBuilder();
        r7 = "NoSuchAlgorithmException : ";
    L10:
        e = e;
        r6 = new StringBuilder();
        r7 = "NoSuchProviderException : ";
    L14:
        e = e;
        r6 = new StringBuilder();
        r7 = "UnrecoverableKeyException : ";
    L18:
        e = e;
        r6 = new StringBuilder();
        r7 = "CertificateException : ";
    L8:
        e = e;
        r6 = new StringBuilder();
        r7 = "Exception: ";
        goto L24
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
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", r5);
        return "";
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        return new String(decrypt(r3, HexUtil.hexStr2ByteArray(r4)), "UTF-8");
    L9:
        e = move-exception;
        r5 = "decrypt: UnsupportedEncodingException : " + e.getMessage();
        goto L11
    }

    public static byte[] decrypt(String r4, byte[] r5) {
        byte[] r0 = new byte[0];
        if (TextUtils.isEmpty(r4) == true) goto L16;
        if (r5 == null) goto L16;
        if (a() == true) goto L12;
        String r6 = "sdk version is too low";
    L9:
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", r6);
        return r0;
    L12:
        if (r5.length > 12) goto L15;
        r6 = "Decrypt source data is invalid.";
        goto L9
    L15:
        return decrypt(b(r4), r5);
    L16:
        r6 = "alias or encrypt content is null";
        goto L9
    }

    public static byte[] decrypt(SecretKey r7, byte[] r8) {
        byte[] r0 = new byte[0];
        if (r7 != null) goto L7;
        String r9 = "Decrypt secret key is null";
    L5:
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", r9);
        return r0;
    L7:
        if (r8 != null) goto L10;
        r9 = "content is null";
        goto L5
    L10:
        if (a() == true) goto L13;
        r9 = "sdk version is too low";
        goto L5
    L13:
        if (r8.length > 12) goto L15;
        r9 = "Decrypt source data is invalid.";
        goto L5
    L15:
        byte[] r2 = Arrays.copyOf(r8, 12);
        Cipher r4 = Cipher.getInstance("AES/GCM/NoPadding");     // Catch: Exception -> L18 BadPaddingException -> L20 IllegalBlockSizeException -> L22 InvalidAlgorithmParameterException -> L24 InvalidKeyException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        r4.init(2, r7, new GCMParameterSpec(TJ.FLAG_FORCESSE3, r2));     // Catch: Exception -> L18 BadPaddingException -> L20 IllegalBlockSizeException -> L22 InvalidAlgorithmParameterException -> L24 InvalidKeyException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
    L36:
        return r4.doFinal(r8, 12, r8.length - 12);
    L24:
        e = e;
        StringBuilder r10 = new StringBuilder();
        String r3 = "InvalidAlgorithmParameterException : ";
    L32:
        r10.append(r3);
        r10.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", r10.toString());
        return r0;
    L26:
        e = e;
        r10 = new StringBuilder();
        r3 = "InvalidKeyException : ";
    L30:
        e = e;
        r10 = new StringBuilder();
        r3 = "NoSuchAlgorithmException : ";
    L20:
        e = e;
        r10 = new StringBuilder();
        r3 = "BadPaddingException : ";
    L22:
        e = e;
        r10 = new StringBuilder();
        r3 = "IllegalBlockSizeException : ";
    L28:
        e = e;
        r10 = new StringBuilder();
        r3 = "NoSuchPaddingException : ";
    L18:
        e = e;
        r10 = new StringBuilder();
        r3 = "Exception: ";
        goto L32
    }

    public static String encrypt(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L13:
        String r5 = "alias or encrypt content is null";
    L11:
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", r5);
        return "";
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        return HexUtil.byteArray2HexStr(encrypt(r3, r4.getBytes("UTF-8")));
    L9:
        e = move-exception;
        r5 = "encrypt: UnsupportedEncodingException : " + e.getMessage();
        goto L11
    }

    public static byte[] encrypt(String r3, byte[] r4) {
        byte[] r0 = new byte[0];
        if (TextUtils.isEmpty(r3) == true) goto L13;
        if (r4 == null) goto L13;
        if (a() == true) goto L12;
        String r5 = "sdk version is too low";
    L9:
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", r5);
        return r0;
    L12:
        return encrypt(b(r3), r4);
    L13:
        r5 = "alias or encrypt content is null";
        goto L9
    }

    public static byte[] encrypt(SecretKey r5, byte[] r6) {
        byte[] r1 = new byte[0];
        if (r6 != null) goto L7;
        String r7 = "content is null";
    L5:
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", r7);
        return r1;
    L7:
        if (r5 != null) goto L10;
        r7 = "secret key is null";
        goto L5
    L10:
        if (a() == true) goto L34;
        r7 = "sdk version is too low";
        goto L5
    L34:
        Cipher r3 = Cipher.getInstance("AES/GCM/NoPadding");     // Catch: Exception -> L20 InvalidKeyException -> L22 IllegalBlockSizeException -> L24 BadPaddingException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        r3.init(1, r5);     // Catch: Exception -> L20 InvalidKeyException -> L22 IllegalBlockSizeException -> L24 BadPaddingException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        byte[] r8 = r3.doFinal(r6);     // Catch: Exception -> L20 InvalidKeyException -> L22 IllegalBlockSizeException -> L24 BadPaddingException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        byte[] r9 = r3.getIV();     // Catch: Exception -> L20 InvalidKeyException -> L22 IllegalBlockSizeException -> L24 BadPaddingException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        if (r9 != null) goto L15;
    L18:
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", "IV is invalid.");     // Catch: Exception -> L20 InvalidKeyException -> L22 IllegalBlockSizeException -> L24 BadPaddingException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        return r1;
    L15:
        if (r9.length != 12) goto L18;
        byte[] r2 = Arrays.copyOf(r9, r9.length + r8.length);     // Catch: Exception -> L20 InvalidKeyException -> L22 IllegalBlockSizeException -> L24 BadPaddingException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        System.arraycopy(r8, 0, r2, r9.length, r8.length);     // Catch: Exception -> L20 InvalidKeyException -> L22 IllegalBlockSizeException -> L24 BadPaddingException -> L26 NoSuchPaddingException -> L28 NoSuchAlgorithmException -> L30
        return r2;
    L22:
        e = e;
        StringBuilder r10 = new StringBuilder();
        String r0 = "InvalidKeyException : ";
    L32:
        r10.append(r0);
        r10.append(e.getMessage());
        com.huawei.secure.android.common.encrypt.utils.b.b("GCMKS", r10.toString());
        return r1;
    L30:
        e = e;
        r10 = new StringBuilder();
        r0 = "NoSuchAlgorithmException : ";
    L26:
        e = e;
        r10 = new StringBuilder();
        r0 = "BadPaddingException : ";
    L24:
        e = e;
        r10 = new StringBuilder();
        r0 = "IllegalBlockSizeException : ";
    L28:
        e = e;
        r10 = new StringBuilder();
        r0 = "NoSuchPaddingException : ";
    L20:
        e = e;
        r10 = new StringBuilder();
        r0 = "Exception: ";
        goto L32
    }
}
