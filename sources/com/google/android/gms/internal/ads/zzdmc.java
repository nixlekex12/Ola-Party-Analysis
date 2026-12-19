package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdmc {
    zzbiw zza;
    zzbit zzb;
    zzbjj zzc;
    zzbjg zzd;
    zzboi zze;
    final androidx.collection.h zzf;
    final androidx.collection.h zzg;

    public zzdmc() {
        this.zzf = new androidx.collection.h();
        this.zzg = new androidx.collection.h();
    }

    public final zzdmc zza(zzbit r1) {
        this.zzb = r1;
        return this;
    }

    public final zzdmc zzb(zzbiw r1) {
        this.zza = r1;
        return this;
    }

    public final zzdmc zzc(String r2, zzbjc r3, @Nullable zzbiz r4) {
        this.zzf.put(r2, r3);
        if (r4 == null) goto L5;
        this.zzg.put(r2, r4);
    L5:
        return this;
    }

    public final zzdmc zzd(zzboi r1) {
        this.zze = r1;
        return this;
    }

    public final zzdmc zze(zzbjg r1) {
        this.zzd = r1;
        return this;
    }

    public final zzdmc zzf(zzbjj r1) {
        this.zzc = r1;
        return this;
    }

    public final zzdme zzg() {
        return new zzdme(this, null);
    }
}
