package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdbf extends zzdez implements zzbkf {
    private final Bundle zzb;

    zzdbf(Set r1) {
        super(r1);
        this.zzb = new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbkf
    public final synchronized void zza(String r1, Bundle r2) {
        monitor-enter(this);
        this.zzb.putAll(r2);     // Catch: Throwable -> L6
        zzq(new zzdbe());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized Bundle zzb() {
        monitor-enter(this);
        Bundle r0 = new Bundle(this.zzb);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
