package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgaw {
    zzgaw() {
    }

    static int zze(int r1, int r2) {
        int r3 = (r1 + (r1 >> 1)) + 1;
        if (r3 >= r2) goto L5;
        int r4 = Integer.highestOneBit(r2 - 1);
        r3 = r4 + r4;
    L5:
        if (r3 >= 0) goto L8;
        return Integer.MAX_VALUE;
    L8:
        return r3;
    }

    public abstract zzgaw zzb(Object r1);
}
