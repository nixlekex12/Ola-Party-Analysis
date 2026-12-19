package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzhdo {
    private static final zzhdo zza = null;
    private final zzhea zzb;
    private final ConcurrentMap zzc;

    static {
        zza = new zzhdo();
    }

    private zzhdo() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzhcw();
    }

    public static zzhdo zza() {
        return zza;
    }

    public final zzhdz zzb(Class r3) {
        zzhcb.zzc(r3, "messageType");
        zzhdz r1 = (zzhdz) this.zzc.get(r3);
        if (r1 != null) goto L8;
        r1 = this.zzb.zza(r3);
        zzhcb.zzc(r3, "messageType");
        zzhdz r4 = (zzhdz) this.zzc.putIfAbsent(r3, r1);
        if (r4 == null) goto L8;
        return r4;
    L8:
        return r1;
    }
}
