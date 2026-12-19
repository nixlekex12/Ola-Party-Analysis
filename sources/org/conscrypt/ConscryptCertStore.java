package org.conscrypt;

import java.security.cert.X509Certificate;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public interface ConscryptCertStore {
    Set<X509Certificate> findAllIssuers(X509Certificate r1);

    X509Certificate getTrustAnchor(X509Certificate r1);
}
