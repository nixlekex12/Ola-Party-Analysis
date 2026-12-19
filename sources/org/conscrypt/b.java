package org.conscrypt;

import java.net.Socket;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509ExtendedTrustManager;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ void a(X509ExtendedTrustManager r0, X509Certificate[] r1, String r2, Socket r3) {
        r0.checkClientTrusted(r1, r2, r3);
    }
}
