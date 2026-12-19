package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhay {
    static final zzhay zza = null;
    private static volatile boolean zzb;
    private static volatile zzhay zzc;
    private final Map zzd;

    static {
        zza = new zzhay(true);
    }

    zzhay() {
        this.zzd = new HashMap();
    }

    zzhay(boolean r1) {
        this.zzd = Collections.emptyMap();
    }

    public static zzhay zza() {
        return zza;
    }

    public static zzhay zzb() {
        zzhay r1 = zzc;
        if (r1 == null) goto L5;
        return r1;
    L5:
        monitor-enter(zzhay.class);
        zzhay r2 = zzc;     // Catch: Throwable -> L13
        if (r2 == null) goto L10;
        monitor-exit(zzhay.class);     // Catch: Throwable -> L13
        return r2;
    L10:
        zzhay r3 = zzhbg.zzb(zzhay.class);     // Catch: Throwable -> L13
        zzc = r3;     // Catch: Throwable -> L13
        monitor-exit(zzhay.class);     // Catch: Throwable -> L13
        return r3;
    L13:
        th = move-exception;
        throw th;
    }

    public final zzhbm zzc(zzhde r2, int r3) {
        zzhax r0 = new zzhax(r2, r3);
        return (zzhbm) this.zzd.get(r0);
    }
}
