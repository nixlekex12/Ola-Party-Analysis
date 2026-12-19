package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcww {
    private final Object zza;
    private final ConcurrentHashMap zzb;
    private final ConcurrentHashMap zzc;
    private final ConcurrentHashMap zzd;

    @VisibleForTesting
    public zzcww() {
        this.zza = new Object();
        this.zzb = new ConcurrentHashMap();
        this.zzc = new ConcurrentHashMap();
        this.zzd = new ConcurrentHashMap();
    }

    public final int zza(String r2) {
        Integer r3 = (Integer) this.zzb.get(r2);
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.intValue();
    }

    public final long zzb(String r3) {
        Long r4 = (Long) this.zzd.get(r3);
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.longValue();
    }

    public final void zzc(String r4) {
        Object r0 = this.zza;
        monitor-enter(r0);
        Integer r1 = (Integer) this.zzb.get(r4);     // Catch: Throwable -> L11
        if (r1 != null) goto L7;
        int r2 = 1;     // Catch: Throwable -> L11
    L8:
        this.zzb.put(r4, r2);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        r2 = Integer.valueOf(r1.intValue() + 1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public final void zzd(String r3, String r4, long r5) {
        Long r0 = (Long) this.zzc.get(r4);
        if (r0 != null) goto L5;
        return;
    L5:
        this.zzc.remove(r4);
        this.zzd.put(r3, Long.valueOf(r5 - r0.longValue()));
    }

    public final void zze(String r1, long r2) {
        Long r3 = Long.valueOf(r2);
        this.zzc.put(r1, r3);
    }
}
