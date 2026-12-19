package com.huawei.secure.android.common.ssl.hostname;

import com.huawei.secure.android.common.ssl.util.g;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes4.dex */
public class BrowserCompatHostnameVerifier implements HostnameVerifier {
    public BrowserCompatHostnameVerifier() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String r5, SSLSession r6) {
        X509Certificate r7 = (X509Certificate) r6.getPeerCertificates()[0];     // Catch: SSLException -> L6
        g.a("", "verify: certificate is : " + r7.getSubjectDN().getName());     // Catch: SSLException -> L6
        b.a(r5, r7, false);     // Catch: SSLException -> L6
        return true;
    L6:
        e = move-exception;
        g.b("", "SSLException : " + e.getMessage());
        return false;
    }
}
