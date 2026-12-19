package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import com.huawei.secure.android.common.ssl.util.g;
import com.huawei.secure.android.common.ssl.util.j;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes4.dex */
public class WebViewSSLCheck {
    static {
    }

    public WebViewSSLCheck() {
    }

    public static void checkServerCertificateNew(SslErrorHandler r1, SslError r2, Context r3) {
        checkServerCertificateNew(r1, r2, null, r3, null);
    }

    public static void checkServerCertificateNew(SslErrorHandler r4, SslError r5, String r6, Context r7, WebViewSSLCheckThread.Callback r8) {
        g.c("WebViewSSLCheck", " error type : " + r5.getPrimaryError() + " , cn is : " + r5.getCertificate().getIssuedTo().getCName());
        X509Certificate r9 = com.huawei.secure.android.common.ssl.util.b.a(r5.getCertificate());
        X509Certificate r0 = new j(r7).a();
        g.a("WebViewSSLCheck", "checkServerCertificateNew: error certificate is : " + r9);
        if (com.huawei.secure.android.common.ssl.util.b.a(r0, r9) == false) goto L9;
        g.c("WebViewSSLCheck", "checkServerCertificateNew: proceed");
        if (r8 == null) goto L7;
        r8.onProceed(r7, r6);
        return;
    L7:
        r4.proceed();
        return;
    L9:
        g.b("WebViewSSLCheck", "checkServerCertificateNew: cancel");
        if (r8 == null) goto L12;
        r8.onCancel(r7, r6);
        return;
    L12:
        r4.cancel();
    }

    public static boolean checkServerCertificateNew(String r0, SslError r1) {
        return checkServerCertificateNew(com.huawei.secure.android.common.ssl.util.b.a(r0), r1);
    }

    public static boolean checkServerCertificateNew(X509Certificate r0, SslError r1) {
        return com.huawei.secure.android.common.ssl.util.b.a(r0, com.huawei.secure.android.common.ssl.util.b.a(r1.getCertificate()));
    }
}
