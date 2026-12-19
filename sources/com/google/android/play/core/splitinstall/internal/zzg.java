package com.google.android.play.core.splitinstall.internal;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes3.dex */
final class zzg extends zzh {
    private final byte[] zza;

    public zzg(X509Certificate r1, byte[] r2) {
        super(r1);
        this.zza = r2;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzh, java.security.cert.Certificate
    public final byte[] getEncoded() throws CertificateEncodingException {
        return this.zza;
    }
}
