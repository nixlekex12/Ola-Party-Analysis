package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgqm implements zzgqq {
    private final zzgze zza;
    private final zzgwm zzb;

    private zzgqm(zzgwm r1, zzgze r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    public static zzgqm zza(zzgwm r2) throws GeneralSecurityException {
        return new zzgqm(r2, zzgra.zza(r2.zzi()));
    }

    public static zzgqm zzb(zzgwm r2) {
        return new zzgqm(r2, zzgra.zzb(r2.zzi()));
    }

    public final zzgwm zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgqq
    public final zzgze zzd() {
        return this.zza;
    }
}
