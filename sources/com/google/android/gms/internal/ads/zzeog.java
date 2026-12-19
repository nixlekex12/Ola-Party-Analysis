package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeog extends com.google.android.gms.ads.internal.client.zzbm {
    private final zzepn zza;

    public zzeog(Context r3, zzcjd r4, zzfhm r5, zzdme r6, com.google.android.gms.ads.internal.client.zzbh r7) {
        zzepp r0 = new zzepp(r6, r4.zzj());
        r0.zze(r7);
        this.zza = new zzepn(new zzepz(r4, r3, r0, r5), r5.zzL());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final synchronized String zze() {
        monitor-enter(this);
        String r0 = this.zza.zza();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final synchronized String zzf() {
        monitor-enter(this);
        String r0 = this.zza.zzb();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final void zzg(com.google.android.gms.ads.internal.client.zzl r3) throws RemoteException {
        this.zza.zzd(r3, 1);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final synchronized void zzh(com.google.android.gms.ads.internal.client.zzl r2, int r3) throws RemoteException {
        monitor-enter(this);
        this.zza.zzd(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbn
    public final synchronized boolean zzi() throws RemoteException {
        monitor-enter(this);
        boolean r0 = this.zza.zze();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
