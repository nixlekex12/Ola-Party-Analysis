package org.conscrypt;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public interface CertPinManager {
    void checkChainPinning(String r1, List<X509Certificate> r2) throws CertificateException;
}
