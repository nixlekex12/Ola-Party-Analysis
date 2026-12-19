package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeeb implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;

    public zzeeb(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.android.gms.internal.ads.zzezl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.gms.internal.ads.zzezj, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        Context r2 = ((zzcjj) this.zza).zza();
        zzhlg r0 = this.zzc;
        ?? r3 = this.zzb.zzb();
        ?? r4 = r0.zzb();
        zzeef r5 = new zzeef();
        zzeei r6 = ((zzeej) this.zze).zza();
        zzgge r7 = zzcci.zza;
        zzhkx.zzb(r7);
        return new zzeea(r2, r3, r4, r5, r6, r7, new zzbyd());
    }
}
