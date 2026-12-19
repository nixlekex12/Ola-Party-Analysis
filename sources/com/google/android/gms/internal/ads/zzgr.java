package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgr {
    public static final byte[] zza = null;
    public static final float[] zzb = null;
    private static final Object zzc = null;
    private static int[] zzd;

    static {
        zza = new byte[]{0, 0, 0, 1};
        zzb = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
        zzc = new Object();
        zzd = new int[10];
    }

    public static int zza(byte[] r8, int r9, int r10, boolean[] r11) {
        int r0 = r10 - r9;
        boolean r1 = false;
        if (r0 < 0) goto L5;
        boolean r3 = true;
    L6:
        zzeq.zzf(r3);
        if (r0 != 0) goto L10;
        return r10;
    L10:
        if (r11[0] == false) goto L13;
        zzf(r11);
        return r9 - 3;
    L13:
        if (r0 <= 1) goto L22;
        if (r11[1] == false) goto L22;
        if (r8[r9] != 1) goto L22;
        zzf(r11);
        return r9 - 2;
    L22:
        if (r0 > 2) goto L24;
    L32:
        int r4 = r10 - 1;
        int r12 = r9 + 2;
    L33:
        if (r12 >= r4) goto L46;
        byte r5 = r8[r12];
        if ((r5 & 254) != 0) goto L45;
        int r6 = r12 - 2;
        if (r8[r6] == 0) goto L39;
    L44:
        r12 = r6;
        goto L45
    L39:
        if (r8[r12 - 1] != 0) goto L44;
        if (r5 != 1) goto L44;
        zzf(r11);
        return r6;
    L45:
        r12 = r12 + 3;
        goto L33
    L46:
        if (r0 > 2) goto L48;
        if (r0 != 2) goto L64;
        if (r11[2] == true) goto L59;
    L54:
        boolean r13 = false;
    L68:
        r11[0] = r13;
        if (r0 <= 1) goto L76;
        if (r8[r10 - 2] == 0) goto L73;
    L80:
        boolean r14 = false;
    L81:
        r11[1] = r14;
        if (r8[r4] != 0) goto L84;
        r1 = true;
    L84:
        r11[2] = r1;
        return r10;
    L73:
        if (r8[r4] != 0) goto L80;
    L79:
        r14 = true;
        goto L81
    L76:
        if (r11[2] == false) goto L80;
        if (r8[r4] != 0) goto L80;
    L59:
        if (r8[r10 - 2] != 0) goto L54;
        if (r8[r4] != 1) goto L54;
    L67:
        r13 = true;
        goto L68
    L64:
        if (r11[1] == false) goto L54;
        if (r8[r4] != 1) goto L54;
    L48:
        if (r8[r10 - 3] != 0) goto L54;
        if (r8[r10 - 2] != 0) goto L54;
        if (r8[r4] != 1) goto L54;
    L24:
        if (r11[2] == false) goto L32;
        if (r8[r9] != 0) goto L32;
        if (r8[r9 + 1] != 1) goto L32;
        zzf(r11);
        return r9 - 1;
    L5:
        r3 = false;
        goto L6
    }

    public static int zzb(byte[] r8, int r9) {
        Object r0 = zzc;
        monitor-enter(r0);
        int r2 = 0;
        int r3 = 0;
    L5:
        if (r2 >= r9) goto L6;
    L32:
    L22:
        th = move-exception;
        throw th;
    L13:
        if (r2 >= (r9 - 2)) goto L24;
        int r5 = r2 + 1;     // Catch: Throwable -> L22
        if (r8[r2] != 0) goto L21;
        if (r8[r5] != 0) goto L21;
        if (r8[r2 + 2] != 3) goto L21;
    L25:
        if (r2 >= r9) goto L5;
        int[] r4 = zzd;     // Catch: Throwable -> L22
        int r6 = r4.length;     // Catch: Throwable -> L22
        if (r6 > r3) goto L29;
        zzd = Arrays.copyOf(r4, r6 + r6);     // Catch: Throwable -> L22
    L29:
        zzd[r3] = r2;     // Catch: Throwable -> L22
        r2 = r2 + 3;     // Catch: Throwable -> L22
        r3 = r3 + 1;     // Catch: Throwable -> L22
    L21:
        r2 = r5;
        goto L32
    L24:
        r2 = r9;
        goto L25
    L6:
        int r10 = r9 - r3;
        int r7 = 0;
        int r11 = 0;
        int r12 = 0;
    L7:
        if (r7 >= r3) goto L9;
        int r13 = zzd[r7] - r11;     // Catch: Throwable -> L22
        System.arraycopy(r8, r11, r8, r12, r13);     // Catch: Throwable -> L22
        int r14 = r12 + r13;     // Catch: Throwable -> L22
        int r15 = r14 + 1;     // Catch: Throwable -> L22
        r8[r14] = 0;     // Catch: Throwable -> L22
        r12 = r15 + 1;     // Catch: Throwable -> L22
        r8[r15] = 0;     // Catch: Throwable -> L22
        r11 = r11 + (r13 + 3);     // Catch: Throwable -> L22
        r7 = r7 + 1;     // Catch: Throwable -> L22
        goto L7
    L9:
        System.arraycopy(r8, r11, r8, r12, r10 - r12);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        return r10;
    }

    public static zzgo zzc(byte[] r35, int r36, int r37) {
        zzgs r0 = new zzgs(r35, r36, r37);
        int r1 = 4;
        r0.zze(4);
        int r3 = r0.zza(3);
        r0.zzd();
        int r6 = r0.zza(2);
        boolean r7 = r0.zzf();
        int r8 = r0.zza(5);
        int r10 = 0;
        int r11 = 0;
    L4:
        if (r11 >= 32) goto L9;
        if (r0.zzf() == false) goto L8;
        r10 = r10 | (1 << r11);
    L8:
        r11 = r11 + 1;
        goto L4
    L9:
        int r12 = 6;
        int[] r14 = new int[6];
        int r13 = 0;
    L11:
        if (r13 >= 6) goto L13;
        r14[r13] = r0.zza(8);
        r13 = r13 + 1;
        goto L11
    L13:
        int r16 = r0.zza(8);
        int r5 = 0;
        int r15 = 0;
    L14:
        if (r15 >= r3) goto L22;
        if (r0.zzf() == false) goto L19;
        r5 = r5 + 89;
    L19:
        if (r0.zzf() == false) goto L21;
        r5 = r5 + 8;
    L21:
        r15 = r15 + 1;
        goto L14
    L22:
        r0.zze(r5);
        if (r3 <= 0) goto L25;
        int r9 = 8 - r3;
        r0.zze(r9 + r9);
    L25:
        int r17 = r0.zzc();
        int r18 = r0.zzc();
        if (r18 != 3) goto L28;
        r0.zzd();
        r18 = 3;
    L28:
        int r19 = r0.zzc();
        int r110 = r0.zzc();
        if (r0.zzf() == false) goto L40;
        int r111 = r0.zzc();
        int r20 = r0.zzc();
        int r21 = r0.zzc();
        int r22 = r0.zzc();
        if (r18 == 1) goto L35;
        if (r18 != 2) goto L34;
        r18 = 2;
        goto L35
    L34:
        int r23 = 1;
    L36:
        if (r18 != 1) goto L38;
        int r24 = 2;
    L39:
        r19 = r19 - (r23 * (r111 + r20));
        r110 = r110 - (r24 * (r21 + r22));
        goto L40
    L38:
        r24 = 1;
    L35:
        r23 = 2;
    L40:
        int r34 = r19;
        int r112 = r18;
        int r25 = r110;
        int r113 = r0.zzc();
        int r26 = r0.zzc();
        int r27 = r0.zzc();
        if (true == r0.zzf()) goto L43;
        int r28 = r3;
    L44:
        r0.zzc();
        r0.zzc();
        r0.zzc();
        if (r28 > r3) goto L47;
        r28 = r28 + 1;
        goto L44
    L47:
        r0.zzc();
        r0.zzc();
        r0.zzc();
        if (r0.zzf() == true) goto L50;
    L69:
        r0.zze(2);
        if (r0.zzf() == false) goto L72;
        r0.zze(8);
        r0.zzc();
        r0.zzc();
        r0.zzd();
    L72:
        int r2 = r0.zzc();
        int r4 = 0;
        int[] r29 = new int[0];
        int[] r114 = new int[0];
        int r210 = -1;
        int r30 = -1;
        int r115 = -1;
    L73:
        if (r4 >= r2) goto L140;
        if (r4 != 0) goto L76;
    L126:
        int r31 = r0.zzc();
        int r32 = r0.zzc();
        int[] r33 = new int[r31];
        int r38 = 0;
    L127:
        if (r38 >= r31) goto L132;
        if (r38 <= 0) goto L130;
        int r116 = r33[r38 - 1];
    L131:
        r33[r38] = r116 - (r0.zzc() + 1);
        r0.zzd();
        r38 = r38 + 1;
        goto L127
    L130:
        r116 = 0;
        goto L131
    L132:
        int[] r39 = new int[r32];
        int r117 = 0;
    L133:
        if (r117 >= r32) goto L138;
        if (r117 <= 0) goto L136;
        int r118 = r39[r117 - 1];
    L137:
        r39[r117] = r118 + (r0.zzc() + 1);
        r0.zzd();
        r117 = r117 + 1;
        goto L133
    L136:
        r118 = 0;
        goto L137
    L138:
        r115 = r32;
        r114 = r39;
        r30 = r31;
        r29 = r33;
    L139:
        r4 = r4 + 1;
        r112 = r112;
        r10 = r10;
        r2 = r2;
        r14 = r14;
        goto L73
    L76:
        if (r0.zzf() == false) goto L126;
        int r40 = r30 + r115;
        boolean r211 = r0.zzf();
        int r212 = r0.zzc() + 1;
        int r213 = 1 - ((r211 ? 1 : 0) + (r211 ? 1 : 0));
        int r119 = r40 + 1;
        boolean[] r41 = new boolean[r119];
        int r120 = 0;
    L78:
        if (r120 > r40) goto L84;
        if (r0.zzf() == true) goto L82;
        r41[r120] = r0.zzf();
    L83:
        r120 = r120 + 1;
        goto L78
    L82:
        r41[r120] = true;
        goto L83
    L84:
        int r310 = r115 - 1;
        int[] r121 = new int[r119];
        int[] r122 = new int[r119];
        int r311 = 0;
    L85:
        int r312 = r213 * r212;
        if (r310 < 0) goto L93;
        int r313 = r114[r310] + r312;
        if (r313 >= 0) goto L92;
        if (r41[r30 + r310] == false) goto L92;
        r121[r311] = r313;
        r311 = r311 + 1;
    L92:
        r310 = r310 - 1;
        goto L85
    L93:
        if (r312 < 0) goto L95;
    L97:
        int r123 = r311;
        int r124 = 0;
    L98:
        if (r124 >= r30) goto L105;
        int r314 = r29[r124] + r312;
        if (r314 >= 0) goto L104;
        if (r41[r124] == false) goto L104;
        r121[r123] = r314;
        r123 = r123 + 1;
    L104:
        r124 = r124 + 1;
        goto L98
    L105:
        int[] r125 = Arrays.copyOf(r121, r123);
        int r126 = r30 - 1;
        int r315 = 0;
    L106:
        if (r126 < 0) goto L113;
        int r316 = r29[r126] + r312;
        if (r316 <= 0) goto L112;
        if (r41[r126] == false) goto L112;
        r122[r315] = r316;
        r315 = r315 + 1;
    L112:
        r126 = r126 - 1;
        goto L106
    L113:
        if (r312 > 0) goto L115;
    L117:
        int r42 = r315;
        int r43 = 0;
    L118:
        if (r43 >= r115) goto L125;
        int r127 = r114[r43] + r312;
        if (r127 <= 0) goto L124;
        if (r41[r30 + r43] == false) goto L124;
        r122[r42] = r127;
        r42 = r42 + 1;
    L124:
        r43 = r43 + 1;
        goto L118
    L125:
        r114 = Arrays.copyOf(r122, r42);
        r115 = r42;
        r29 = r125;
        r30 = r123;
        goto L139
    L115:
        if (r41[r40] == false) goto L117;
        r122[r315] = r312;
        r315 = r315 + 1;
        goto L117
    L95:
        if (r41[r40] == false) goto L97;
        r121[r311] = r312;
        r311 = r311 + 1;
        goto L97
    L140:
        int r214 = r10;
        int r215 = r112;
        int[] r216 = r14;
        if (r0.zzf() == false) goto L145;
        int r44 = r0.zzc();
        int r45 = 0;
    L143:
        if (r45 >= r44) goto L145;
        r0.zze(r27 + 5);
        r45 = r45 + 1;
    L145:
        r0.zze(2);
        float r46 = 1.0f;
        if (r0.zzf() == true) goto L148;
        int r47 = r25;
        int r48 = -1;
        int r217 = -1;
    L181:
        return new zzgo(r6, r7, r8, r214, r215, r113, r26, r216, r16, r17, r34, r47, r46, r48, r210, r217);
    L148:
        if (r0.zzf() == false) goto L160;
        int r49 = r0.zza(8);
        if (r49 != 255) goto L156;
        int r50 = r0.zza(16);
        int r51 = r0.zza(16);
        if (r50 == 0) goto L160;
        if (r51 == 0) goto L160;
        r46 = r50 / r51;
        goto L160
    L156:
        if (r49 >= 17) goto L158;
        r46 = zzb[r49];
        goto L160
    L158:
        zzfk.zzf("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + r49);
    L160:
        if (r0.zzf() == false) goto L163;
        r0.zzd();
    L163:
        if (r0.zzf() == false) goto L171;
        r0.zze(3);
        int r52 = 1;
        if (true == r0.zzf()) goto L168;
        r52 = 2;
    L168:
        if (r0.zzf() == false) goto L170;
        int r53 = r0.zza(8);
        int r54 = r0.zza(8);
        r0.zze(8);
        int r218 = zzt.zza(r53);
        int r55 = zzt.zzb(r54);
        r48 = r218;
        r210 = r52;
    L173:
        if (r0.zzf() == false) goto L175;
        r0.zzc();
        r0.zzc();
    L175:
        r0.zzd();
        if (r0.zzf() == false) goto L178;
        r25 = r25 + r25;
    L178:
        r217 = r55;
        r47 = r25;
        goto L181
    L170:
        r210 = r52;
    L171:
        r48 = -1;
        r55 = -1;
        goto L173
    L50:
        if (r0.zzf() == false) goto L69;
        int r56 = 0;
    L52:
        if (r56 >= r1) goto L69;
        int r57 = 0;
    L54:
        if (r57 >= r12) goto L68;
        if (r0.zzf() == true) goto L58;
        r0.zzc();
    L64:
        if (r56 != 3) goto L66;
        int r58 = 3;
    L67:
        r57 = r57 + r58;
        r12 = 6;
        goto L54
    L66:
        r58 = 1;
        goto L67
    L58:
        int r59 = Math.min(64, 1 << ((r56 + r56) + 4));
        if (r56 <= 1) goto L61;
        r0.zzb();
    L61:
        int r128 = 0;
    L62:
        if (r128 >= r59) goto L64;
        r0.zzb();
        r128 = r128 + 1;
        goto L62
    L68:
        r56 = r56 + 1;
        r1 = 4;
        r12 = 6;
        goto L52
    L43:
        r28 = 0;
        goto L44
    }

    public static zzgp zzd(byte[] r1, int r2, int r3) {
        zzgs r4 = new zzgs(r1, 4, r3);
        int r5 = r4.zzc();
        int r6 = r4.zzc();
        r4.zzd();
        return new zzgp(r5, r6, r4.zzf());
    }

    public static zzgq zze(byte[] r26, int r27, int r28) {
        zzgs r0 = new zzgs(r26, r27, r28);
        int r2 = r0.zza(8);
        int r5 = r0.zza(8);
        int r6 = r0.zza(8);
        int r7 = r0.zzc();
        int r10 = 1;
        if (r2 != 100) goto L5;
    L23:
        int r3 = r0.zzc();
        if (r3 != 3) goto L26;
        boolean r11 = r0.zzf();
        int r12 = 3;
    L27:
        int r13 = r0.zzc();
        int r14 = r0.zzc();
        r0.zzd();
        if (r0.zzf() == false) goto L48;
        if (r12 == 3) goto L31;
        int r15 = 8;
    L32:
        int r16 = 0;
    L33:
        if (r16 >= r15) goto L48;
        if (r0.zzf() == false) goto L47;
        if (r16 >= 6) goto L39;
        int r9 = 16;
    L40:
        int r1 = 0;
        int r17 = 8;
        int r18 = 8;
    L41:
        if (r1 >= r9) goto L47;
        if (r17 == 0) goto L44;
        r17 = ((r18 + r0.zzb()) + 256) % 256;
    L44:
        if (r17 == 0) goto L46;
        r18 = r17;
    L46:
        r1 = r1 + 1;
        goto L41
    L39:
        r9 = 64;
    L47:
        r16 = r16 + 1;
        goto L33
    L31:
        r15 = 12;
    L48:
        int r19 = r13;
        int r110 = r14;
        boolean r111 = r11;
    L49:
        int r112 = r0.zzc() + 4;
        int r4 = r0.zzc();
        if (r4 != 0) goto L53;
        int r113 = r0.zzc() + 4;
    L52:
        boolean r114 = false;
    L60:
        int r8 = r0.zzc();
        r0.zzd();
        int r20 = r0.zzc() + 1;
        int r21 = r0.zzc() + 1;
        boolean r22 = r0.zzf();
        int r23 = 2 - (r22 ? 1 : 0);
        if (r22 == true) goto L63;
        r0.zzd();
    L63:
        r0.zzd();
        int r24 = r20 * 16;
        int r25 = (r21 * r23) * 16;
        int r29 = 2;
        if (r0.zzf() == false) goto L77;
        int r115 = r0.zzc();
        int r210 = r0.zzc();
        int r211 = r0.zzc();
        int r212 = r0.zzc();
        if (r3 != 0) goto L69;
    L76:
        r24 = r24 - ((r115 + r210) * r10);
        r25 = r25 - ((r211 + r212) * r23);
        goto L77
    L69:
        if (r3 != 3) goto L71;
        int r116 = 1;
        int r213 = 1;
    L72:
        if (r3 != r116) goto L74;
        int r117 = 2;
    L75:
        r23 = r23 * r117;
        r10 = r213;
        goto L76
    L74:
        r117 = 1;
        goto L75
    L71:
        r116 = 1;
        r213 = 2;
    L77:
        int r30 = r24;
        int r118 = r25;
        if (r0.zzf() == true) goto L80;
        int r31 = -1;
        float r119 = 1.0f;
    L107:
        r29 = -1;
    L108:
        int r214 = -1;
    L110:
        return new zzgq(r2, r5, r6, r7, r8, r30, r118, r119, r19, r110, r111, r22, r112, r4, r113, r114, r31, r29, r214);
    L80:
        if (r0.zzf() == false) goto L91;
        int r120 = r0.zza(8);
        if (r120 != 255) goto L88;
        int r121 = r0.zza(16);
        int r32 = r0.zza(16);
        if (r121 == 0) goto L91;
        if (r32 == 0) goto L91;
        float r33 = r121 / r32;
    L93:
        if (r0.zzf() == false) goto L96;
        r0.zzd();
    L96:
        if (r0.zzf() == false) goto L105;
        r0.zze(3);
        if (true != r0.zzf()) goto L102;
        r29 = 1;
    L102:
        if (r0.zzf() == false) goto L104;
        int r34 = r0.zza(8);
        int r122 = r0.zza(8);
        r0.zze(8);
        r31 = zzt.zza(r34);
        r214 = zzt.zzb(r122);
        r119 = r33;
        goto L110
    L104:
        r119 = r33;
        r31 = -1;
        goto L108
    L105:
        r119 = r33;
        r31 = -1;
        goto L107
    L88:
        if (r120 >= 17) goto L90;
        r33 = zzb[r120];
        goto L93
    L90:
        zzfk.zzf("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + r120);
    L91:
        r33 = 1.0f;
        goto L93
    L53:
        if (r4 != 1) goto L59;
        boolean r35 = r0.zzf();
        r0.zzb();
        r0.zzb();
        long r36 = r0.zzc();
        r5 = r5;
        int r123 = 0;
    L56:
        if (r123 >= r36) goto L58;
        r0.zzc();
        r123 = r123 + 1;
        goto L56
    L58:
        r114 = r35;
        r4 = 1;
        r113 = 0;
        goto L60
    L59:
        r113 = 0;
        goto L52
    L26:
        r12 = r3;
        r11 = false;
        goto L27
    L5:
        if (r2 == 110) goto L23;
        if (r2 == 122) goto L23;
        if (r2 == 244) goto L23;
        if (r2 == 44) goto L23;
        if (r2 == 83) goto L23;
        if (r2 == 86) goto L23;
        if (r2 == 118) goto L23;
        if (r2 == 128) goto L23;
        if (r2 != 138) goto L22;
        r2 = 138;
        goto L23
    L22:
        r3 = 1;
        r19 = 0;
        r110 = 0;
        r111 = false;
        goto L49
    }

    public static void zzf(boolean[] r2) {
        r2[0] = false;
        r2[1] = false;
        r2[2] = false;
    }
}
