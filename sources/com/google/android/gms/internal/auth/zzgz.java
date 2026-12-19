package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgz {
    private static final zzgz zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private boolean zze;

    static {
        zza = new zzgz(0, new int[0], new Object[0], false);
    }

    private zzgz() {
        this(0, new int[8], new Object[8], true);
    }

    private zzgz(int r1, int[] r2, Object[] r3, boolean r4) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
    }

    public static zzgz zza() {
        return zza;
    }

    static zzgz zzb(zzgz r6, zzgz r7) {
        int r0 = r6.zzb + r7.zzb;
        int[] r1 = Arrays.copyOf(r6.zzc, r0);
        System.arraycopy(r7.zzc, 0, r1, r6.zzb, r7.zzb);
        Object[] r2 = Arrays.copyOf(r6.zzd, r0);
        System.arraycopy(r7.zzd, 0, r2, r6.zzb, r7.zzb);
        return new zzgz(r0, r1, r2, true);
    }

    static zzgz zzc() {
        return new zzgz(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L9;
        return false;
    L9:
        if ((r9 instanceof zzgz) == true) goto L11;
        return false;
    L11:
        zzgz r10 = (zzgz) r9;
        int r2 = this.zzb;
        if (r2 != r10.zzb) goto L25;
        int[] r3 = this.zzc;
        int[] r4 = r10.zzc;
        int r5 = 0;
    L14:
        if (r5 >= r2) goto L19;
        if (r3[r5] != r4[r5]) goto L25;
        r5 = r5 + 1;
        goto L14
    L19:
        Object[] r6 = this.zzd;
        Object[] r11 = r10.zzd;
        int r7 = this.zzb;
        int r8 = 0;
    L20:
        if (r8 >= r7) goto L24;
        if (r6[r8].equals(r11[r8]) == false) goto L25;
        r8 = r8 + 1;
        goto L20
    L24:
        return true;
    L25:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zzb;
        int r1 = (r0 + 527) * 31;
        int[] r2 = this.zzc;
        int r3 = 0;
        int r4 = 17;
        int r5 = 0;
        int r6 = 17;
    L3:
        if (r5 >= r0) goto L5;
        r6 = (r6 * 31) + r2[r5];
        r5 = r5 + 1;
        goto L3
    L5:
        int r7 = (r1 + r6) * 31;
        Object[] r8 = this.zzd;
        int r9 = this.zzb;
    L6:
        if (r3 >= r9) goto L9;
        r4 = (r4 * 31) + r8[r3].hashCode();
        r3 = r3 + 1;
        goto L6
    L9:
        return r7 + r4;
    }

    public final void zzd() {
        this.zze = false;
    }

    final void zze(StringBuilder r4, int r5) {
        int r0 = 0;
    L4:
        if (r0 >= this.zzb) goto L6;
        zzfy.zzb(r4, r5, String.valueOf(this.zzc[r0] >>> 3), this.zzd[r0]);
        r0 = r0 + 1;
        goto L4
    }

    final void zzf(int r4, Object r5) {
        if (this.zze == false) goto L14;
        int r0 = this.zzb;
        int[] r1 = this.zzc;
        if (r0 == r1.length) goto L7;
    L11:
        int[] r2 = this.zzc;
        int r3 = this.zzb;
        r2[r3] = r4;
        this.zzd[r3] = r5;
        this.zzb = r3 + 1;
        return;
    L7:
        if (r0 >= 4) goto L9;
        int r6 = 8;
    L10:
        int r7 = r0 + r6;
        this.zzc = Arrays.copyOf(r1, r7);
        this.zzd = Arrays.copyOf(this.zzd, r7);
        goto L11
    L9:
        r6 = r0 >> 1;
        goto L10
    L14:
        throw new UnsupportedOperationException();
    }
}
