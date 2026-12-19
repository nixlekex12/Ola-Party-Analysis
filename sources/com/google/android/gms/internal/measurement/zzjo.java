package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjo {
    static final zzjo zza = null;
    private static volatile boolean zzb;
    private static volatile zzjo zzc;
    private static volatile zzjo zzd;
    private final Map zze;

    static {
        zza = new zzjo(true);
    }

    zzjo() {
        this.zze = new HashMap();
    }

    zzjo(boolean r1) {
        this.zze = Collections.emptyMap();
    }

    public static zzjo zza() {
        zzjo r0 = zzc;
        if (r0 == null) goto L5;
    L14:
        return r0;
    L5:
        monitor-enter(zzjo.class);
        r0 = zzc;     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = zza;     // Catch: Throwable -> L11
        zzc = r0;     // Catch: Throwable -> L11
    L9:
        monitor-exit(zzjo.class);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public static zzjo zzb() {
        zzjo r1 = zzd;
        if (r1 == null) goto L5;
        return r1;
    L5:
        monitor-enter(zzjo.class);
        zzjo r2 = zzd;     // Catch: Throwable -> L13
        if (r2 == null) goto L10;
        monitor-exit(zzjo.class);     // Catch: Throwable -> L13
        return r2;
    L10:
        zzjo r3 = zzjw.zzb(zzjo.class);     // Catch: Throwable -> L13
        zzd = r3;     // Catch: Throwable -> L13
        monitor-exit(zzjo.class);     // Catch: Throwable -> L13
        return r3;
    L13:
        th = move-exception;
        throw th;
    }

    public final zzka zzc(zzlj r3, int r4) {
        return (zzka) this.zze.get(new zzjn(r3, r4));
    }
}
