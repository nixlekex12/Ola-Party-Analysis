package com.huawei.hms.device;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.support.log.common.Base64;
import com.huawei.hms.utils.IOUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static String a(String r3, String r4) {
        int r0 = r3.toUpperCase(Locale.getDefault()).indexOf(r4 + ContainerUtils.KEY_VALUE_DELIMITER);
        if (r0 != (-1)) goto L6;
        return null;
    L6:
        int r2 = r3.indexOf(",", r0);
        int r1 = (r0 + r4.length()) + 1;
        if (r2 == (-1)) goto L11;
        return r3.substring(r1, r2);
    L11:
        return r3.substring(r1);
    }

    public static X509Certificate a(Context r1) {
        return a(r1, "052root");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    public static X509Certificate a(Context r4, String r5) {
        ?? r1 = 0;
        if (r4 != null) goto L45;
    L43:
        HMSLog.e("X509CertUtil", "args are error");
        return null;
    L45:
        if (TextUtils.isEmpty(r5) == true) goto L43;
        KeyStore r2 = KeyStore.getInstance("bks");     // Catch: Throwable -> L26 NoSuchAlgorithmException -> L28 CertificateException -> L30 IOException -> L32 KeyStoreException -> L34
        InputStream r6 = r4.getAssets().open("hmsrootcas.bks");     // Catch: Throwable -> L26 NoSuchAlgorithmException -> L28 CertificateException -> L30 IOException -> L32 KeyStoreException -> L34
        r2.load(r6, "".toCharArray());     // Catch: NoSuchAlgorithmException -> L18 CertificateException -> L20 IOException -> L22 KeyStoreException -> L24 Throwable -> L39
        if (r2.containsAlias(r5) == true) goto L13;
        HMSLog.e("X509CertUtil", "Not include alias " + r5);     // Catch: NoSuchAlgorithmException -> L18 CertificateException -> L20 IOException -> L22 KeyStoreException -> L24 Throwable -> L39
        IOUtils.closeQuietly(r6);
        return null;
    L13:
        Certificate r7 = r2.getCertificate(r5);     // Catch: NoSuchAlgorithmException -> L18 CertificateException -> L20 IOException -> L22 KeyStoreException -> L24 Throwable -> L39
        if ((r7 instanceof X509Certificate) == false) goto L37;
        X509Certificate r8 = (X509Certificate) r7;     // Catch: NoSuchAlgorithmException -> L18 CertificateException -> L20 IOException -> L22 KeyStoreException -> L24 Throwable -> L39
        r8.checkValidity();     // Catch: NoSuchAlgorithmException -> L18 CertificateException -> L20 IOException -> L22 KeyStoreException -> L24 Throwable -> L39
        IOUtils.closeQuietly(r6);
        return r8;
    L37:
        IOUtils.closeQuietly(r6);
        return null;
    L22:
        e = e;
    L36:
        HMSLog.e("X509CertUtil", "exception:" + e.getMessage());     // Catch: Throwable -> L39
    L24:
        e = e;
    L18:
        e = e;
    L20:
        e = e;
        goto L36
    L32:
        e = e;
    L29:
        r6 = null;
    L34:
        e = e;
    L28:
        e = e;
    L30:
        e = e;
    L26:
        th = th;
    L41:
        IOUtils.closeQuietly(r1);
        throw th;
    L39:
        th = th;
        r1 = r4;
        goto L41
    }

    public static X509Certificate a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return null;
    L10:
        return a(Base64.decode(r3));
    L7:
        e = move-exception;
        HMSLog.e("X509CertUtil", "getCert failed : " + e.getMessage());
        return null;
    }

    public static X509Certificate a(byte[] r2) {
        return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(r2));
    L4:
        e = move-exception;
        HMSLog.e("X509CertUtil", "Failed to get cert: " + e.getMessage());
        return null;
    }

    public static boolean a(X509Certificate r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.getBasicConstraints() != (-1)) goto L8;
        return false;
    L8:
        boolean[] r4 = r3.getKeyUsage();
        if (5 < r4.length) goto L11;
        return false;
    L11:
        return r4[5];
    }

    public static boolean a(X509Certificate r1, String r2) {
        return b(r1, "CN", r2);
    }

    public static boolean a(X509Certificate r1, String r2, String r3) {
        return a(r1, r2.getBytes("UTF-8"), Base64.decode(r3));
    L6:
        e = move-exception;
        HMSLog.e("X509CertUtil", " plainText exception: " + e.getMessage());
        return false;
    }

    public static boolean a(X509Certificate r4, List<X509Certificate> r5) {
        if (r5 != null) goto L5;
    L31:
        return false;
    L5:
        if (r5.size() == 0) goto L31;
        if (r4 != null) goto L11;
        HMSLog.e("X509CertUtil", "rootCert is null,verify failed ");
        return false;
    L11:
        PublicKey r6 = r4.getPublicKey();
        Iterator<X509Certificate> r2 = r5.iterator();
    L13:
        if (r2.hasNext() == false) goto L30;
        X509Certificate r3 = r2.next();
        if (r3 == null) goto L28;
        r3.checkValidity();     // Catch: SignatureException -> L18 NoSuchProviderException -> L20 InvalidKeyException -> L22 NoSuchAlgorithmException -> L24 Throwable -> L26
        r3.verify(r6);     // Catch: SignatureException -> L18 NoSuchProviderException -> L20 InvalidKeyException -> L22 NoSuchAlgorithmException -> L24 Throwable -> L26
        r6 = r3.getPublicKey();     // Catch: SignatureException -> L18 NoSuchProviderException -> L20 InvalidKeyException -> L22 NoSuchAlgorithmException -> L24 Throwable -> L26
    L26:
        e = move-exception;
        HMSLog.e("X509CertUtil", "verify failed " + e.getMessage());
    L28:
        return false;
    L30:
        return a(r5);
    }

    public static boolean a(X509Certificate r1, byte[] r2, byte[] r3) {
        Signature r0 = Signature.getInstance(r1.getSigAlgName());     // Catch: InvalidKeyException -> L4 SignatureException -> L6 Throwable -> L8
        r0.initVerify(r1.getPublicKey());     // Catch: InvalidKeyException -> L4 SignatureException -> L6 Throwable -> L8
        r0.update(r2);     // Catch: InvalidKeyException -> L4 SignatureException -> L6 Throwable -> L8
        return r0.verify(r3);
    L8:
        e = move-exception;
        HMSLog.e("X509CertUtil", "failed checkSignature : " + e.getMessage());
        return false;
    }

    public static boolean a(List<X509Certificate> r4) {
        int r1 = 0;
    L4:
        if (r1 >= (r4.size() - 1)) goto L9;
        if (a(r4.get(r1)) == false) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    public static List<X509Certificate> b(String r0) {
        return b(c(r0));
    }

    public static List<X509Certificate> b(List<String> r2) {
        ArrayList r0 = new ArrayList(r2.size());
        Iterator<String> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(a(r3.next()));
        goto L4
    L6:
        return r0;
    }

    public static boolean b(X509Certificate r1, String r2) {
        return b(r1, "OU", r2);
    }

    public static boolean b(X509Certificate r1, String r2, String r3) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return false;
    L9:
        return r3.equals(a(r1.getSubjectDN().getName(), r2));
    }

    public static List<String> c(String r3) {
        JSONArray r0 = new JSONArray(r3);     // Catch: JSONException -> L12
        if (r0.length() <= 1) goto L5;
        ArrayList r4 = new ArrayList(r0.length());     // Catch: JSONException -> L12
        int r1 = 0;
    L8:
        if (r1 >= r0.length()) goto L11;
        r4.add(r0.getString(r1));     // Catch: JSONException -> L12
        r1 = r1 + 1;
        goto L8
    L11:
        return r4;
    L5:
        return Collections.emptyList();
    L12:
        e = move-exception;
        HMSLog.e("X509CertUtil", "Failed to getCertChain: " + e.getMessage());
        return Collections.emptyList();
    }
}
