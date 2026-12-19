package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzepg implements com.google.android.gms.ads.internal.client.zza, zzdhi {
    private com.google.android.gms.ads.internal.client.zzbe zza;

    public zzepg() {
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final synchronized void onAdClicked() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.client.zzbe r0 = this.zza;     // Catch: Throwable -> L14
        if (r0 != null) goto L18;
        monitor-exit(this);
        return;
    L18:
        r0.zzb();     // Catch: RemoteException -> L8 Throwable -> L14
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Remote Exception at onAdClicked.", e);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public final synchronized void zza(com.google.android.gms.ads.internal.client.zzbe r1) {
        monitor-enter(this);
        this.zza = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final synchronized void zzdG() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.client.zzbe r0 = this.zza;     // Catch: Throwable -> L14
        if (r0 != null) goto L18;
        monitor-exit(this);
        return;
    L18:
        r0.zzb();     // Catch: RemoteException -> L8 Throwable -> L14
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Remote Exception at onPhysicalClick.", e);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final synchronized void zzdf() {
        monitor-enter(this);
        monitor-exit(this);
    }
}
