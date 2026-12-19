package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzefh implements zzflu {
    private final zzeev zza;
    private final zzeez zzb;

    zzefh(zzeev r1, zzeez r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzd(zzfln r5, String r6) {
        zzbeg r7 = zzbep.zzgs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == true) goto L5;
        return;
    L5:
        if (zzfln.zzd == r5) goto L7;
        return;
    L7:
        if (this.zza.zzc() == 0) goto L12;
        this.zza.zzf(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zza.zzc());
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdC(zzfln r1, String r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdD(zzfln r3, String r4, Throwable r5) {
        zzbeg r6 = zzbep.zzgs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == true) goto L5;
        return;
    L5:
        if (zzfln.zzd == r3) goto L7;
        return;
    L7:
        if (this.zza.zzc() == 0) goto L12;
        this.zza.zzf(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zza.zzc());
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdE(zzfln r3, String r4) {
        zzbeg r5 = zzbep.zzgs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == true) goto L6;
        return;
    L6:
        if (zzfln.zzd != r3) goto L10;
        this.zza.zzg(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime());
        return;
    L10:
        if (zzfln.zzA != r3) goto L12;
    L15:
        this.zza.zzh(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime());
        final zzeez r6 = this.zzb;
        final long r0 = this.zza.zzd();
        zzfkw r7 = new zzeey(r6, r0);
        r6.zza.zza(r7);
        return;
    L12:
        if (zzfln.zzc == r3) goto L15;
    }
}
