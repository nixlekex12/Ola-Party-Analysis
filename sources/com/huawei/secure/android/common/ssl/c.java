package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.g;
import com.huawei.secure.android.common.ssl.util.j;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public class c implements X509TrustManager {
    private X509Certificate a;
    private List<X509TrustManager> b;

    public c(Context r2) {
        this.b = new ArrayList();
        if (r2 == null) goto L10;
        com.huawei.secure.android.common.ssl.util.c.a(r2);
        X509Certificate r3 = new j(r2).b();
        this.a = r3;
        if (r3 == null) goto L8;
        return;
    L8:
        throw new NullPointerException("WebViewX509TrustManger cannot get cbg root ca");
    L10:
        throw new NullPointerException("WebViewX509TrustManger context is null");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] r3, String r4) throws CertificateException {
        g.c("WebViewX509TrustManger", "checkClientTrusted");
        if (this.b.isEmpty() == true) goto L7;
        this.b.get(0).checkClientTrusted(r3, r4);
        return;
    L7:
        throw new CertificateException("checkClientTrusted CertificateException");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] r5, String r6) throws CertificateException {
        g.c("WebViewX509TrustManger", "checkServerTrusted");
        boolean r0 = false;
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L6;
        g.a("WebViewX509TrustManger", "checkServerTrusted " + r1 + " : " + r5[r1].getIssuerDN().getName());
        r1 = r1 + 1;
        goto L4
    L6:
        X509Certificate[] r2 = new X509Certificate[r5.length];
        int r3 = 0;
    L8:
        if (r3 >= r5.length) goto L10;
        r2[r3] = r5[(r5.length - 1) - r3];
        r3 = r3 + 1;
        goto L8
    L10:
        CertificateException e = new CertificateException("CBG root CA CertificateException");
        r0 = com.huawei.secure.android.common.ssl.util.b.a(this.a, r2);     // Catch: CertificateException -> L13 SignatureException -> L16 InvalidKeyException -> L18 NoSuchAlgorithmException -> L20 NoSuchProviderException -> L22
    L25:
        if (r0 == false) goto L27;
        return;
    L27:
        throw e;
    L18:
        e = e;
        StringBuilder r4 = new StringBuilder();
        String r7 = "checkServerTrusted InvalidKeyException: ";
    L24:
        r4.append(r7);
        r4.append(e.getMessage());
        String r8 = r4.toString();
    L15:
        g.b("WebViewX509TrustManger", r8);
    L20:
        e = e;
        r4 = new StringBuilder();
        r7 = "checkServerTrusted NoSuchAlgorithmException: ";
    L22:
        e = e;
        r4 = new StringBuilder();
        r7 = "checkServerTrusted NoSuchProviderException: ";
    L16:
        e = e;
        r4 = new StringBuilder();
        r7 = "checkServerTrusted SignatureException: ";
    L13:
        e = e;
        r8 = "checkServerTrusted CertificateException: " + e.getMessage();
        goto L15
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        ArrayList r0 = new ArrayList();     // Catch: Exception -> L8
        Iterator<X509TrustManager> r1 = this.b.iterator();     // Catch: Exception -> L8
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.addAll(Arrays.asList(r1.next().getAcceptedIssuers()));     // Catch: Exception -> L8
        goto L4
    L6:
        return (X509Certificate[]) r0.toArray(new X509Certificate[r0.size()]);
    L8:
        e = move-exception;
        g.b("WebViewX509TrustManger", "getAcceptedIssuers exception : " + e.getMessage());
        return new X509Certificate[0];
    }
}
