package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcvf {
    private final zzfhf zza;
    private final zzfgt zzb;
    private final String zzc;

    public zzcvf(zzfhf r1, zzfgt r2, @Nullable String r3) {
        this.zza = r1;
        this.zzb = r2;
        if (r3 != null) goto L5;
        r3 = "com.google.ads.mediation.admob.AdMobAdapter";
    L5:
        this.zzc = r3;
    }

    public final zzfgt zza() {
        return this.zzb;
    }

    public final zzfgw zzb() {
        return this.zza.zzb.zzb;
    }

    public final zzfhf zzc() {
        return this.zza;
    }

    public final String zzd() {
        return this.zzc;
    }
}
