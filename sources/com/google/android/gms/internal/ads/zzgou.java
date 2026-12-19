package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgou extends zzghi {
    private final zzgql zza;

    public zzgou(zzgql r1, @Nullable zzgic r2) throws GeneralSecurityException {
        zzc(r1, r2);
        this.zza = r1;
    }

    private static void zzc(zzgql r0, @Nullable zzgic r1) throws GeneralSecurityException {
        int r2 = zzgot.zzb[r0.zzb().ordinal()];
    }

    public final zzgql zza(@Nullable zzgic r2) throws GeneralSecurityException {
        zzc(this.zza, r2);
        return this.zza;
    }

    @Nullable
    public final Integer zzb() {
        return this.zza.zzf();
    }
}
