package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdls extends com.google.android.gms.ads.internal.client.zzdp {
    private final Object zza;

    @Nullable
    private final com.google.android.gms.ads.internal.client.zzdq zzb;

    @Nullable
    private final zzbru zzc;

    public zzdls(@Nullable com.google.android.gms.ads.internal.client.zzdq r2, @Nullable zzbru r3) {
        this.zza = new Object();
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final float zze() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final float zzf() throws RemoteException {
        zzbru r0 = this.zzc;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        return r0.zzg();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final float zzg() throws RemoteException {
        zzbru r0 = this.zzc;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        return r0.zzh();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final int zzh() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdt zzi() throws RemoteException {
        Object r0 = this.zza;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.client.zzdq r1 = this.zzb;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        com.google.android.gms.ads.internal.client.zzdt r2 = r1.zzi();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzj(boolean r1) throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzk() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzl() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzm(@Nullable com.google.android.gms.ads.internal.client.zzdt r3) throws RemoteException {
        Object r0 = this.zza;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.client.zzdq r1 = this.zzb;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.zzm(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzn() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final boolean zzo() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final boolean zzp() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final boolean zzq() throws RemoteException {
        throw new RemoteException();
    }
}
