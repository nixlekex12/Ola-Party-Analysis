package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfm {
    private int zza;
    private int zzb;
    private long[] zzc;
    private int zzd;

    public zzfm() {
        throw null;
    }

    public zzfm(int r3) {
        int r4 = 16;
        if (Integer.bitCount(16) == 1) goto L5;
        int r5 = Integer.highestOneBit(15);
        r4 = r5 + r5;
    L5:
        this.zza = 0;
        this.zzb = 0;
        long[] r6 = new long[r4];
        this.zzc = r6;
        this.zzd = r6.length - 1;
    }

    public final long zza() {
        if (this.zzb == 0) goto L7;
        return this.zzc[this.zza];
    L7:
        throw new NoSuchElementException();
    }

    public final long zzb() {
        int r0 = this.zzb;
        if (r0 == 0) goto L7;
        long[] r1 = this.zzc;
        int r2 = this.zza;
        long r3 = r1[r2];
        this.zza = this.zzd & (r2 + 1);
        this.zzb = r0 - 1;
        return r3;
    L7:
        throw new NoSuchElementException();
    }

    public final void zzc() {
        this.zza = 0;
        this.zzb = 0;
    }

    public final boolean zzd() {
        if (this.zzb != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
