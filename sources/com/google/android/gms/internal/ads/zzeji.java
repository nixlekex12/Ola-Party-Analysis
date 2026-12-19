package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeji extends zzbyr implements zzdav {
    private zzbys zza;
    private zzdau zzb;
    private zzdht zzc;

    public zzeji() {
    }

    @Override // com.google.android.gms.internal.ads.zzdav
    public final synchronized void zza(zzdau r1) {
        monitor-enter(this);
        this.zzb = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzc(zzbys r1) {
        monitor-enter(this);
        this.zza = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(zzdht r1) {
        monitor-enter(this);
        this.zzc = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zze(IObjectWrapper r1) throws RemoteException {
        monitor-enter(this);
        zzbys r2 = this.zza;     // Catch: Throwable -> L10
        if (r2 == null) goto L8;
        ((zzemn) r2).zzb.onAdClicked();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzf(IObjectWrapper r2) throws RemoteException {
        monitor-enter(this);
        zzbys r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzf(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzg(IObjectWrapper r1, int r2) throws RemoteException {
        monitor-enter(this);
        zzdau r3 = this.zzb;     // Catch: Throwable -> L10
        if (r3 == null) goto L8;
        r3.zza(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzh(IObjectWrapper r1) throws RemoteException {
        monitor-enter(this);
        zzbys r2 = this.zza;     // Catch: Throwable -> L10
        if (r2 == null) goto L8;
        ((zzemn) r2).zzc.zzb();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzi(IObjectWrapper r1) throws RemoteException {
        monitor-enter(this);
        zzdau r2 = this.zzb;     // Catch: Throwable -> L10
        if (r2 == null) goto L8;
        r2.zzd();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzj(IObjectWrapper r1) throws RemoteException {
        monitor-enter(this);
        zzbys r2 = this.zza;     // Catch: Throwable -> L10
        if (r2 == null) goto L8;
        ((zzemn) r2).zza.zzdr();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzk(IObjectWrapper r1, int r2) throws RemoteException {
        monitor-enter(this);
        zzdht r3 = this.zzc;     // Catch: Throwable -> L10
        if (r3 == null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Fail to initialize adapter ".concat(String.valueOf(((zzemm) r3).zzc.zza)));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzl(IObjectWrapper r6) throws RemoteException {
        monitor-enter(this);
        zzdht r7 = this.zzc;     // Catch: Throwable -> L10
        if (r7 == null) goto L8;
        Executor r0 = zzemo.zzc(((zzemm) r7).zzd);     // Catch: Throwable -> L10
        final zzeho r2 = ((zzemm) r7).zzc;     // Catch: Throwable -> L10
        final zzfgt r3 = ((zzemm) r7).zzb;     // Catch: Throwable -> L10
        final zzfhf r4 = ((zzemm) r7).zza;     // Catch: Throwable -> L10
        final zzemm r8 = (zzemm) r7;     // Catch: Throwable -> L10
        r0.execute(new zzeml(r8, r4, r3, r2));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzm(IObjectWrapper r1, zzbyt r2) throws RemoteException {
        monitor-enter(this);
        zzbys r3 = this.zza;     // Catch: Throwable -> L10
        if (r3 == null) goto L8;
        ((zzemn) r3).zzd.zza(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzn(IObjectWrapper r1) throws RemoteException {
        monitor-enter(this);
        zzbys r2 = this.zza;     // Catch: Throwable -> L10
        if (r2 == null) goto L8;
        ((zzemn) r2).zzc.zze();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final synchronized void zzo(IObjectWrapper r1) throws RemoteException {
        monitor-enter(this);
        zzbys r2 = this.zza;     // Catch: Throwable -> L10
        if (r2 == null) goto L8;
        ((zzemn) r2).zzd.zzc();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
