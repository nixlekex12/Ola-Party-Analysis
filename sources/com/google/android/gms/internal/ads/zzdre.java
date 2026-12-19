package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdre implements zzbmg {
    private final zzdas zza;

    @Nullable
    private final zzbyt zzb;
    private final String zzc;
    private final String zzd;

    public zzdre(zzdas r1, zzfgt r2) {
        this.zza = r1;
        this.zzb = r2.zzm;
        this.zzc = r2.zzk;
        this.zzd = r2.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbmg
    @ParametersAreNonnullByDefault
    public final void zza(zzbyt r4) {
        zzbyt r0 = this.zzb;
        if (r0 == null) goto L5;
        r4 = r0;
    L5:
        if (r4 == null) goto L7;
        String r1 = r4.zza;
        int r5 = r4.zzb;
    L8:
        zzbye r2 = new zzbye(r1, r5);
        this.zza.zzd(r2, this.zzc, this.zzd);
        return;
    L7:
        r5 = 1;
        r1 = "";
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzbmg
    public final void zzb() {
        this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzbmg
    public final void zzc() {
        this.zza.zzf();
    }
}
