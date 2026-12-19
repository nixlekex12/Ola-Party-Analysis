package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzcfu {
    private final ArrayList zza;
    private long zzb;

    zzcfu() {
        this.zza = new ArrayList();
    }

    final long zza() {
        Iterator r0 = this.zza.iterator();
    L4:
        if (r0.hasNext() == false) goto L16;
        Iterator r1 = ((zzhp) r0.next()).zze().entrySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L14;
        Map.Entry r2 = (Map.Entry) r1.next();
        if ("content-length".equalsIgnoreCase((String) r2.getKey()) == false) goto L7;
        long r3 = Long.parseLong((String) ((List) r2.getValue()).get(0));     // Catch: RuntimeException -> L13
        this.zzb = Math.max(this.zzb, r3);     // Catch: RuntimeException -> L13
        goto L7
    L14:
        r0.remove();
        goto L4
    L16:
        return this.zzb;
    }

    final void zzb(zzhp r2) {
        this.zza.add(r2);
    }
}
