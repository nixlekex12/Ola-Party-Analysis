package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazt {
    private final Map zza;

    public zzazt() {
        this.zza = new HashMap();
    }

    public final AtomicReference zza(String r3) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zza.containsKey(r3) == true) goto L6;
        AtomicReference r0 = new AtomicReference();     // Catch: Throwable -> L9
        this.zza.put(r3, r0);     // Catch: Throwable -> L9
    L6:
        monitor-exit(this);     // Catch: Throwable -> L9
        return (AtomicReference) this.zza.get(r3);
    }
}
