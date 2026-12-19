package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzelp implements zzhkp {
    private final zzelo zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzelp(zzelo r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        Clock r0 = (Clock) this.zzb.zzb();
        zzelh r1 = ((zzeli) this.zzc).zza();
        zzehq r2 = (zzehq) this.zzd.zzb();
        zzfoe r3 = (zzfoe) this.zze.zzb();
        return this.zza.zza(r0, r1, r2, r3);
    }
}
