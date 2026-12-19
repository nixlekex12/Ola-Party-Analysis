package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;

/* JADX INFO: loaded from: classes3.dex */
final class zzbc extends com.google.android.gms.location.zzbk {
    private final ListenerHolder zza;

    zzbc(ListenerHolder r1) {
        this.zza = r1;
    }

    public final synchronized void zzc() {
        monitor-enter(this);
        this.zza.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.location.zzbl
    public final synchronized void zzd(Location r3) {
        monitor-enter(this);
        this.zza.notifyListener(new zzbb(this, r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
