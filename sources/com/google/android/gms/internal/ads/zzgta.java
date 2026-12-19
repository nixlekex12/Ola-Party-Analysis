package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgta implements zzgro {
    private final zzgre zza;

    public zzgta(zzgre r2) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        this.zza = r2;
        return;
    L7:
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }
}
