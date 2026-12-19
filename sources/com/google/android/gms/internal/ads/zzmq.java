package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmq {
    public static final zzmq zza = null;
    public final int zzb;

    static {
        zza = new zzmq(0, false);
    }

    public zzmq(int r1, boolean r2) {
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L5;
        return true;
    L5:
        if (r4 != null) goto L7;
        return false;
    L7:
        if (zzmq.class != r4.getClass()) goto L13;
        zzmq r5 = (zzmq) r4;
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        return 0;
    }
}
