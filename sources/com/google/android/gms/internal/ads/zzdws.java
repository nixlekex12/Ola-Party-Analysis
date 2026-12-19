package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdws implements zzdwc {
    private final long zza;
    private final zzdwh zzb;
    private final zzfgk zzc;

    zzdws(long r1, Context r3, zzdwh r4, zzcjd r5, String r6) {
        this.zza = r1;
        this.zzb = r4;
        zzfgm r2 = r5.zzw();
        r2.zzb(r3);
        r2.zza(r6);
        this.zzc = r2.zzc().zza();
    }

    static /* bridge */ /* synthetic */ long zzd(zzdws r2) {
        return r2.zza;
    }

    static /* bridge */ /* synthetic */ zzdwh zze(zzdws r0) {
        return r0.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzdwc
    public final void zza() {
    }

    @Override // com.google.android.gms.internal.ads.zzdwc
    public final void zzb(com.google.android.gms.ads.internal.client.zzl r3) {
        this.zzc.zzf(r3, new zzdwq(this));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.internal.ads.zzdwc
    public final void zzc() {
        this.zzc.zzk(new zzdwr(this));     // Catch: RemoteException -> L4
        this.zzc.zzm(ObjectWrapper.wrap(null));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }
}
