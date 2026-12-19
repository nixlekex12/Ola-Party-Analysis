package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nonagon.util.logging.csi.CsiParamDefaults_Factory;
import com.google.android.gms.ads.nonagon.util.logging.csi.CsiUrlBuilder_Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdvl implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzdvl(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzdvh(r1, (com.google.android.gms.ads.internal.util.client.zzr) this.zzb.zzb(), ((CsiParamDefaults_Factory) this.zzc).get(), ((CsiUrlBuilder_Factory) this.zzd).get(), ((zzcjj) this.zze).zza());
    }
}
