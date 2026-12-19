package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfhy implements zzgfp {
    final /* synthetic */ zzchd zza;
    final /* synthetic */ zzcqd zzb;
    final /* synthetic */ zzfoe zzc;
    final /* synthetic */ zzefz zzd;

    zzfhy(zzchd r1, zzcqd r2, zzfoe r3, zzefz r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r9) {
        String r4 = (String) r9;
        if (this.zza.zzD().zzaj == true) goto L14;
        zzbeg r10 = zzbep.zzka;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue() == true) goto L7;
    L12:
        this.zzc.zzc(r4, null);
        return;
    L7:
        if (this.zzb == null) goto L12;
        if (zzcqd.zzj(r4) == false) goto L12;
        this.zzb.zzi(r4, this.zzc, com.google.android.gms.ads.internal.client.zzay.zze());
        return;
    L14:
        long r1 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        String r3 = this.zza.zzR().zzb;
        zzchd r0 = this.zza;
        int r5 = 1;
        if (com.google.android.gms.ads.internal.zzu.zzo().zzA(r0.getContext()) == true) goto L20;
        zzbeg r2 = zzbep.zzgx;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == true) goto L19;
    L21:
        zzegb r11 = new zzegb(r1, r3, r4, r5);
        this.zzd.zzd(r11);
        return;
    L19:
        if (this.zza.zzD().zzT == false) goto L21;
    L20:
        r5 = 2;
        goto L21
    }
}
