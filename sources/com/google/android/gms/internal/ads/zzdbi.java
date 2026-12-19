package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdbi extends zzdez {
    public zzdbi(Set r1) {
        super(r1);
    }

    public final synchronized void zza() {
        monitor-enter(this);
        zzq(new zzdbh());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
