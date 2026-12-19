package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzlr {
    private static final zzlr zza = null;
    private final zzlv zzb;
    private final ConcurrentMap zzc;

    static {
        zza = new zzlr();
    }

    private zzlr() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzlb();
    }

    public static zzlr zza() {
        return zza;
    }

    public final zzlu zzb(Class r3) {
        zzkk.zzf(r3, "messageType");
        zzlu r1 = (zzlu) this.zzc.get(r3);
        if (r1 != null) goto L8;
        r1 = this.zzb.zza(r3);
        zzkk.zzf(r3, "messageType");
        zzkk.zzf(r1, "schema");
        zzlu r4 = (zzlu) this.zzc.putIfAbsent(r3, r1);
        if (r4 == null) goto L8;
        return r4;
    L8:
        return r1;
    }
}
