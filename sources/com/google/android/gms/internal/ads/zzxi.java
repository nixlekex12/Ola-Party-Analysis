package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxi {
    private final Random zza;
    private final int[] zzb;
    private final int[] zzc;

    public zzxi(int r2) {
        this(0, new Random());
    }

    private zzxi(int r1, Random r2) {
        this(new int[0], r2);
    }

    private zzxi(int[] r3, Random r4) {
        this.zzb = r3;
        this.zza = r4;
        this.zzc = new int[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        this.zzc[r3[r5]] = r5;
        r5 = r5 + 1;
        goto L4
    }

    public final int zza() {
        int[] r0 = this.zzb;
        if (r0.length > 0) goto L5;
        return -1;
    L5:
        return r0[0];
    }

    public final int zzb() {
        int[] r0 = this.zzb;
        int r1 = r0.length;
        if (r1 > 0) goto L5;
        return -1;
    L5:
        return r0[r1 - 1];
    }

    public final int zzc() {
        return this.zzb.length;
    }

    public final int zzd(int r3) {
        int r4 = this.zzc[r3] + 1;
        int[] r0 = this.zzb;
        if (r4 < r0.length) goto L5;
        return -1;
    L5:
        return r0[r4];
    }

    public final int zze(int r2) {
        int r3 = this.zzc[r2] - 1;
        if (r3 >= 0) goto L5;
        return -1;
    L5:
        return this.zzb[r3];
    }

    public final zzxi zzf() {
        return new zzxi(0, new Random(this.zza.nextLong()));
    }

    public final zzxi zzg(int r8, int r9) {
        int[] r10 = new int[r9];
        int[] r0 = new int[r9];
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r9) goto L5;
        r10[r2] = this.zza.nextInt(this.zzb.length + 1);
        int r4 = r2 + 1;
        int r3 = this.zza.nextInt(r4);
        r0[r2] = r0[r3];
        r0[r3] = r2;
        r2 = r4;
        goto L3
    L5:
        Arrays.sort(r10);
        int[] r5 = new int[this.zzb.length + r9];
        int r6 = 0;
        int r7 = 0;
    L6:
        int[] r11 = this.zzb;
        if (r1 >= (r11.length + r9)) goto L18;
        if (r6 < r9) goto L10;
    L12:
        int r12 = r7 + 1;
        int r13 = r11[r7];
        r5[r1] = r13;
        if (r13 < 0) goto L15;
        r5[r1] = r13 + r9;
    L15:
        r7 = r12;
    L16:
        r1 = r1 + 1;
        goto L6
    L10:
        if (r7 != r10[r6]) goto L12;
        int r14 = r6 + 1;
        r5[r1] = r0[r6];
        r6 = r14;
        goto L16
    L18:
        return new zzxi(r5, new Random(this.zza.nextLong()));
    }

    public final zzxi zzh(int r5, int r6) {
        int[] r7 = new int[this.zzb.length - r6];
        int r0 = 0;
        int r1 = 0;
    L3:
        int[] r2 = this.zzb;
        if (r0 >= r2.length) goto L15;
        int r3 = r2[r0];
        if (r3 < 0) goto L9;
        if (r3 >= r6) goto L9;
        r1 = r1 + 1;
    L13:
        r0 = r0 + 1;
    L9:
        int r4 = r0 - r1;
        if (r3 < 0) goto L12;
        r3 = r3 - r6;
    L12:
        r7[r4] = r3;
        goto L13
    L15:
        return new zzxi(r7, new Random(this.zza.nextLong()));
    }
}
