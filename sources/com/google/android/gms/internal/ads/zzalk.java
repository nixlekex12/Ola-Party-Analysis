package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
final class zzalk extends zzali {

    @Nullable
    private zzalj zza;
    private int zzb;
    private boolean zzc;

    @Nullable
    private zzaff zzd;

    @Nullable
    private zzafd zze;

    zzalk() {
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final long zza(zzfu r13) {
        int r1 = 0;
        if ((r13.zzM()[0] & 1) != 1) goto L6;
        return -1;
    L6:
        byte r0 = r13.zzM()[0];
        zzalj r3 = this.zza;
        zzeq.zzb(r3);
        if (r3.zzd[(r0 >> 1) & (255 >>> (8 - r3.zze))].zza == true) goto L9;
        int r2 = r3.zza.zze;
    L11:
        if (this.zzc == false) goto L14;
        r1 = (this.zzb + r2) / 4;
    L14:
        if (r13.zzc() >= (r13.zze() + 4)) goto L16;
        byte[] r4 = Arrays.copyOf(r13.zzM(), r13.zze() + 4);
        r13.zzI(r4, r4.length);
    L17:
        long r5 = r1;
        byte[] r6 = r13.zzM();
        r6[r13.zze() - 4] = (byte) (r5 & 255);
        r6[r13.zze() - 3] = (byte) ((r5 >>> 8) & 255);
        r6[r13.zze() - 2] = (byte) ((r5 >>> 16) & 255);
        r6[r13.zze() - 1] = (byte) ((r5 >>> 24) & 255);
        this.zzc = true;
        this.zzb = r2;
        return r5;
    L16:
        r13.zzJ(r13.zze() + 4);
        goto L17
    L9:
        r2 = r3.zza.zzf;
        goto L11
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final void zzb(boolean r1) {
        super.zzb(r1);
        if (r1 == false) goto L5;
        this.zza = null;
        this.zzd = null;
        this.zze = null;
    L5:
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzali
    @EnsuresNonNullIf
    protected final boolean zzc(zzfu r26, long r27, zzalf r29) throws IOException {
        if (this.zza == null) goto L6;
        r29.zza.getClass();
        return false;
    L6:
        zzaff r6 = this.zzd;
        int r5 = 4;
        if (r6 != null) goto L25;
        zzafg.zzd(1, r26, false);
        int r13 = r26.zzj();
        int r14 = r26.zzm();
        int r15 = r26.zzj();
        int r7 = r26.zzi();
        if (r7 > 0) goto L11;
        int r16 = -1;
    L12:
        int r8 = r26.zzi();
        if (r8 > 0) goto L15;
        int r17 = -1;
    L16:
        int r9 = r26.zzi();
        if (r9 > 0) goto L19;
        int r18 = -1;
    L20:
        int r3 = r26.zzm();
        int r10 = (int) Math.pow(2.0d, r3 & 15);
        int r4 = (int) Math.pow(2.0d, (r3 & 240) >> 4);
        if (1 == (r26.zzm() & 1)) goto L23;
        boolean r21 = false;
    L24:
        this.zzd = new zzaff(r13, r14, r15, r16, r17, r18, r10, r4, r21, Arrays.copyOf(r26.zzM(), r26.zze()));
    L28:
        zzalj r11 = null;
    L164:
        this.zza = r11;
        if (r11 != null) goto L168;
        return true;
    L168:
        ArrayList r1 = new ArrayList();
        zzaff r12 = r11.zza;
        r1.add(r12.zzg);
        r1.add(r11.zzc);
        zzcd r19 = zzafg.zzb(zzgbc.zzl(r11.zzb.zzb));
        zzal r20 = new zzal();
        r20.zzX("audio/vorbis");
        r20.zzx(r12.zzd);
        r20.zzS(r12.zzc);
        r20.zzy(r12.zza);
        r20.zzY(r12.zzb);
        r20.zzL(r1);
        r20.zzQ(r19);
        r29.zza = r20.zzad();
        return true;
    L23:
        r21 = true;
        goto L24
    L19:
        r18 = r9;
        goto L20
    L15:
        r17 = r8;
        goto L16
    L11:
        r16 = r7;
        goto L12
    L25:
        zzafd r22 = this.zze;
        if (r22 != null) goto L29;
        this.zze = zzafg.zzc(r26, true, true);
        goto L28
    L29:
        byte[] r23 = new byte[r26.zze()];
        System.arraycopy(r26.zzM(), 0, r23, 0, r26.zze());
        int r110 = r6.zza;
        int r111 = 5;
        zzafg.zzd(5, r26, false);
        int r112 = r26.zzm() + 1;
        zzafc r113 = new zzafc(r26.zzM());
        r113.zzc(r26.zzd() * 8);
        int r2 = 0;
    L30:
        int r24 = 2;
        int r25 = 16;
        if (r2 >= r112) goto L66;
        if (r113.zzb(24) != 5653314) goto L65;
        int r28 = r113.zzb(16);
        int r30 = r113.zzb(24);
        if (r113.zzd() == true) goto L43;
        boolean r114 = r113.zzd();
        int r115 = 0;
    L37:
        if (r115 >= r30) goto L46;
        if (r114 == true) goto L40;
    L41:
        r113.zzc(5);
    L42:
        r115 = r115 + 1;
        goto L37
    L40:
        if (r113.zzd() == false) goto L42;
    L46:
        int r116 = r113.zzb(r5);
        if (r116 > 2) goto L63;
        if (r116 == 1) goto L53;
        if (r116 != 2) goto L61;
    L54:
        r113.zzc(32);
        r113.zzc(32);
        int r117 = r113.zzb(r5) + 1;
        r113.zzc(1);
        if (r24 != 1) goto L59;
        if (r28 == 0) goto L58;
        long r31 = (long) Math.floor(Math.pow(r30, 1.0d / ((double) r28)));
    L60:
        r113.zzc((int) (r31 * ((long) r117)));
        goto L61
    L58:
        r31 = 0;
        goto L60
    L59:
        r31 = ((long) r28) * ((long) r30);
    L61:
        r2 = r2 + 1;
        r6 = r6;
        r5 = 4;
        goto L30
    L53:
        r24 = r116;
        goto L54
    L63:
        throw zzch.zza("lookup type greater than 2 not decodable: " + r116, null);
    L43:
        r113.zzc(5);
        int r118 = 0;
    L44:
        if (r118 >= r30) goto L46;
        r118 = r118 + r113.zzb(zzafg.zza(r30 - r118));
        goto L44
    L65:
        throw zzch.zza("expected code book to start with [0x56, 0x43, 0x42] at " + r113.zza(), null);
    L66:
        zzaff r119 = r6;
        int r32 = 6;
        int r33 = r113.zzb(6) + 1;
        int r34 = 0;
    L67:
        if (r34 >= r33) goto L73;
        if (r113.zzb(16) != 0) goto L72;
        r34 = r34 + 1;
        goto L67
    L72:
        throw zzch.zza("placeholder of time domain transforms not zeroed out", null);
    L73:
        int r35 = 1;
        int r36 = r113.zzb(6) + 1;
        int r37 = 0;
    L74:
        int r120 = 3;
        if (r37 >= r36) goto L107;
        int r121 = r113.zzb(r25);
        if (r121 == 0) goto L103;
        if (r121 != r35) goto L102;
        int r38 = r113.zzb(r111);
        int[] r122 = new int[r38];
        int r123 = 0;
        int r124 = -1;
    L80:
        if (r123 >= r38) goto L85;
        int r39 = r113.zzb(4);
        r122[r123] = r39;
        if (r39 <= r124) goto L84;
        r124 = r39;
    L84:
        r123 = r123 + 1;
        goto L80
    L85:
        int r125 = r124 + 1;
        int[] r40 = new int[r125];
        int r41 = 0;
    L86:
        if (r41 >= r125) goto L95;
        int r210 = 1;
        r40[r41] = r113.zzb(r120) + 1;
        int r126 = r113.zzb(r24);
        int r127 = 8;
        if (r126 <= 0) goto L90;
        r113.zzc(8);
    L90:
        int r211 = r36;
        int r42 = 0;
    L92:
        if (r42 >= (r210 << r126)) goto L94;
        r113.zzc(r127);
        r42 = r42 + 1;
        r127 = 8;
        r210 = 1;
        goto L92
    L94:
        r41 = r41 + 1;
        r36 = r211;
        r24 = 2;
        r120 = 3;
        goto L86
    L95:
        int r212 = r36;
        r113.zzc(2);
        int r43 = r113.zzb(4);
        int r44 = 0;
        int r45 = 0;
        int r128 = 0;
    L96:
        if (r44 >= r38) goto L106;
        r45 = r45 + r40[r122[r44]];
    L98:
        if (r128 >= r45) goto L100;
        r113.zzc(r43);
        r128 = r128 + 1;
        goto L98
    L100:
        r44 = r44 + 1;
    L106:
        r37 = r37 + 1;
        r36 = r212;
        r32 = 6;
        r25 = 16;
        r24 = 2;
        r35 = 1;
        r111 = 5;
        goto L74
    L102:
        throw zzch.zza("floor type greater than 1 not decodable: " + r121, null);
    L103:
        r212 = r36;
        int r46 = 8;
        r113.zzc(8);
        r113.zzc(16);
        r113.zzc(16);
        r113.zzc(6);
        r113.zzc(8);
        int r47 = r113.zzb(4) + 1;
        int r48 = 0;
    L104:
        if (r48 >= r47) goto L106;
        r113.zzc(r46);
        r48 = r48 + 1;
        r46 = 8;
        goto L104
    L107:
        int r49 = 1;
        int r50 = r113.zzb(r32) + 1;
        int r51 = 0;
    L108:
        if (r51 >= r50) goto L131;
        if (r113.zzb(16) > 2) goto L130;
        r113.zzc(24);
        r113.zzc(24);
        r113.zzc(24);
        int r52 = r113.zzb(r32) + r49;
        int r53 = 8;
        r113.zzc(8);
        int[] r54 = new int[r52];
        int r129 = 0;
    L113:
        if (r129 >= r52) goto L119;
        int r130 = r113.zzb(3);
        if (r113.zzd() == false) goto L117;
        int r213 = r113.zzb(5);
    L118:
        r54[r129] = (r213 * 8) + r130;
        r129 = r129 + 1;
        goto L113
    L117:
        r213 = 0;
        goto L118
    L119:
        int r131 = 0;
    L120:
        if (r131 >= r52) goto L128;
        int r132 = 0;
    L122:
        if (r132 >= r53) goto L127;
        if ((r54[r131] & (1 << r132)) == 0) goto L126;
        r113.zzc(r53);
    L126:
        r132 = r132 + 1;
        r53 = 8;
        goto L122
    L127:
        r131 = r131 + 1;
        r53 = 8;
        goto L120
    L128:
        r51 = r51 + 1;
        r32 = 6;
        r49 = 1;
        goto L108
    L130:
        throw zzch.zza("residueType greater than 2 is not decodable", null);
    L131:
        int r55 = r113.zzb(r32) + 1;
        int r56 = 0;
    L132:
        if (r56 >= r55) goto L158;
        int r57 = r113.zzb(16);
        if (r57 == 0) goto L137;
        zzfk.zzc("VorbisUtil", "mapping type other than 0 not supported: " + r57);
    L155:
        r56 = r56 + 1;
        goto L132
    L137:
        if (r113.zzd() == false) goto L139;
        int r58 = 1;
        int r59 = r113.zzb(4) + 1;
    L141:
        if (r113.zzd() == false) goto L146;
        int r60 = r113.zzb(8) + r58;
        int r61 = 0;
    L143:
        if (r61 >= r60) goto L146;
        int r62 = r110 - 1;
        r113.zzc(zzafg.zza(r62));
        r113.zzc(zzafg.zza(r62));
        r61 = r61 + 1;
    L146:
        if (r113.zzb(2) != 0) goto L157;
        if (r59 <= 1) goto L152;
        int r63 = 0;
    L150:
        if (r63 >= r110) goto L152;
        r113.zzc(4);
        r63 = r63 + 1;
    L152:
        int r64 = 0;
    L153:
        if (r64 >= r59) goto L155;
        r113.zzc(8);
        r113.zzc(8);
        r113.zzc(8);
        r64 = r64 + 1;
        goto L153
    L157:
        throw zzch.zza("to reserved bits must be zero after mapping coupling steps", null);
    L139:
        r58 = 1;
        r59 = 1;
        goto L141
    L158:
        int r65 = r113.zzb(6) + 1;
        zzafe[] r66 = new zzafe[r65];
        int r67 = 0;
    L159:
        if (r67 >= r65) goto L162;
        r66[r67] = new zzafe(r113.zzd(), r113.zzb(16), r113.zzb(16), r113.zzb(8));
        r67 = r67 + 1;
        goto L159
    L162:
        if (r113.zzd() == false) goto L171;
        r11 = new zzalj(r119, r22, r23, r66, zzafg.zza(r65 - 1));
        goto L164
    L171:
        throw zzch.zza("framing bit after modes not set as expected", null);
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final void zzi(long r5) {
        super.zzi(r5);
        int r0 = 0;
        if (r5 == 0) goto L5;
        boolean r6 = true;
    L6:
        this.zzc = r6;
        zzaff r7 = this.zzd;
        if (r7 == null) goto L9;
        r0 = r7.zze;
    L9:
        this.zzb = r0;
        return;
    L5:
        r6 = false;
        goto L6
    }
}
