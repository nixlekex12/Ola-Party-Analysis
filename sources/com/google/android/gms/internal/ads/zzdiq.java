package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdiq implements zzhkp {
    private final zzdik zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzdiq(zzdik r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        final Context r0 = (Context) this.zzb.zzb();
        final VersionInfoParcel r1 = ((zzcjv) this.zzc).zza();
        final zzfgt r2 = ((zzcvg) this.zzd).zza();
        final zzfho r3 = ((zzczc) this.zze).zza();
        return new zzdha(new zzdii(r0, r1, r2, r3), zzcci.zzf);
    }
}
