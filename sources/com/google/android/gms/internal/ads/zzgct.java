package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgct extends zzgbf {
    static final zzgbf zza = null;
    final transient Object[] zzb;

    @CheckForNull
    private final transient Object zzc;
    private final transient int zzd;

    static {
        zza = new zzgct(null, new Object[0], 0);
    }

    private zzgct(@CheckForNull Object r1, Object[] r2, int r3) {
        this.zzc = r1;
        this.zzb = r2;
        this.zzd = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v7 */
    static zzgct zzj(int r16, Object[] r17, zzgbe r18) {
        int r0 = r16;
        Object[] r1 = r17;
        if (r0 == 0) goto L5;
        zzgbd r3 = null;
        ?? r4 = 0;
        zzgbd r5 = null;
        zzgbd r6 = null;
        int r7 = 1;
        if (r0 != 1) goto L10;
        Object r2 = r1[0];
        Objects.requireNonNull(r2);
        Object r8 = r1[1];
        Objects.requireNonNull(r8);
        zzfzz.zzb(r2, r8);
        return new zzgct(null, r1, 1);
    L10:
        zzfyg.zzb(r0, r1.length >> 1, "index");
        int r9 = zzgbh.zzh(r16);
        if (r0 != 1) goto L14;
        Object r10 = r1[0];
        Objects.requireNonNull(r10);
        Object r11 = r1[1];
        Objects.requireNonNull(r11);
        zzfzz.zzb(r10, r11);
        r0 = 1;
    L13:
        char r12 = 2;
        char r13 = 1;
        ?? r14 = r4;
    L71:
        boolean r15 = r14 instanceof Object[];
        ?? r19 = r14;
        if (r15 == false) goto L79;
        Object[] r20 = (Object[]) r14;
        zzgbd r21 = (zzgbd) r20[r12];
        if (r18 == null) goto L77;
        r18.zzc = r21;
        Object r22 = r20[0];
        int r23 = ((Integer) r20[r13]).intValue();
        r1 = Arrays.copyOf(r1, r23 + r23);
        r19 = r22;
        r0 = r23;
        goto L79
    L77:
        throw r21.zza();
    L79:
        return new zzgct(r19, r1, r0);
    L14:
        int r24 = r9 - 1;
        byte r110 = -1;
        if (r9 > 128) goto L35;
        byte[] r25 = new byte[r9];
        Arrays.fill(r25, (byte) -1);
        int r26 = 0;
        int r111 = 0;
    L17:
        if (r26 >= r0) goto L30;
        int r112 = r111 + r111;
        int r113 = r26 + r26;
        Object r114 = r1[r113];
        Objects.requireNonNull(r114);
        Object r115 = r1[r113 ^ r7];
        Objects.requireNonNull(r115);
        zzfzz.zzb(r114, r115);
        int r116 = zzgau.zza(r114.hashCode());
    L19:
        int r117 = r116 & r24;
        int r27 = r25[r117] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r27 == 255) goto L21;
        if (r114.equals(r1[r27 == true ? 1 : 0]) == true) goto L27;
        r116 = r117 + 1;
        goto L19
    L27:
        int r28 = ~r27;
        Object r29 = r1[r28 == true ? 1 : 0];
        Objects.requireNonNull(r29);
        zzgbd r30 = new zzgbd(r114, r115, r29);
        r1[r28 == true ? 1 : 0] = r115;
        r5 = r30;
    L28:
        r26 = r26 + 1;
        r7 = 1;
        goto L17
    L21:
        r25[r117] = (byte) r112;
        if (r111 >= r26) goto L24;
        r1[r112] = r114;
        r1[r112 ^ 1] = r115;
    L24:
        r111 = r111 + 1;
        goto L28
    L30:
        if (r111 != r0) goto L32;
        r4 = r25;
        goto L13
    L32:
        short[] r31 = {r25, Integer.valueOf(r111), r5};
    L33:
        r4 = r31;
        goto L13
    L35:
        if (r9 > 32768) goto L53;
        r31 = new short[r9];
        Arrays.fill(r31, -1);
        int r32 = 0;
        int r33 = 0;
    L37:
        if (r32 >= r0) goto L50;
        int r34 = r33 + r33;
        int r118 = r32 + r32;
        Object r119 = r1[r118];
        Objects.requireNonNull(r119);
        Object r120 = r1[r118 ^ 1];
        Objects.requireNonNull(r120);
        zzfzz.zzb(r119, r120);
        int r121 = zzgau.zza(r119.hashCode());
    L39:
        int r122 = r121 & r24;
        char r123 = (char) r31[r122];
        if (r123 == 65535) goto L41;
        if (r119.equals(r1[r123]) == true) goto L47;
        r121 = r122 + 1;
        goto L39
    L47:
        int r35 = r123 ^ 1;
        Object r124 = r1[r35 == true ? 1 : 0];
        Objects.requireNonNull(r124);
        zzgbd r36 = new zzgbd(r119, r120, r124);
        r1[r35 == true ? 1 : 0] = r120;
        r6 = r36;
    L48:
        r32 = r32 + 1;
        goto L37
    L41:
        r31[r122] = (short) r34;
        if (r33 >= r32) goto L44;
        r1[r34] = r119;
        r1[r34 ^ 1] = r120;
    L44:
        r33 = r33 + 1;
        goto L48
    L50:
        if (r33 == r0) goto L33;
        Integer r37 = Integer.valueOf(r33);
        r13 = 1;
        r12 = 2;
        ?? r38 = {r31, r37, r6};
    L70:
        r14 = r38;
        goto L71
    L53:
        int r39 = 1;
        r31 = new int[r9];
        Arrays.fill(r31, -1);
        int r40 = 0;
        int r41 = 0;
    L54:
        if (r40 >= r0) goto L67;
        int r125 = r41 + r41;
        int r126 = r40 + r40;
        Object r127 = r1[r126];
        Objects.requireNonNull(r127);
        Object r42 = r1[r126 ^ r39];
        Objects.requireNonNull(r42);
        zzfzz.zzb(r127, r42);
        int r128 = zzgau.zza(r127.hashCode());
    L56:
        int r129 = r128 & r24;
        ?? r130 = r31[r129];
        if (r130 == r110) goto L58;
        if (r127.equals(r1[r130]) == true) goto L64;
        r128 = r129 + 1;
        r110 = -1;
        goto L56
    L64:
        int r43 = r130 ^ 1;
        Object r131 = r1[r43 == true ? 1 : 0];
        Objects.requireNonNull(r131);
        zzgbd r132 = new zzgbd(r127, r42, r131);
        r1[r43 == true ? 1 : 0] = r42;
        r3 = r132;
    L65:
        r40 = r40 + 1;
        r39 = 1;
        r110 = -1;
        goto L54
    L58:
        r31[r129] = r125;
        if (r41 >= r40) goto L61;
        r1[r125] = r127;
        r1[r125 ^ 1] = r42;
    L61:
        r41 = r41 + 1;
        goto L65
    L67:
        if (r41 == r0) goto L33;
        r13 = 1;
        r12 = 2;
        r38 = new Object[]{r31, Integer.valueOf(r41), r3};
        goto L70
    L5:
        return (zzgct) zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgbf, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object r10) {
        if (r10 != null) goto L5;
    L4:
        Object r11 = null;
    L40:
        if (r11 != null) goto L42;
        return null;
    L42:
        return r11;
    L5:
        int r1 = this.zzd;
        Object[] r2 = this.zzb;
        if (r1 != 1) goto L10;
        Object r3 = r2[0];
        Objects.requireNonNull(r3);
        if (r3.equals(r10) == false) goto L4;
        r11 = r2[1];
        Objects.requireNonNull(r11);
        goto L40
    L10:
        Object r4 = this.zzc;
        if (r4 == null) goto L4;
        if ((r4 instanceof byte[]) == false) goto L24;
        byte[] r5 = (byte[]) r4;
        int r6 = r5.length - 1;
        int r7 = zzgau.zza(r10.hashCode());
    L16:
        int r8 = r7 & r6;
        int r9 = r5[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r9 == 255) goto L4;
        if (r10.equals(r2[r9]) == true) goto L21;
        r7 = r8 + 1;
        goto L16
    L21:
        r11 = r2[r9 ^ 1];
        goto L40
    L24:
        if ((r4 instanceof short[]) == false) goto L33;
        short[] r12 = (short[]) r4;
        int r13 = r12.length - 1;
        int r14 = zzgau.zza(r10.hashCode());
    L26:
        int r15 = r14 & r13;
        char r16 = (char) r12[r15];
        if (r16 == 65535) goto L4;
        if (r10.equals(r2[r16]) == true) goto L31;
        r14 = r15 + 1;
        goto L26
    L31:
        r11 = r2[r16 ^ 1];
        goto L40
    L33:
        int[] r17 = (int[]) r4;
        int r18 = r17.length - 1;
        int r19 = zzgau.zza(r10.hashCode());
    L34:
        int r20 = r19 & r18;
        int r21 = r17[r20];
        if (r21 == (-1)) goto L4;
        if (r10.equals(r2[r21]) == true) goto L39;
        r19 = r20 + 1;
        goto L34
    L39:
        r11 = r2[r21 ^ 1];
        goto L40
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgbf
    final zzgax zza() {
        int r0 = this.zzd;
        return new zzgcs(this.zzb, 1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzgbf
    final zzgbh zzf() {
        int r0 = this.zzd;
        return new zzgcq(this, this.zzb, 0, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzgbf
    final zzgbh zzg() {
        int r0 = this.zzd;
        return new zzgcr(this, new zzgcs(this.zzb, 0, r0));
    }
}
