package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzejh extends zzbrk implements zzdav {
    private zzbrl zza;
    private zzdau zzb;

    public zzejh() {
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

    public final synchronized void zzc(zzbrl r1) {
        monitor-enter(this);
        this.zza = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zze() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zze();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzf() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzf();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzg(int r2) throws RemoteException {
        monitor-enter(this);
        zzdau r0 = this.zzb;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zza(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzh(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        monitor-enter(this);
        zzdau r0 = this.zzb;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzb(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzi(int r2, String r3) throws RemoteException {
        monitor-enter(this);
        zzdau r0 = this.zzb;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzc(r2, r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzj(int r2) throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzj(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzk(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzk(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzl(String r2) throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzl(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzm() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzm();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzn() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzn();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzo() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L13
        if (r0 == null) goto L6;
        r0.zzo();     // Catch: Throwable -> L13
    L6:
        zzdau r1 = this.zzb;     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        r1.zzd();     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzp() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzp();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzq(String r2, String r3) throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzq(r2, r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzr(zzbip r1, String r2) throws RemoteException {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzs(zzbyt r2) throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzs(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzt(zzbyx r2) throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzt(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzu() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzu();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzv() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzv();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzw() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzw();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzx() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzx();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final synchronized void zzy() throws RemoteException {
        monitor-enter(this);
        zzbrl r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzy();     // Catch: Throwable -> L10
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
