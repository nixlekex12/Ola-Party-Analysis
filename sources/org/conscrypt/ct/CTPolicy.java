package org.conscrypt.ct;

import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes12.dex */
public interface CTPolicy {
    boolean doesResultConformToPolicy(CTVerificationResult r1, String r2, X509Certificate[] r3);
}
