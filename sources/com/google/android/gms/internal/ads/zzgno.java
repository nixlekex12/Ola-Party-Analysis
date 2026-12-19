package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgno extends zzgnp {
    public zzgno(byte[] r1) throws GeneralSecurityException {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzgnp
    final zzgnn zza(byte[] r2, int r3) throws InvalidKeyException {
        return new zzgnm(r2, r3);
    }
}
