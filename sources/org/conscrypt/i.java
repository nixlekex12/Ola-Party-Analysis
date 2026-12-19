package org.conscrypt;

import java.security.cert.CertPathChecker;
import java.security.cert.CertPathValidator;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class i {
    public static /* bridge */ /* synthetic */ CertPathChecker a(CertPathValidator r0) {
        return r0.getRevocationChecker();
    }
}
