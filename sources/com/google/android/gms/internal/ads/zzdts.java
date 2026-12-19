package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdts implements zzdcg, zzdaz, zzczo, zzdaf, com.google.android.gms.ads.internal.client.zza, zzdes {
    private final zzbdm zza;
    private boolean zzb;

    public zzdts(zzbdm r2, @Nullable zzfeo r3) {
        this.zza = r2;
        r2.zzb(zzbdo.zzb);
        if (r3 == null) goto L6;
        r2.zzb(zzbdo.zzI);
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final synchronized void onAdClicked() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb == true) goto L8;
        this.zza.zzb(zzbdo.zze);     // Catch: Throwable -> L11
        this.zzb = true;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        this.zza.zzb(zzbdo.zzf);     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final void zzdB(com.google.android.gms.ads.internal.client.zze r2) {
        switch(r2.zza) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            default: goto L4;
        };
    L4:
        zzbdm r3 = this.zza;
        zzbdo r0 = zzbdo.zzs;
    L5:
        r3.zzb(r0);
        return;
    L7:
        r3 = this.zza;
        r0 = zzbdo.zzz;
        goto L5
    L8:
        r3 = this.zza;
        r0 = zzbdo.zzy;
        goto L5
    L9:
        r3 = this.zza;
        r0 = zzbdo.zzx;
        goto L5
    L10:
        r3 = this.zza;
        r0 = zzbdo.zzw;
        goto L5
    L11:
        r3 = this.zza;
        r0 = zzbdo.zzt;
        goto L5
    L12:
        r3 = this.zza;
        r0 = zzbdo.zzv;
        goto L5
    L13:
        r3 = this.zza;
        r0 = zzbdo.zzu;
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdo(final zzfhf r2) {
        zzbdl r0 = new zzdto(r2);
        this.zza.zzc(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzh() {
        this.zza.zzb(zzbdo.zzQ);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzi(final zzbdv.zzb r2) {
        zzbdl r0 = new zzdtr(r2);
        this.zza.zzc(r0);
        this.zza.zzb(zzbdo.zzK);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzj(final zzbdv.zzb r2) {
        zzbdl r0 = new zzdtp(r2);
        this.zza.zzc(r0);
        this.zza.zzb(zzbdo.zzJ);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzl(boolean r2) {
        if (r2 == false) goto L4;
        zzbdo r3 = zzbdo.zzO;
    L5:
        this.zza.zzb(r3);
        return;
    L4:
        r3 = zzbdo.zzP;
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzm(final zzbdv.zzb r2) {
        zzbdl r0 = new zzdtq(r2);
        this.zza.zzc(r0);
        this.zza.zzb(zzbdo.zzL);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzn(boolean r2) {
        if (r2 == false) goto L4;
        zzbdo r3 = zzbdo.zzM;
    L5:
        this.zza.zzb(r3);
        return;
    L4:
        r3 = zzbdo.zzN;
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final synchronized void zzr() {
        monitor-enter(this);
        this.zza.zzb(zzbdo.zzd);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final void zzs() {
        this.zza.zzb(zzbdo.zzc);
    }
}
