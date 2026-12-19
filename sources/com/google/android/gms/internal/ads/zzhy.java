package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhy {
    private final Map zza;

    @Nullable
    private Map zzb;

    public zzhy() {
        this.zza = new HashMap();
    }

    public final synchronized Map zza() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb != null) goto L6;
        this.zzb = Collections.unmodifiableMap(new HashMap(this.zza));     // Catch: Throwable -> L9
    L6:
        Map r0 = this.zzb;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }
}
