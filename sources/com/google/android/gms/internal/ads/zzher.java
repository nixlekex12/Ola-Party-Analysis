package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzher {
    private static final zzher zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    static {
        zza = new zzher(0, new int[0], new Object[0], false);
    }

    private zzher() {
        this(0, new int[8], new Object[8], true);
    }

    private zzher(int r2, int[] r3, Object[] r4, boolean r5) {
        this.zze = -1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzf = r5;
    }

    public static zzher zzc() {
        return zza;
    }

    static zzher zze(zzher r6, zzher r7) {
        int r0 = r6.zzb + r7.zzb;
        int[] r1 = Arrays.copyOf(r6.zzc, r0);
        System.arraycopy(r7.zzc, 0, r1, r6.zzb, r7.zzb);
        Object[] r2 = Arrays.copyOf(r6.zzd, r0);
        System.arraycopy(r7.zzd, 0, r2, r6.zzb, r7.zzb);
        return new zzher(r0, r1, r2, true);
    }

    static zzher zzf() {
        return new zzher();
    }

    private final void zzn(int r4) {
        int[] r0 = this.zzc;
        if (r4 <= r0.length) goto L12;
        int r1 = this.zzb;
        int r2 = r1 + (r1 / 2);
        if (r2 < r4) goto L8;
        r4 = r2;
    L8:
        if (r4 >= 8) goto L10;
        r4 = 8;
    L10:
        this.zzc = Arrays.copyOf(r0, r4);
        this.zzd = Arrays.copyOf(this.zzd, r4);
        return;
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L9;
        return false;
    L9:
        if ((r9 instanceof zzher) == true) goto L11;
        return false;
    L11:
        zzher r10 = (zzher) r9;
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
        int r1 = r0 + 527;
        int[] r2 = this.zzc;
        int r3 = 17;
        int r4 = 0;
        int r5 = 0;
        int r6 = 17;
    L3:
        if (r5 >= r0) goto L5;
        r6 = (r6 * 31) + r2[r5];
        r5 = r5 + 1;
        goto L3
    L5:
        int r7 = ((r1 * 31) + r6) * 31;
        Object[] r8 = this.zzd;
        int r9 = this.zzb;
    L6:
        if (r4 >= r9) goto L9;
        r3 = (r3 * 31) + r8[r4].hashCode();
        r4 = r4 + 1;
        goto L6
    L9:
        return r7 + r3;
    }

    public final int zza() {
        int r0 = this.zze;
        if (r0 != (-1)) goto L28;
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r1 >= this.zzb) goto L26;
        int r3 = this.zzc[r1];
        int r4 = r3 >>> 3;
        int r5 = r3 & 7;
        if (r5 != 0) goto L10;
        int r6 = r4 << 3;
        long r7 = ((Long) this.zzd[r1]).longValue();
        int r8 = zzhat.zzD(r6);
        int r9 = zzhat.zzE(r7);
    L24:
        int r10 = r8 + r9;
    L25:
        r2 = r2 + r10;
        r1 = r1 + 1;
        goto L6
    L10:
        if (r5 != 1) goto L12;
        int r11 = r4 << 3;
        ((Long) this.zzd[r1]).longValue();
        r10 = zzhat.zzD(r11) + 8;
        goto L25
    L12:
        if (r5 != 2) goto L14;
        int r12 = r4 << 3;
        zzhac r13 = (zzhac) this.zzd[r1];
        int r14 = zzhat.zzD(r12);
        int r15 = r13.zzd();
        r10 = r14 + (zzhat.zzD(r15) + r15);
        goto L25
    L14:
        if (r5 != 3) goto L16;
        int r16 = zzhat.zzD(r4 << 3);
        r8 = r16 + r16;
        r9 = ((zzher) this.zzd[r1]).zza();
        goto L24
    L16:
        if (r5 != 5) goto L19;
        int r17 = r4 << 3;
        ((Integer) this.zzd[r1]).intValue();
        r10 = zzhat.zzD(r17) + 4;
        goto L25
    L19:
        throw new IllegalStateException(zzhcd.zza());
    L26:
        this.zze = r2;
        return r2;
    L28:
        return r0;
    }

    public final int zzb() {
        int r0 = this.zze;
        if (r0 != (-1)) goto L10;
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r1 >= this.zzb) goto L8;
        int r3 = this.zzc[r1] >>> 3;
        zzhac r4 = (zzhac) this.zzd[r1];
        int r5 = zzhat.zzD(8);
        int r6 = zzhat.zzD(16) + zzhat.zzD(r3);
        int r7 = zzhat.zzD(24);
        int r8 = r4.zzd();
        int r9 = (r5 + r5) + r6;
        r2 = r2 + (r9 + (r7 + (zzhat.zzD(r8) + r8)));
        r1 = r1 + 1;
        goto L6
    L8:
        this.zze = r2;
        return r2;
    L10:
        return r0;
    }

    final zzher zzd(zzher r7) {
        if (r7.equals(zza) == false) goto L5;
        return this;
    L5:
        zzg();
        int r0 = this.zzb + r7.zzb;
        zzn(r0);
        System.arraycopy(r7.zzc, 0, this.zzc, this.zzb, r7.zzb);
        System.arraycopy(r7.zzd, 0, this.zzd, this.zzb, r7.zzb);
        this.zzb = r0;
        return this;
    }

    final void zzg() {
        if (this.zzf == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    public final void zzh() {
        if (this.zzf == false) goto L6;
        this.zzf = false;
        return;
    }

    final void zzi(StringBuilder r4, int r5) {
        int r0 = 0;
    L4:
        if (r0 >= this.zzb) goto L6;
        zzhdg.zzb(r4, r5, String.valueOf(this.zzc[r0] >>> 3), this.zzd[r0]);
        r0 = r0 + 1;
        goto L4
    }

    final void zzj(int r3, Object r4) {
        zzg();
        zzn(this.zzb + 1);
        int[] r0 = this.zzc;
        int r1 = this.zzb;
        r0[r1] = r3;
        this.zzd[r1] = r4;
        this.zzb = r1 + 1;
    }

    final void zzk(zzhfi r4) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= this.zzb) goto L6;
        r4.zzw(this.zzc[r0] >>> 3, this.zzd[r0]);
        r0 = r0 + 1;
        goto L4
    }

    public final void zzl(zzhfi r7) throws IOException {
        if (this.zzb == 0) goto L24;
        int r0 = 0;
    L6:
        if (r0 >= this.zzb) goto L32;
        int r1 = this.zzc[r0];
        Object r2 = this.zzd[r0];
        int r3 = r1 & 7;
        int r4 = r1 >>> 3;
        if (r3 != 0) goto L10;
        r7.zzt(r4, ((Long) r2).longValue());
    L23:
        r0 = r0 + 1;
        goto L6
    L10:
        if (r3 != 1) goto L12;
        r7.zzm(r4, ((Long) r2).longValue());
        goto L23
    L12:
        if (r3 == 2) goto L20;
        if (r3 != 3) goto L15;
        r7.zzF(r4);
        ((zzher) r2).zzl(r7);
        r7.zzh(r4);
        goto L23
    L15:
        if (r3 != 5) goto L18;
        r7.zzk(r4, ((Integer) r2).intValue());
        goto L23
    L18:
        throw new RuntimeException(zzhcd.zza());
    L20:
        r7.zzd(r4, (zzhac) r2);
        goto L23
    L32:
        return;
    }

    final boolean zzm(int r6, zzham r7) throws IOException {
        zzg();
        int r0 = r6 & 7;
        if (r0 == 0) goto L29;
        if (r0 != 1) goto L6;
        zzj(r6, Long.valueOf(r7.zzo()));
        return true;
    L6:
        if (r0 != 2) goto L8;
        zzj(r6, r7.zzw());
        return true;
    L8:
        if (r0 == 3) goto L18;
        if (r0 != 4) goto L11;
        return false;
    L11:
        if (r0 != 5) goto L15;
        zzj(r6, Integer.valueOf(r7.zzg()));
        return true;
    L15:
        throw zzhcd.zza();
    L18:
        zzher r1 = new zzher();
    L19:
        int r4 = r7.zzm();
        if (r4 == 0) goto L23;
        if (r1.zzm(r4, r7) == true) goto L19;
    L23:
        r7.zzz(4 | ((r6 >>> 3) << 3));
        zzj(r6, r1);
        return true;
    L29:
        zzj(r6, Long.valueOf(r7.zzp()));
        return true;
    }
}
