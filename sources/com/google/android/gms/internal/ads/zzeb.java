package com.google.android.gms.internal.ads;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzeb {
    private final int zza;
    private final int zzb;
    private final float zzc;
    private final float zzd;
    private final float zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final short[] zzi;
    private short[] zzj;
    private int zzk;
    private short[] zzl;
    private int zzm;
    private short[] zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private int zzv;

    public zzeb(int r1, int r2, float r3, float r4, int r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r1 / r5;
        this.zzf = r1 / 400;
        int r6 = r1 / 65;
        this.zzg = r6;
        int r7 = r6 + r6;
        this.zzh = r7;
        this.zzi = new short[r7];
        int r8 = r7 * r2;
        this.zzj = new short[r8];
        this.zzl = new short[r8];
        this.zzn = new short[r8];
    }

    private final int zzg(short[] r10, int r11, int r12, int r13) {
        int r0 = 1;
        int r2 = 255;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r12 > r13) goto L18;
        int r5 = 0;
        int r6 = 0;
    L5:
        if (r5 >= r12) goto L7;
        int r7 = this.zzb * r11;
        r6 = r6 + Math.abs(r10[r7 + r5] - r10[(r7 + r12) + r5]);
        r5 = r5 + 1;
        goto L5
    L7:
        int r8 = r6 * r3;
        int r9 = r0 * r12;
        if (r8 >= r9) goto L10;
        r0 = r6;
    L10:
        if (r8 >= r9) goto L12;
        r3 = r12;
    L12:
        int r14 = r6 * r2;
        int r15 = r4 * r12;
        if (r14 <= r15) goto L15;
        r4 = r6;
    L15:
        if (r14 <= r15) goto L17;
        r2 = r12;
    L17:
        r12 = r12 + 1;
        goto L3
    L18:
        this.zzu = r0 / r3;
        this.zzv = r4 / r2;
        return r3;
    }

    private final void zzh(short[] r5, int r6, int r7) {
        short[] r0 = zzl(this.zzl, this.zzm, r7);
        this.zzl = r0;
        int r1 = this.zzm;
        int r2 = this.zzb;
        System.arraycopy(r5, r6 * r2, r0, r1 * r2, r7 * r2);
        this.zzm += r7;
    }

    private final void zzi(short[] r7, int r8, int r9) {
        int r1 = 0;
    L4:
        if (r1 >= (this.zzh / r9)) goto L10;
        int r2 = 0;
        int r3 = 0;
    L6:
        int r4 = this.zzb;
        int r5 = r4 * r9;
        if (r2 >= r5) goto L9;
        r3 = r3 + r7[((r4 * r8) + (r5 * r1)) + r2];
        r2 = r2 + 1;
        goto L6
    L9:
        this.zzi[r1] = (short) (r3 / r5);
        r1 = r1 + 1;
        goto L4
    }

    private static void zzj(int r8, int r9, short[] r10, int r11, short[] r12, int r13, short[] r14, int r15) {
        int r1 = 0;
    L3:
        if (r1 >= r9) goto L8;
        int r4 = (r13 * r9) + r1;
        int r3 = (r15 * r9) + r1;
        int r2 = (r11 * r9) + r1;
        int r5 = 0;
    L5:
        if (r5 >= r8) goto L7;
        r10[r2] = (short) (((r12[r4] * (r8 - r5)) + (r14[r3] * r5)) / r8);
        r2 = r2 + r9;
        r4 = r4 + r9;
        r3 = r3 + r9;
        r5 = r5 + 1;
        goto L5
    L7:
        r1 = r1 + 1;
        goto L3
    }

    private final void zzk() {
        float r1 = this.zzc / this.zzd;
        double r2 = r1;
        int r7 = this.zzm;
        if (r2 <= 1.00001d) goto L5;
    L8:
        int r8 = this.zzk;
        if (r8 < this.zzh) goto L64;
        int r9 = 0;
    L12:
        int r10 = this.zzr;
        if (r10 <= 0) goto L15;
        int r11 = Math.min(this.zzh, r10);
        zzh(this.zzj, r9, r11);
        this.zzr -= r11;
        r9 = r9 + r11;
    L62:
        if ((this.zzh + r9) <= r8) goto L12;
        int r3 = this.zzk - r9;
        short[] r4 = this.zzj;
        int r5 = this.zzb;
        System.arraycopy(r4, r9 * r5, r4, 0, r5 * r3);
        this.zzk = r3;
        goto L64
    L15:
        short[] r12 = this.zzj;
        int r13 = this.zza;
        if (r13 <= 4000) goto L18;
        int r14 = r13 / 4000;
    L20:
        if (this.zzb != 1) goto L23;
        if (r14 != 1) goto L23;
        int r15 = zzg(r12, r9, this.zzf, this.zzg);
    L36:
        int r16 = this.zzu;
        int r17 = this.zzv;
        if (r16 == 0) goto L48;
        int r18 = this.zzs;
        if (r18 == 0) goto L48;
        if (r17 > (r16 * 3)) goto L48;
        if ((r16 + r16) <= (this.zzt * 3)) goto L48;
        int r19 = r18;
    L49:
        int r110 = r9 + r19;
        this.zzt = r16;
        this.zzs = r15;
        float r111 = r19;
        if (r2 <= 1.0d) goto L56;
        short[] r112 = this.zzj;
        float r113 = (-1.0f) + r1;
        if (r1 < 2.0f) goto L54;
        int r114 = (int) (r111 / r113);
    L55:
        short[] r115 = zzl(this.zzl, this.zzm, r114);
        this.zzl = r115;
        int r116 = r114;
        zzj(r114, this.zzb, r115, this.zzm, r112, r9, r112, r110);
        this.zzm += r116;
        r9 = r9 + (r19 + r116);
        goto L62
    L54:
        this.zzr = (int) ((r111 * (2.0f - r1)) / r113);
        r114 = r19;
        goto L55
    L56:
        int r117 = r19;
        short[] r118 = this.zzj;
        float r119 = 1.0f - r1;
        if (r1 >= 0.5f) goto L59;
        int r120 = (int) ((r111 * r1) / r119);
    L60:
        int r121 = r117 + r120;
        short[] r122 = zzl(this.zzl, this.zzm, r121);
        this.zzl = r122;
        int r123 = this.zzb;
        System.arraycopy(r118, r9 * r123, r122, this.zzm * r123, r123 * r117);
        zzj(r120, this.zzb, this.zzl, this.zzm + r117, r118, r110, r118, r9);
        this.zzm += r121;
        r9 = r9 + r120;
        goto L62
    L59:
        this.zzr = (int) ((r111 * ((r1 + r1) - 1.0f)) / r119);
        r120 = r117;
    L48:
        r19 = r15;
    L23:
        zzi(r12, r9, r14);
        int r124 = zzg(this.zzi, 0, this.zzf / r14, this.zzg / r14);
        if (r14 == 1) goto L35;
        int r125 = r124 * r14;
        int r126 = r14 * 4;
        int r127 = this.zzf;
        int r128 = r125 - r126;
        if (r128 < r127) goto L28;
        r127 = r128;
    L28:
        int r129 = r125 + r126;
        int r130 = this.zzg;
        if (r129 <= r130) goto L32;
        r129 = r130;
    L32:
        if (this.zzb != 1) goto L34;
        r15 = zzg(r12, r9, r127, r129);
        goto L36
    L34:
        zzi(r12, r9, 1);
        r15 = zzg(this.zzi, 0, r127, r129);
        goto L36
    L35:
        r15 = r124;
        goto L36
    L18:
        r14 = 1;
    L64:
        float r6 = this.zze * this.zzd;
        if (r6 != 1.0f) goto L67;
        return;
    L67:
        if (this.zzm == r7) goto L108;
        int r20 = this.zza;
        int r21 = (int) (r20 / r6);
    L71:
        if (r21 > 16384) goto L95;
        if (r20 > 16384) goto L95;
        int r22 = this.zzm - r7;
        short[] r23 = zzl(this.zzn, this.zzo, r22);
        this.zzn = r23;
        short[] r24 = this.zzl;
        int r25 = this.zzb;
        System.arraycopy(r24, r7 * r25, r23, this.zzo * r25, r25 * r22);
        this.zzm = r7;
        this.zzo += r22;
        int r26 = 0;
    L75:
        int r27 = this.zzo;
        int r28 = r27 - 1;
        if (r26 >= r28) goto L92;
    L77:
        int r29 = this.zzp + 1;
        int r30 = r29 * r21;
        int r31 = this.zzq;
        if (r30 <= (r31 * r20)) goto L84;
        this.zzl = zzl(this.zzl, this.zzm, 1);
        int r32 = 0;
    L80:
        int r33 = this.zzb;
        if (r32 >= r33) goto L83;
        short[] r34 = this.zzl;
        int r35 = this.zzm * r33;
        short[] r131 = this.zzn;
        int r132 = (r26 * r33) + r32;
        short r133 = r131[r132];
        short r36 = r131[r132 + r33];
        int r134 = this.zzq * r20;
        int r135 = this.zzp;
        int r136 = r135 * r21;
        int r137 = (r135 + 1) * r21;
        int r138 = r137 - r134;
        int r139 = r137 - r136;
        r34[r35 + r32] = (short) (((r133 * r138) + ((r139 - r138) * r36)) / r139);
        r32 = r32 + 1;
        goto L80
    L83:
        this.zzq++;
        this.zzm++;
        goto L77
    L84:
        this.zzp = r29;
        if (r29 != r20) goto L91;
        this.zzp = 0;
        if (r31 != r21) goto L89;
        boolean r37 = true;
    L90:
        zzeq.zzf(r37);
        this.zzq = 0;
        goto L91
    L89:
        r37 = false;
    L91:
        r26 = r26 + 1;
        goto L75
    L92:
        if (r28 == 0) goto L107;
        short[] r38 = this.zzn;
        int r39 = this.zzb;
        System.arraycopy(r38, r28 * r39, r38, 0, (r27 - r28) * r39);
        this.zzo -= r28;
        return;
    L107:
        return;
    L95:
        r21 = r21 / 2;
        r20 = r20 / 2;
        goto L71
    L108:
        return;
    L5:
        if (r2 < 0.99999d) goto L8;
        zzh(this.zzj, 0, this.zzk);
        this.zzk = 0;
        goto L64
    }

    private final short[] zzl(short[] r3, int r4, int r5) {
        int r0 = r3.length;
        int r1 = this.zzb;
        int r2 = r0 / r1;
        if ((r4 + r5) > r2) goto L6;
        return r3;
    L6:
        return Arrays.copyOf(r3, (((r2 * 3) / 2) + r5) * r1);
    }

    public final int zza() {
        int r0 = this.zzm * this.zzb;
        return r0 + r0;
    }

    public final int zzb() {
        int r0 = this.zzk * this.zzb;
        return r0 + r0;
    }

    public final void zzc() {
        this.zzk = 0;
        this.zzm = 0;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = 0;
        this.zzu = 0;
        this.zzv = 0;
    }

    public final void zzd(ShortBuffer r5) {
        int r0 = Math.min(r5.remaining() / this.zzb, this.zzm);
        int r1 = this.zzb * r0;
        r5.put(this.zzl, 0, r1);
        int r6 = this.zzm - r0;
        this.zzm = r6;
        int r2 = this.zzb;
        short[] r3 = this.zzl;
        System.arraycopy(r3, r0 * r2, r3, 0, r6 * r2);
    }

    public final void zze() {
        int r0 = this.zzk;
        int r2 = this.zzm;
        float r3 = this.zzo;
        float r4 = this.zzc;
        float r5 = this.zze;
        float r6 = this.zzd;
        int r7 = r2 + ((int) ((((r0 / (r4 / r6)) + r3) / (r5 * r6)) + 0.5f));
        int r1 = this.zzh;
        this.zzj = zzl(this.zzj, r0, (r1 + r1) + r0);
        int r8 = 0;
    L3:
        int r9 = this.zzh;
        int r10 = this.zzb;
        int r11 = r9 + r9;
        if (r8 >= (r11 * r10)) goto L6;
        this.zzj[(r10 * r0) + r8] = 0;
        r8 = r8 + 1;
        goto L3
    L6:
        this.zzk += r11;
        zzk();
        if (this.zzm <= r7) goto L9;
        this.zzm = r7;
    L9:
        this.zzk = 0;
        this.zzr = 0;
        this.zzo = 0;
    }

    public final void zzf(ShortBuffer r6) {
        int r0 = r6.remaining();
        int r1 = this.zzb;
        int r2 = r0 / r1;
        int r3 = r1 * r2;
        short[] r4 = zzl(this.zzj, this.zzk, r2);
        this.zzj = r4;
        r6.get(r4, this.zzk * this.zzb, (r3 + r3) / 2);
        this.zzk += r2;
        zzk();
    }
}
