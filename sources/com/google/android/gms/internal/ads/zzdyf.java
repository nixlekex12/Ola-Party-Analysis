package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdyf implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzdyf(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r2 = ((zzcjj) this.zza).zza();
        WeakReference r3 = ((zzcjk) this.zzb).zza();
        zzdyl r4 = (zzdyl) this.zzc.zzb();
        zzdyy r5 = new zzdyy();
        zzgge r6 = zzcci.zza;
        zzhkx.zzb(r6);
        return new zzdyx(r2, r3, r4, r5, r6);
    }
}
