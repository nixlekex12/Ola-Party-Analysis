package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdhk extends zzdez {
    public zzdhk(Set r1) {
        super(r1);
    }

    public final synchronized void zza() {
        monitor-enter(this);
        zzq(new zzdhj());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
