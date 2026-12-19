package org.conscrypt;

import java.security.cert.X509Certificate;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes12.dex */
public interface ConscryptHostnameVerifier {
    boolean verify(X509Certificate[] r1, String r2, SSLSession r3);
}
