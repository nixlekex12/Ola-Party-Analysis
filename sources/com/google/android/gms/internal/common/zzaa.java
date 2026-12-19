package com.google.android.gms.internal.common;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
class zzaa extends zzab {
    Object[] zza;
    int zzb;
    boolean zzc;

    zzaa(int r1) {
        this.zza = new Object[4];
    }

    @CanIgnoreReturnValue
    public final zzaa zza(Object r6) {
        r6.getClass();
        int r0 = this.zzb + 1;
        Object[] r1 = this.zza;
        int r2 = r1.length;
        if (r2 >= r0) goto L11;
        int r3 = (r2 + (r2 >> 1)) + 1;
        if (r3 >= r0) goto L7;
        int r4 = Integer.highestOneBit(r0 - 1);
        r3 = r4 + r4;
    L7:
        if (r3 >= 0) goto L9;
        r3 = Integer.MAX_VALUE;
    L9:
        this.zza = Arrays.copyOf(r1, r3);
    L13:
        this.zzc = false;
    L14:
        Object[] r5 = this.zza;
        int r7 = this.zzb;
        this.zzb = r7 + 1;
        r5[r7] = r6;
        return this;
    L11:
        if (this.zzc == false) goto L14;
        this.zza = (Object[]) r1.clone();
        goto L13
    }
}
