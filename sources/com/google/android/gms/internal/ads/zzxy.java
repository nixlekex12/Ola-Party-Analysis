package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxy extends zzya {
    private final zzzu zzd;
    private final zzgbc zze;
    private final zzer zzf;

    protected zzxy(zzde r5, int[] r6, int r7, zzzu r8, long r9, long r11, long r13, int r15, int r16, float r17, float r18, List r19, zzer r20) {
        super(r5, r6, 0);
        this.zzd = r8;
        this.zze = zzgbc.zzk(r19);
        this.zzf = r20;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* bridge */ /* synthetic */ zzgbc zzf(zzzf[] r22) {
        ArrayList r0 = new ArrayList();
        char r1 = 0;
        int r2 = 0;
    L3:
        int r5 = 2;
        int r6 = 1;
        if (r2 >= 2) goto L12;
        zzzf r7 = r22[r2];
        if (r7 != null) goto L8;
    L10:
        r0.add(null);
    L11:
        r2 = r2 + 1;
        goto L3
    L8:
        if (r7.zzb.length <= 1) goto L10;
        zzgaz r8 = new zzgaz();
        r8.zzf(new zzxw(0, 0));
        r0.add(r8);
        goto L11
    L12:
        long[][] r3 = new long[2][];
        int r9 = 0;
    L14:
        if (r9 >= 2) goto L27;
        zzzf r10 = r22[r9];
        if (r10 != null) goto L18;
        r3[r9] = new long[0];
    L26:
        r9 = r9 + 1;
        goto L14
    L18:
        r3[r9] = new long[r10.zzb.length];
        int r11 = 0;
    L19:
        int[] r12 = r10.zzb;
        if (r11 >= r12.length) goto L25;
        long r13 = r10.zza.zzb(r12[r11]).zzj;
        long[] r14 = r3[r9];
        if (r13 != (-1)) goto L24;
        r13 = 0;
    L24:
        r14[r11] = r13;
        r11 = r11 + 1;
        goto L19
    L25:
        Arrays.sort(r3[r9]);
        goto L26
    L27:
        int[] r15 = new int[2];
        long[] r16 = new long[2];
        int r17 = 0;
    L28:
        if (r17 >= 2) goto L34;
        long[] r18 = r3[r17];
        if (r18.length != 0) goto L32;
        long r19 = 0;
    L33:
        r16[r17] = r19;
        r17 = r17 + 1;
        goto L28
    L32:
        r19 = r18[0];
        goto L33
    L34:
        zzg(r0, r16);
        zzgbn r4 = zzgci.zzc(zzgcn.zzc()).zzb(2).zza();
        int r20 = 0;
    L35:
        if (r20 >= r5) goto L55;
        int r110 = r3[r20].length;
        if (r110 <= r6) goto L54;
        double[] r111 = new double[r110];
        int r112 = 0;
    L40:
        long[] r113 = r3[r20];
        double r114 = 0.0d;
        if (r112 >= r113.length) goto L47;
        long r21 = r113[r112];
        if (r21 == (-1)) goto L46;
        r114 = Math.log(r21);
    L46:
        r111[r112] = r114;
        r112 = r112 + 1;
        goto L40
    L47:
        int r115 = r110 - 1;
        double r23 = r111[r115] - r111[r1];
        int r116 = 0;
    L48:
        if (r116 >= r115) goto L54;
        double r117 = r111[r116];
        r116 = r116 + 1;
        double r118 = r117 + r111[r116];
        if (r23 != 0.0d) goto L52;
        double r119 = 1.0d;
    L53:
        r4.zzq(Double.valueOf(r119), Integer.valueOf(r20));
        r1 = 0;
        goto L48
    L52:
        r119 = ((r118 * 0.5d) - r111[r1]) / r23;
    L54:
        r20 = r20 + 1;
        r1 = 0;
        r5 = 2;
        r6 = 1;
        goto L35
    L55:
        zzgbc r24 = zzgbc.zzk(r4.zzr());
        int r25 = 0;
    L57:
        if (r25 >= r24.size()) goto L59;
        int r26 = ((Integer) r24.get(r25)).intValue();
        int r27 = r15[r26] + 1;
        r15[r26] = r27;
        r16[r26] = r3[r26][r27];
        zzg(r0, r16);
        r25 = r25 + 1;
        goto L57
    L59:
        int r28 = 0;
    L60:
        if (r28 >= 2) goto L65;
        if (r0.get(r28) == null) goto L64;
        long r29 = r16[r28];
        r16[r28] = r29 + r29;
    L64:
        r28 = r28 + 1;
        goto L60
    L65:
        zzg(r0, r16);
        zzgaz r30 = new zzgaz();
        int r31 = 0;
    L67:
        if (r31 >= r0.size()) goto L74;
        zzgaz r32 = (zzgaz) r0.get(r31);
        if (r32 != null) goto L71;
        zzgbc r33 = zzgbc.zzm();
    L72:
        r30.zzf(r33);
        r31 = r31 + 1;
        goto L67
    L71:
        r33 = r32.zzi();
        goto L72
    L74:
        return r30.zzi();
    }

    private static void zzg(List r7, long[] r8) {
        int r0 = 0;
        long r1 = 0;
        int r3 = 0;
    L4:
        if (r3 >= 2) goto L7;
        r1 = r1 + r8[r3];
        r3 = r3 + 1;
    L7:
        if (r0 >= r7.size()) goto L12;
        zzgaz r4 = (zzgaz) r7.get(r0);
        if (r4 == null) goto L11;
        r4.zzf(new zzxw(r1, r8[r0]));
    L11:
        r0 = r0 + 1;
        goto L7
    }
}
