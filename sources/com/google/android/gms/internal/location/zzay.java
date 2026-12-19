package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: classes3.dex */
final class zzay extends com.google.android.gms.location.zzbh {
    private final ListenerHolder zza;

    zzay(ListenerHolder r1) {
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

    @Override // com.google.android.gms.location.zzbi
    public final void zzd(LocationAvailability r3) {
        this.zza.notifyListener(new zzax(this, r3));
    }

    @Override // com.google.android.gms.location.zzbi
    public final void zze(LocationResult r3) {
        this.zza.notifyListener(new zzaw(this, r3));
    }
}
