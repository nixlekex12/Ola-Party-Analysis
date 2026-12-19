package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzw {
    Object[] zza;
    int zzb;
    zzv zzc;

    public zzw() {
        this.zza = new Object[8];
    }

    public final zzw zza(Object r5, Object r6) {
        int r0 = this.zzb + 1;
        Object[] r1 = this.zza;
        int r2 = r1.length;
        int r3 = r0 + r0;
        if (r3 <= r2) goto L10;
        int r4 = (r2 + (r2 >> 1)) + 1;
        if (r4 >= r3) goto L7;
        int r7 = Integer.highestOneBit(r3 - 1);
        r4 = r7 + r7;
    L7:
        if (r4 >= 0) goto L9;
        r4 = Integer.MAX_VALUE;
    L9:
        this.zza = Arrays.copyOf(r1, r4);
    L10:
        zzp.zza(r5, r6);
        Object[] r8 = this.zza;
        int r9 = this.zzb;
        int r10 = r9 + r9;
        r8[r10] = r5;
        r8[r10 + 1] = r6;
        this.zzb = r9 + 1;
        return this;
    }

    public final zzx zzb() {
        zzv r0 = this.zzc;
        if (r0 != null) goto L10;
        zzaf r1 = zzaf.zzf(this.zzb, this.zza, this);
        zzv r2 = this.zzc;
        if (r2 != null) goto L8;
        return r1;
    L8:
        throw r2.zza();
    L10:
        throw r0.zza();
    }
}
