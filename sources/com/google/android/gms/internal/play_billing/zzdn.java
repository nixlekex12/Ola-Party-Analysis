package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzdn {
    private static final zzdn zza = null;
    private final zzdq zzb;
    private final ConcurrentMap zzc;

    static {
        zza = new zzdn();
    }

    private zzdn() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzcx();
    }

    public static zzdn zza() {
        return zza;
    }

    public final zzdp zzb(Class r3) {
        zzcg.zzc(r3, "messageType");
        zzdp r1 = (zzdp) this.zzc.get(r3);
        if (r1 != null) goto L8;
        r1 = this.zzb.zza(r3);
        zzcg.zzc(r3, "messageType");
        zzdp r4 = (zzdp) this.zzc.putIfAbsent(r3, r1);
        if (r4 == null) goto L8;
        return r4;
    L8:
        return r1;
    }
}
