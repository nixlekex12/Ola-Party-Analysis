package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgpq {
    private final zzgze zza;
    private final Class zzb;

    /* synthetic */ zzgpq(zzgze r1, Class r2, zzgpp r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzgpq zzb(zzgpo r1, zzgze r2, Class r3) {
        return new zzgpn(r2, r3, r1);
    }

    public abstract zzghx zza(zzgqq r1) throws GeneralSecurityException;

    public final zzgze zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
