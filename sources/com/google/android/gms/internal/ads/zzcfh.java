package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcfh extends com.google.android.gms.ads.internal.util.zzb {
    final zzcee zza;
    final zzcfp zzb;
    private final String zzc;
    private final String[] zzd;

    zzcfh(zzcee r1, zzcfp r2, String r3, String[] r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        com.google.android.gms.ads.internal.zzu.zzy().zzb(this);
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        this.zzb.zzu(this.zzc, this.zzd);     // Catch: Throwable -> L5
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcfg(this));
        return;
    L5:
        th = move-exception;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcfg(this));
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzbX;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        if ((this.zzb instanceof zzcfy) == false) goto L9;
        return zzcci.zze.zzb(new zzcff(this));
    L9:
        return super.zzb();
    }

    final /* synthetic */ Boolean zzd() throws Exception {
        return Boolean.valueOf(this.zzb.zzw(this.zzc, this.zzd, this));
    }

    public final String zze() {
        return this.zzc;
    }
}
