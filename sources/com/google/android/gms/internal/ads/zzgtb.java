package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgtb implements zzgro {
    private final zzgrv zza;

    public zzgtb(zzgrv r2) throws GeneralSecurityException {
        if (zzgoc.zza(2) == false) goto L7;
        this.zza = r2;
        return;
    L7:
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
