package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgon {
    private final zzgze zza;
    private final Class zzb;

    /* synthetic */ zzgon(zzgze r1, Class r2, zzgom r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzgon zzb(zzgol r1, zzgze r2, Class r3) {
        return new zzgok(r2, r3, r1);
    }

    public abstract zzghi zza(zzgqq r1, @Nullable zzgic r2) throws GeneralSecurityException;

    public final zzgze zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
