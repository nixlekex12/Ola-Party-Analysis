package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfl {
    private int zza;
    private long[] zzb;

    public zzfl() {
        throw null;
    }

    public zzfl(int r1) {
        this.zzb = new long[32];
    }

    public final int zza() {
        return this.zza;
    }

    public final long zzb(int r5) {
        if (r5 < 0) goto L8;
        if (r5 >= this.zza) goto L8;
        return this.zzb[r5];
    L8:
        throw new IndexOutOfBoundsException("Invalid index " + r5 + ", size is " + this.zza);
    }

    public final void zzc(long r4) {
        int r0 = this.zza;
        long[] r1 = this.zzb;
        if (r0 != r1.length) goto L5;
        this.zzb = Arrays.copyOf(r1, r0 + r0);
    L5:
        long[] r2 = this.zzb;
        int r3 = this.zza;
        this.zza = r3 + 1;
        r2[r3] = r4;
    }
}
