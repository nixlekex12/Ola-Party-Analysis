package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgpy {
    private final Class zza;
    private final Class zzb;

    /* synthetic */ zzgpy(Class r1, Class r2, zzgpx r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzgpy zzb(zzgpw r1, Class r2, Class r3) {
        return new zzgpv(r2, r3, r1);
    }

    public abstract Object zza(zzghi r1) throws GeneralSecurityException;

    public final Class zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
