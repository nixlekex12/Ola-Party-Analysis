package com.google.android.libraries.places.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzkj extends zzjt {
    static final zzjt zza = null;
    final transient Object[] zzb;

    @CheckForNull
    private final transient Object zzc;
    private final transient int zzd;

    static {
        zza = new zzkj(null, new Object[0], 0);
    }

    private zzkj(@CheckForNull Object r1, Object[] r2, int r3) {
        this.zzc = r1;
        this.zzb = r2;
        this.zzd = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v7 */
    static zzkj zzf(int r17, Object[] r18, zzjs r19) {
        int r0 = r17;
        Object[] r1 = r18;
        if (r0 == 0) goto L5;
        zzjr r2 = null;
        ?? r3 = 0;
        zzjr r4 = null;
        zzjr r5 = null;
        if (r0 != 1) goto L10;
        Object r6 = r1[0];
        r6.getClass();
        Object r7 = r1[1];
        r7.getClass();
        zzjf.zza(r6, r7);
        return new zzkj(null, r1, 1);
    L10:
        zziy.zzb(r0, r1.length >> 1, "index");
        char r8 = 2;
        int r9 = Math.max(r0, 2);
        int r10 = 1073741824;
        if (r9 >= 751619276) goto L16;
        int r11 = Integer.highestOneBit(r9 - 1);
        r10 = r11 + r11;
    L14:
        if ((((double) r10) * 0.7d) >= r9) goto L20;
        r10 = r10 + r10;
    L20:
        if (r0 != 1) goto L22;
        Object r12 = r1[0];
        r12.getClass();
        Object r13 = r1[1];
        r13.getClass();
        zzjf.zza(r12, r13);
    L80:
        boolean r14 = r3 instanceof Object[];
        ?? r15 = r3;
        if (r14 == false) goto L84;
        Object[] r16 = (Object[]) r3;
        r19.zzc = (zzjr) r16[r8];
        Object r20 = r16[0];
        int r21 = ((Integer) r16[1]).intValue();
        r1 = Arrays.copyOf(r1, r21 + r21);
        r15 = r20;
        r0 = r21;
    L84:
        return new zzkj(r15, r1, r0);
    L22:
        int r22 = r10 - 1;
        byte r110 = -1;
        if (r10 > 128) goto L44;
        byte[] r23 = new byte[r10];
        Arrays.fill(r23, (byte) -1);
        int r24 = 0;
        int r111 = 0;
    L25:
        if (r24 >= r0) goto L38;
        int r112 = r111 + r111;
        int r113 = r24 + r24;
        Object r114 = r1[r113];
        r114.getClass();
        Object r115 = r1[r113 ^ 1];
        r115.getClass();
        zzjf.zza(r114, r115);
        int r116 = zzjm.zza(r114.hashCode());
    L27:
        int r117 = r116 & r22;
        int r118 = r23[r117] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r118 == 255) goto L29;
        if (r114.equals(r1[r118 == true ? 1 : 0]) == true) goto L35;
        r116 = r117 + 1;
        goto L27
    L35:
        int r25 = ~r118;
        Object r119 = r1[r25 == true ? 1 : 0];
        r119.getClass();
        zzjr r26 = new zzjr(r114, r115, r119);
        r1[r25 == true ? 1 : 0] = r115;
        r4 = r26;
    L36:
        r24 = r24 + 1;
        goto L25
    L29:
        r23[r117] = (byte) r112;
        if (r111 >= r24) goto L32;
        r1[r112] = r114;
        r1[r112 ^ 1] = r115;
    L32:
        r111 = r111 + 1;
        goto L36
    L38:
        if (r111 != r0) goto L40;
        ?? r27 = r23;
    L42:
        r8 = 2;
        r3 = r27;
        goto L80
    L40:
        short[] r28 = {r23, Integer.valueOf(r111), r4};
    L41:
        r27 = r28;
        goto L42
    L44:
        if (r10 > 32768) goto L62;
        r28 = new short[r10];
        Arrays.fill(r28, -1);
        int r29 = 0;
        int r30 = 0;
    L46:
        if (r29 >= r0) goto L59;
        int r120 = r30 + r30;
        int r121 = r29 + r29;
        Object r122 = r1[r121];
        r122.getClass();
        Object r123 = r1[r121 ^ 1];
        r123.getClass();
        zzjf.zza(r122, r123);
        int r124 = zzjm.zza(r122.hashCode());
    L48:
        int r125 = r124 & r22;
        char r126 = (char) r28[r125];
        if (r126 == 65535) goto L50;
        if (r122.equals(r1[r126]) == true) goto L56;
        r124 = r125 + 1;
        goto L48
    L56:
        int r31 = r126 ^ 1;
        Object r127 = r1[r31 == true ? 1 : 0];
        r127.getClass();
        zzjr r128 = new zzjr(r122, r123, r127);
        r1[r31 == true ? 1 : 0] = r123;
        r5 = r128;
    L57:
        r29 = r29 + 1;
        goto L46
    L50:
        r28[r125] = (short) r120;
        if (r30 >= r29) goto L53;
        r1[r120] = r122;
        r1[r120 ^ 1] = r123;
    L53:
        r30 = r30 + 1;
        goto L57
    L59:
        if (r30 == r0) goto L41;
        r8 = 2;
        ?? r32 = {r28, Integer.valueOf(r30), r5};
    L79:
        r3 = r32;
        goto L80
    L62:
        r28 = new int[r10];
        Arrays.fill(r28, -1);
        int r33 = 0;
        int r34 = 0;
    L63:
        if (r33 >= r0) goto L76;
        int r129 = r34 + r34;
        int r130 = r33 + r33;
        Object r131 = r1[r130];
        r131.getClass();
        Object r132 = r1[r130 ^ 1];
        r132.getClass();
        zzjf.zza(r131, r132);
        int r133 = zzjm.zza(r131.hashCode());
    L65:
        int r134 = r133 & r22;
        ?? r135 = r28[r134];
        if (r135 == r110) goto L67;
        if (r131.equals(r1[r135]) == true) goto L73;
        r133 = r134 + 1;
        r110 = -1;
        goto L65
    L73:
        int r35 = r135 ^ 1;
        Object r136 = r1[r35 == true ? 1 : 0];
        r136.getClass();
        zzjr r137 = new zzjr(r131, r132, r136);
        r1[r35 == true ? 1 : 0] = r132;
        r2 = r137;
    L74:
        r33 = r33 + 1;
        r110 = -1;
        goto L63
    L67:
        r28[r134] = r129;
        if (r34 >= r33) goto L70;
        r1[r129] = r131;
        r1[r129 ^ 1] = r132;
    L70:
        r34 = r34 + 1;
        goto L74
    L76:
        if (r34 == r0) goto L41;
        r8 = 2;
        r32 = new Object[]{r28, Integer.valueOf(r34), r2};
        goto L79
    L16:
        if (r9 >= 1073741824) goto L18;
        boolean r36 = true;
    L19:
        zziy.zze(r36, "collection too large");
        goto L20
    L18:
        r36 = false;
        goto L19
    L5:
        return (zzkj) zza;
    }

    @Override // com.google.android.libraries.places.internal.zzjt, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object r10) {
        Object r0 = this.zzc;
        Object[] r1 = this.zzb;
        int r2 = this.zzd;
        if (r10 != null) goto L6;
    L4:
        Object r11 = null;
    L39:
        if (r11 != null) goto L41;
        return null;
    L41:
        return r11;
    L6:
        if (r2 != 1) goto L10;
        Object r3 = r1[0];
        r3.getClass();
        if (r3.equals(r10) == false) goto L4;
        r11 = r1[1];
        r11.getClass();
        goto L39
    L10:
        if (r0 == null) goto L4;
        if ((r0 instanceof byte[]) == false) goto L23;
        byte[] r4 = (byte[]) r0;
        int r6 = r4.length - 1;
        int r5 = zzjm.zza(r10.hashCode());
    L15:
        int r7 = r5 & r6;
        int r8 = r4[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r8 == 255) goto L4;
        if (r10.equals(r1[r8]) == true) goto L20;
        r5 = r7 + 1;
        goto L15
    L20:
        r11 = r1[r8 ^ 1];
        goto L39
    L23:
        if ((r0 instanceof short[]) == false) goto L32;
        short[] r9 = (short[]) r0;
        int r12 = r9.length - 1;
        int r13 = zzjm.zza(r10.hashCode());
    L25:
        int r14 = r13 & r12;
        char r15 = (char) r9[r14];
        if (r15 == 65535) goto L4;
        if (r10.equals(r1[r15]) == true) goto L30;
        r13 = r14 + 1;
        goto L25
    L30:
        r11 = r1[r15 ^ 1];
        goto L39
    L32:
        int[] r16 = (int[]) r0;
        int r17 = r16.length - 1;
        int r18 = zzjm.zza(r10.hashCode());
    L33:
        int r19 = r18 & r17;
        int r20 = r16[r19];
        if (r20 == (-1)) goto L4;
        if (r10.equals(r1[r20]) == true) goto L38;
        r18 = r19 + 1;
        goto L33
    L38:
        r11 = r1[r20 ^ 1];
        goto L39
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzjt
    final zzjn zza() {
        return new zzki(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.libraries.places.internal.zzjt
    final zzju zzc() {
        return new zzkg(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.libraries.places.internal.zzjt
    final zzju zzd() {
        return new zzkh(this, new zzki(this.zzb, 0, this.zzd));
    }
}
