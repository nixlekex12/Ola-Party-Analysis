package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzdlm implements zzgfp {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdlo zzb;

    zzdlm(zzdlo r1, String r2, boolean r3) {
        this.zza = "Google";
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        zzbeg r0 = zzbep.zzfj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(r3, "omid native display exp");
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzdlt r0 = zzdlo.zzd(this.zzb);
        r0.zzT((zzchd) r4);
        zzdlo r5 = this.zzb;
        zzccn r1 = zzdlo.zzd(r5).zzp();
        zzehg r6 = r5.zzf(this.zza, true);
        if (r6 == null) goto L8;
        if (r1 == null) goto L8;
        r1.zzc(r6);
        return;
    L8:
        if (r1 == null) goto L11;
        r1.cancel(false);
        return;
    }
}
