package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzbkn implements zzblp {
    public final /* synthetic */ zzdhi zza;
    public final /* synthetic */ zzcqd zzb;

    public /* synthetic */ zzbkn(zzdhi r1, zzcqd r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r4, Map r5) {
        zzchd r6 = (zzchd) r4;
        zzblo.zzc(r5, this.zza);
        final String r7 = (String) r5.get("u");
        if (r7 != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("URL missing from click GMSG.");
        return;
    L6:
        final zzcqd r0 = this.zzb;
        zzgfk r1 = zzgfk.zzu(zzblo.zza(r6, r7));
        zzgfa r2 = new zzbkp(r0, r7);
        zzgge r8 = zzcci.zza;
        zzgft.zzr(zzgft.zzn(r1, r2, r8), new zzbld(r6), r8);
    }
}
