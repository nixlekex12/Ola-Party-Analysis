package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgor {
    private final Class zza;
    private final Class zzb;

    /* synthetic */ zzgor(Class r1, Class r2, zzgoq r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzgor zzb(zzgop r1, Class r2, Class r3) {
        return new zzgoo(r2, r3, r1);
    }

    public abstract zzgqq zza(zzghi r1, @Nullable zzgic r2) throws GeneralSecurityException;

    public final Class zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
