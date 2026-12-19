package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgcm {
    static Object zza(@CheckForNull Object r2, int r3) {
        if (r2 == null) goto L5;
        return r2;
    L5:
        throw new NullPointerException("at index " + r3);
    }

    static Object[] zzb(Object[] r2, int r3) {
        int r0 = 0;
    L3:
        if (r0 >= r3) goto L5;
        zza(r2[r0], r0);
        r0 = r0 + 1;
        goto L3
    L5:
        return r2;
    }
}
