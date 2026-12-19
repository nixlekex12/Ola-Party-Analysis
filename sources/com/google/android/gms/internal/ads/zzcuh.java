package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcuh {
    private final zzdca zza;

    @Nullable
    private final zzdeh zzb;

    public zzcuh(zzdca r1, @Nullable zzdeh r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzdca zza() {
        return this.zza;
    }

    @Nullable
    final zzdeh zzb() {
        return this.zzb;
    }

    final zzdha zzc() {
        zzdeh r0 = this.zzb;
        if (r0 == null) goto L7;
        return new zzdha(r0, zzcci.zzf);
    L7:
        return new zzdha(new zzcug(this), zzcci.zzf);
    }
}
