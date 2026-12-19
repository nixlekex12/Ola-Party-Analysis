package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmm {
    private static final zzmm zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    static {
        zza = new zzmm(0, new int[0], new Object[0], false);
    }

    private zzmm() {
        this(0, new int[8], new Object[8], true);
    }

    private zzmm(int r2, int[] r3, Object[] r4, boolean r5) {
        this.zze = -1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzf = r5;
    }

    public static zzmm zzc() {
        return zza;
    }

    static zzmm zzd(zzmm r6, zzmm r7) {
        int r0 = r6.zzb + r7.zzb;
        int[] r1 = Arrays.copyOf(r6.zzc, r0);
        System.arraycopy(r7.zzc, 0, r1, r6.zzb, r7.zzb);
        Object[] r2 = Arrays.copyOf(r6.zzd, r0);
        System.arraycopy(r7.zzd, 0, r2, r6.zzb, r7.zzb);
        return new zzmm(r0, r1, r2, true);
    }

    static zzmm zze() {
        return new zzmm(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L9;
        return false;
    L9:
        if ((r9 instanceof zzmm) == true) goto L11;
        return false;
    L11:
        zzmm r10 = (zzmm) r9;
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

    public final int zza() {
        int r0 = this.zze;
        if (r0 != (-1)) goto L29;
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r1 >= this.zzb) goto L27;
        int r3 = this.zzc[r1];
        int r4 = r3 >>> 3;
        int r5 = r3 & 7;
        if (r5 != 0) goto L10;
        long r6 = ((Long) this.zzd[r1]).longValue();
        int r7 = zzjj.zzA(r4 << 3);
        int r8 = zzjj.zzB(r6);
    L24:
        int r9 = r7 + r8;
    L25:
        r2 = r2 + r9;
    L26:
        r1 = r1 + 1;
        goto L6
    L10:
        if (r5 != 1) goto L12;
        ((Long) this.zzd[r1]).longValue();
        r9 = zzjj.zzA(r4 << 3) + 8;
        goto L25
    L12:
        if (r5 != 2) goto L14;
        zzjb r10 = (zzjb) this.zzd[r1];
        int r11 = zzjj.zzA(r4 << 3);
        int r12 = r10.zzd();
        r2 = r2 + (r11 + (zzjj.zzA(r12) + r12));
        goto L26
    L14:
        if (r5 != 3) goto L16;
        int r13 = zzjj.zzz(r4);
        r7 = r13 + r13;
        r8 = ((zzmm) this.zzd[r1]).zza();
        goto L24
    L16:
        if (r5 != 5) goto L19;
        ((Integer) this.zzd[r1]).intValue();
        r9 = zzjj.zzA(r4 << 3) + 4;
        goto L25
    L19:
        throw new IllegalStateException(zzkm.zza());
    L27:
        this.zze = r2;
        return r2;
    L29:
        return r0;
    }

    public final int zzb() {
        int r0 = this.zze;
        if (r0 != (-1)) goto L10;
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r1 >= this.zzb) goto L8;
        int r3 = this.zzc[r1];
        zzjb r4 = (zzjb) this.zzd[r1];
        int r5 = zzjj.zzA(8);
        int r6 = r4.zzd();
        r2 = r2 + (((r5 + r5) + (zzjj.zzA(16) + zzjj.zzA(r3 >>> 3))) + (zzjj.zzA(24) + (zzjj.zzA(r6) + r6)));
        r1 = r1 + 1;
        goto L6
    L8:
        this.zze = r2;
        return r2;
    L10:
        return r0;
    }

    public final void zzf() {
        this.zzf = false;
    }

    final void zzg(StringBuilder r4, int r5) {
        int r0 = 0;
    L4:
        if (r0 >= this.zzb) goto L6;
        zzll.zzb(r4, r5, String.valueOf(this.zzc[r0] >>> 3), this.zzd[r0]);
        r0 = r0 + 1;
        goto L4
    }

    final void zzh(int r4, Object r5) {
        if (this.zzf == false) goto L14;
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

    public final void zzi(zznd r6) throws IOException {
        if (this.zzb == 0) goto L25;
        int r0 = 0;
    L6:
        if (r0 >= this.zzb) goto L33;
        int r1 = this.zzc[r0];
        Object r2 = this.zzd[r0];
        int r3 = r1 >>> 3;
        int r4 = r1 & 7;
        if (r4 != 0) goto L10;
        r6.zzt(r3, ((Long) r2).longValue());
    L24:
        r0 = r0 + 1;
        goto L6
    L10:
        if (r4 != 1) goto L12;
        r6.zzm(r3, ((Long) r2).longValue());
        goto L24
    L12:
        if (r4 != 2) goto L14;
        r6.zzd(r3, (zzjb) r2);
        goto L24
    L14:
        if (r4 != 3) goto L16;
        r6.zzE(r3);
        ((zzmm) r2).zzi(r6);
        r6.zzh(r3);
        goto L24
    L16:
        if (r4 != 5) goto L19;
        r6.zzk(r3, ((Integer) r2).intValue());
        goto L24
    L19:
        throw new RuntimeException(zzkm.zza());
    L33:
        return;
    }
}
