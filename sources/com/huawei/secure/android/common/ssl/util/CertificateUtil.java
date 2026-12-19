package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes4.dex */
public final class CertificateUtil {
    private CertificateUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.InputStream] */
    public static X509Certificate getHwCbgRootCA(Context r6) {
        ?? r0 = 0;
        X509Certificate r1 = null;
        KeyStore r2 = KeyStore.getInstance("bks");     // Catch: Throwable -> L14 NoSuchAlgorithmException -> L16 IOException -> L18 CertificateException -> L20 KeyStoreException -> L22
        InputStream r7 = r6.getAssets().open("hmsrootcas.bks");     // Catch: Throwable -> L14 NoSuchAlgorithmException -> L16 IOException -> L18 CertificateException -> L20 KeyStoreException -> L22
        r7.reset();     // Catch: NoSuchAlgorithmException -> L6 IOException -> L8 CertificateException -> L10 KeyStoreException -> L12 Throwable -> L28
        r2.load(r7, "".toCharArray());     // Catch: NoSuchAlgorithmException -> L6 IOException -> L8 CertificateException -> L10 KeyStoreException -> L12 Throwable -> L28
        r1 = (X509Certificate) r2.getCertificate("052root");     // Catch: NoSuchAlgorithmException -> L6 IOException -> L8 CertificateException -> L10 KeyStoreException -> L12 Throwable -> L28
        r6 = r7;
    L26:
        f.a(r6);
        return r1;
    L8:
        e = e;
    L25:
        g.b("CertificateUtil", "loadBksCA: exception : " + e.getMessage());     // Catch: Throwable -> L28
        r6 = r7;
    L12:
        e = e;
    L6:
        e = e;
    L10:
        e = e;
        goto L25
    L28:
        th = move-exception;
        r0 = r6;
        th = th;
    L30:
        f.a(r0);
        throw th;
    L18:
        e = e;
    L17:
        r7 = null;
    L22:
        e = e;
    L16:
        e = e;
    L20:
        e = e;
    L14:
        th = th;
        goto L30
    }
}
