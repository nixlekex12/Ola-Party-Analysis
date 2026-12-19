package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
final class zzadm {
    private final zzadl zza;
    private final AtomicBoolean zzb;

    public zzadm(zzadl r2) {
        this.zza = r2;
        this.zzb = new AtomicBoolean(false);
    }

    @Nullable
    public final zzadu zza(Object... r5) {
        AtomicBoolean r0 = this.zzb;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb.get() == false) goto L29;
    L6:
        monitor-exit(r0);     // Catch: Throwable -> L23
        Constructor r1 = null;
    L16:
        if (r1 != null) goto L27;
        return null;
    L27:
        return (zzadu) r1.newInstance(r5);
    L20:
        e = move-exception;
        throw new IllegalStateException("Unexpected error creating extractor", e);
    L29:
        r1 = this.zza.zza();     // Catch: Exception -> L11 ClassNotFoundException -> L14 Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        goto L16
    L14:
        this.zzb.set(true);     // Catch: Throwable -> L23
    L11:
        e = move-exception;
        throw new RuntimeException("Error instantiating extension", e);     // Catch: Throwable -> L23
    }
}
