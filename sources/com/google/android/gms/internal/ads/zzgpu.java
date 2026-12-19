package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgpu {
    private final Class zza;
    private final Class zzb;

    /* synthetic */ zzgpu(Class r1, Class r2, zzgpt r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzgpu zzb(zzgps r1, Class r2, Class r3) {
        return new zzgpr(r2, r3, r1);
    }

    public abstract zzgqq zza(zzghx r1) throws GeneralSecurityException;

    public final Class zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
