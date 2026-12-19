package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdlb implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzdlb(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbaj r0 = (zzbaj) this.zza.zzb();
        Executor r1 = (Executor) this.zzb.zzb();
        Context r2 = (Context) this.zzc.zzb();
        Clock r3 = (Clock) this.zzd.zzb();
        return new zzcrk(r1, new zzcqw(r2, r0), r3);
    }
}
