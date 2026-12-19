package com.google.android.gms.internal.ads;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes3.dex */
final class zzaqi extends zzaqj {
    private final byte[] zza;

    public zzaqi(X509Certificate r1, byte[] r2) {
        super(r1);
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzaqj, java.security.cert.Certificate
    public final byte[] getEncoded() throws CertificateEncodingException {
        return this.zza;
    }
}
