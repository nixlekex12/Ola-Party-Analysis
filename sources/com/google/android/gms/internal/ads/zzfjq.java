package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfjq {
    private final HashMap zza;

    public zzfjq() {
        this.zza = new HashMap();
    }

    public final zzfjp zza(zzfjg r2, Context r3, zzfiy r4, zzfjw r5) {
        zzfjp r0 = (zzfjp) this.zza.get(r2);
        if (r0 != null) goto L6;
        zzfjd r1 = new zzfjd(zzfjj.zza(r2, r3));
        zzfjp r6 = new zzfjp(r1, new zzfjy(r1, r4, r5));
        this.zza.put(r2, r6);
        return r6;
    L6:
        return r0;
    }
}
