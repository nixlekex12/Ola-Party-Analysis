package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzl {
    public final int zza;

    public zzl(int r1, float r2) {
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L13:
        return false;
    L8:
        if (zzl.class != r5.getClass()) goto L13;
        zzl r6 = (zzl) r5;
        if (Float.compare(0.0f, 0.0f) != 0) goto L13;
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(0.0f) + 16337;
    }
}
