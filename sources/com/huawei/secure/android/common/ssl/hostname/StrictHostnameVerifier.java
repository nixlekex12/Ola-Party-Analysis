package com.huawei.secure.android.common.ssl.hostname;

import com.huawei.secure.android.common.ssl.util.g;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes4.dex */
public class StrictHostnameVerifier implements HostnameVerifier {
    public StrictHostnameVerifier() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String r5, SSLSession r6) {
        X509Certificate r7 = (X509Certificate) r6.getPeerCertificates()[0];     // Catch: SSLException -> L5
        g.a("", "verify: certificate is : " + r7.getSubjectDN().getName());     // Catch: SSLException -> L5
        b.a(r5, r7, true);     // Catch: SSLException -> L5
        return true;
    L5:
        e = move-exception;
        g.b("", "SSLException : " + e.getMessage());
        return false;
    }
}
