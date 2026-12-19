package com.google.android.libraries.places.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzahp {
    private static final zzahp zza = null;
    private final zzaht zzb;
    private final ConcurrentMap zzc;

    static {
        zza = new zzahp();
    }

    private zzahp() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzagz();
    }

    public static zzahp zza() {
        return zza;
    }

    public final zzahs zzb(Class r3) {
        zzagi.zzc(r3, "messageType");
        zzahs r1 = (zzahs) this.zzc.get(r3);
        if (r1 != null) goto L8;
        r1 = this.zzb.zza(r3);
        zzagi.zzc(r3, "messageType");
        zzagi.zzc(r1, "schema");
        zzahs r4 = (zzahs) this.zzc.putIfAbsent(r3, r1);
        if (r4 == null) goto L8;
        return r4;
    L8:
        return r1;
    }
}
