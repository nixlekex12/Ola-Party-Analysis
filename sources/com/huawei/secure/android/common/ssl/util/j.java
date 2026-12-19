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
public class j {
    private Context a;

    public j(Context r1) {
        this.a = r1;
    }

    public X509Certificate a() {
        return a("hmsincas.bks", "huawei cbg application integration ca");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public X509Certificate a(String r5, String r6) {
        ?? r0 = 0;
        X509Certificate r1 = null;
        KeyStore r2 = KeyStore.getInstance("bks");     // Catch: Throwable -> L14 NoSuchAlgorithmException -> L16 IOException -> L18 CertificateException -> L20 KeyStoreException -> L22
        InputStream r7 = this.a.getAssets().open(r5);     // Catch: Throwable -> L14 NoSuchAlgorithmException -> L16 IOException -> L18 CertificateException -> L20 KeyStoreException -> L22
        r7.reset();     // Catch: NoSuchAlgorithmException -> L6 IOException -> L8 CertificateException -> L10 KeyStoreException -> L12 Throwable -> L28
        r2.load(r7, "".toCharArray());     // Catch: NoSuchAlgorithmException -> L6 IOException -> L8 CertificateException -> L10 KeyStoreException -> L12 Throwable -> L28
        r1 = (X509Certificate) r2.getCertificate(r6);     // Catch: NoSuchAlgorithmException -> L6 IOException -> L8 CertificateException -> L10 KeyStoreException -> L12 Throwable -> L28
        r5 = r7;
    L26:
        f.a(r5);
        return r1;
    L8:
        e = e;
    L25:
        g.b("X509CertificateUtil", "loadBksCA: exception : " + e.getMessage());     // Catch: Throwable -> L28
        r5 = r7;
    L12:
        e = e;
    L6:
        e = e;
    L10:
        e = e;
        goto L25
    L28:
        th = th;
        r0 = r5;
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

    public X509Certificate b() {
        return a("hmsrootcas.bks", "052root");
    }
}
