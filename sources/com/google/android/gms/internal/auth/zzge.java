package com.google.android.gms.internal.auth;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzge {
    private static final zzge zza = null;
    private final zzgi zzb;
    private final ConcurrentMap zzc;

    static {
        zza = new zzge();
    }

    private zzge() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzfo();
    }

    public static zzge zza() {
        return zza;
    }

    public final zzgh zzb(Class r3) {
        zzez.zzf(r3, "messageType");
        zzgh r1 = (zzgh) this.zzc.get(r3);
        if (r1 != null) goto L8;
        r1 = this.zzb.zza(r3);
        zzez.zzf(r3, "messageType");
        zzez.zzf(r1, "schema");
        zzgh r4 = (zzgh) this.zzc.putIfAbsent(r3, r1);
        if (r4 == null) goto L8;
        return r4;
    L8:
        return r1;
    }
}
