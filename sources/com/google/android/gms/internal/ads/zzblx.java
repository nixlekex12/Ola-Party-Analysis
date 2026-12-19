package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzblx implements zzgfp {
    final /* synthetic */ Map zza;
    final /* synthetic */ com.google.android.gms.ads.internal.client.zza zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbmb zzd;

    zzblx(zzbmb r1, Map r2, com.google.android.gms.ads.internal.client.zza r3, String r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        com.google.android.gms.ads.internal.zzu.zzo().zzw(r3, "OpenGmsgHandler.attributionReportingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r5) {
        String r6 = (String) r5;
        zzbeg r0 = zzbep.zzkb;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        this.zza.put("u", r6);
    L5:
        zzbmb.zze(this.zzd, r6, this.zzb, this.zza, this.zzc);
    }
}
