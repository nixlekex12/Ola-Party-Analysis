package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdad extends zzdez {
    private boolean zzb;

    public zzdad(Set r1) {
        super(r1);
    }

    public final synchronized void zza() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb == true) goto L8;
        zzq(new zzdac());     // Catch: Throwable -> L10
        this.zzb = true;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
    }
}
