package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzepn {
    private final zzeps zza;
    private final String zzb;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzdn zzc;

    public zzepn(zzeps r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ void zzc(zzepn r0, com.google.android.gms.ads.internal.client.zzdn r1) {
        r0.zzc = r1;
    }

    @Nullable
    public final synchronized String zza() {
        monitor-enter(this);
        String r0 = null;
        com.google.android.gms.ads.internal.client.zzdn r1 = this.zzc;     // Catch: Throwable -> L9 RemoteException -> L11
        if (r1 == null) goto L7;
        r0 = r1.zzg();     // Catch: Throwable -> L9 RemoteException -> L11
    L7:
        monitor-exit(this);
        return r0;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);     // Catch: Throwable -> L9
        return null;
    L9:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized String zzb() {
        monitor-enter(this);
        String r0 = null;
        com.google.android.gms.ads.internal.client.zzdn r1 = this.zzc;     // Catch: Throwable -> L9 RemoteException -> L11
        if (r1 == null) goto L7;
        r0 = r1.zzg();     // Catch: Throwable -> L9 RemoteException -> L11
    L7:
        monitor-exit(this);
        return r0;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);     // Catch: Throwable -> L9
        return null;
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(com.google.android.gms.ads.internal.client.zzl r4, int r5) throws RemoteException {
        monitor-enter(this);
        this.zzc = null;     // Catch: Throwable -> L7
        zzept r0 = new zzept(r5);     // Catch: Throwable -> L7
        zzepm r6 = new zzepm(this);     // Catch: Throwable -> L7
        String r1 = this.zzb;     // Catch: Throwable -> L7
        this.zza.zzb(r4, r1, r0, r6);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zze() throws RemoteException {
        monitor-enter(this);
        boolean r0 = this.zza.zza();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
