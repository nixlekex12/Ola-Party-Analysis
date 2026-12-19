package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class zzedr implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;

    public zzedr(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        Context r2 = ((zzcjj) this.zza).zza();
        zzgge r3 = zzcci.zza;
        zzhkx.zzb(r3);
        return new zzedq(r2, r3, new zzbyd(), ((zzcjs) this.zzd).zza(), ((zzeej) this.zze).zza(), (ArrayDeque) this.zzf.zzb(), new zzeef(), (zzfmq) this.zzh.zzb());
    }
}
