package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzfhw implements zzblp {
    public final /* synthetic */ zzdhi zza;
    public final /* synthetic */ zzcqd zzb;
    public final /* synthetic */ zzfoe zzc;
    public final /* synthetic */ zzefz zzd;

    public /* synthetic */ zzfhw(zzdhi r1, zzcqd r2, zzfoe r3, zzefz r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r5, Map r6) {
        zzchd r7 = (zzchd) r5;
        zzblo.zzc(r6, this.zza);
        String r8 = (String) r6.get("u");
        if (r8 != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("URL missing from click GMSG.");
        return;
    L6:
        zzefz r0 = this.zzd;
        zzfoe r1 = this.zzc;
        zzcqd r2 = this.zzb;
        zzgft.zzr(zzblo.zza(r7, r8), new zzfhy(r7, r2, r1, r0), zzcci.zza);
    }
}
