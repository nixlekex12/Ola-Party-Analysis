package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbn {
    static final zzbn zza = null;
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc;
    private static volatile zzbn zzd;
    private final Map zze;

    static {
        zza = new zzbn(true);
    }

    zzbn() {
        this.zze = new HashMap();
    }

    zzbn(boolean r1) {
        this.zze = Collections.emptyMap();
    }

    public static zzbn zza() {
        zzbn r1 = zzd;
        if (r1 == null) goto L5;
        return r1;
    L5:
        monitor-enter(zzbn.class);
        zzbn r2 = zzd;     // Catch: Throwable -> L13
        if (r2 == null) goto L10;
        monitor-exit(zzbn.class);     // Catch: Throwable -> L13
        return r2;
    L10:
        zzbn r3 = zzbv.zzb(zzbn.class);     // Catch: Throwable -> L13
        zzd = r3;     // Catch: Throwable -> L13
        monitor-exit(zzbn.class);     // Catch: Throwable -> L13
        return r3;
    L13:
        th = move-exception;
        throw th;
    }

    public final zzbz zzb(zzdf r3, int r4) {
        return (zzbz) this.zze.get(new zzbm(r3, r4));
    }
}
