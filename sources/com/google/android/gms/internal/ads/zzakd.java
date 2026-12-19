package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public final class zzakd implements zzadu {

    @Deprecated
    public static final zzaea zza = null;
    private static final byte[] zzb = null;
    private static final zzan zzc = null;

    @Nullable
    private zzakc zzA;
    private int zzB;
    private int zzC;
    private int zzD;
    private boolean zzE;
    private zzadx zzF;
    private zzafa[] zzG;
    private zzafa[] zzH;
    private boolean zzI;
    private final zzalt zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzfu zzg;
    private final zzfu zzh;
    private final zzfu zzi;
    private final byte[] zzj;
    private final zzfu zzk;
    private final zzagu zzl;
    private final zzfu zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private zzgbc zzp;
    private int zzq;
    private int zzr;
    private long zzs;
    private int zzt;

    @Nullable
    private zzfu zzu;
    private long zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        zza = new zzajz();
        zzb = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        zzal r0 = new zzal();
        r0.zzX("application/x-emsg");
        zzc = r0.zzad();
    }

    @Deprecated
    public zzakd() {
        this(zzalt.zza, 32, null, null, zzgbc.zzm(), null);
    }

    public zzakd(zzalt r8, int r9) {
        this(r8, 32, null, null, zzgbc.zzm(), null);
    }

    public zzakd(zzalt r1, int r2, @Nullable zzgb r3, @Nullable zzakp r4, List r5, @Nullable zzafa r6) {
        this.zzd = r1;
        this.zze = Collections.unmodifiableList(r5);
        this.zzl = new zzagu();
        this.zzm = new zzfu(16);
        this.zzg = new zzfu(zzgr.zza);
        this.zzh = new zzfu(5);
        this.zzi = new zzfu();
        byte[] r7 = new byte[16];
        this.zzj = r7;
        this.zzk = new zzfu(r7);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzp = zzgbc.zzm();
        this.zzy = -9223372036854775807L;
        this.zzx = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzF = zzadx.zza;
        this.zzG = new zzafa[0];
        this.zzH = new zzafa[0];
    }

    private static int zza(int r2) throws zzch {
        if (r2 < 0) goto L5;
        return r2;
    L5:
        throw zzch.zza("Unexpected negative value: " + r2, null);
    }

    @Nullable
    private static zzae zzg(List r18) {
        int r0 = r18.size();
        int r3 = 0;
        ArrayList r4 = null;
    L3:
        if (r3 >= r0) goto L44;
        zzajn r6 = (zzajn) r18.get(r3);
        if (r6.zzd != 1886614376) goto L40;
        if (r4 != null) goto L8;
        r4 = new ArrayList();
    L8:
        byte[] r7 = r6.zza.zzM();
        zzfu r8 = new zzfu(r7);
        if (r8.zze() >= 32) goto L12;
    L10:
        int r16 = r3;
        ArrayList r17 = r4;
    L11:
        zzakl r2 = null;
    L34:
        if (r2 != null) goto L36;
        UUID r5 = null;
    L37:
        if (r5 != null) goto L39;
        zzfk.zzf("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
        r4 = r17;
    L42:
        r3 = r16 + 1;
        goto L3
    L39:
        r4 = r17;
        r4.add(new zzad(r5, null, "video/mp4", r7));
        goto L42
    L36:
        r5 = r2.zza;
        goto L37
    L12:
        r8.zzK(0);
        int r9 = r8.zzb();
        int r10 = r8.zzg();
        if (r10 == r9) goto L17;
        StringBuilder r11 = new StringBuilder();
        r11.append("Advertised atom size (");
        r11.append(r10);
        String r12 = ") does not match buffer size: ";
    L15:
        r11.append(r12);
        r11.append(r9);
    L16:
        zzfk.zzf("PsshAtomUtil", r11.toString());
        goto L10
    L17:
        r9 = r8.zzg();
        if (r9 == 1886614376) goto L20;
        r11 = new StringBuilder();
        r12 = "Atom type is not pssh: ";
        goto L15
    L20:
        int r13 = zzajo.zze(r8.zzg());
        if (r13 <= 1) goto L23;
        r11 = new StringBuilder();
        r11.append("Unsupported pssh version: ");
        r11.append(r13);
        goto L16
    L23:
        UUID r14 = new UUID(r8.zzt(), r8.zzt());
        if (r13 != 1) goto L29;
        int r15 = r8.zzp();
        UUID[] r19 = new UUID[r15];
        int r110 = 0;
    L26:
        if (r110 >= r15) goto L28;
        r19[r110] = new UUID(r8.zzt(), r8.zzt());
        r110 = r110 + 1;
        r3 = r3;
        r4 = r4;
        goto L26
    L28:
        r16 = r3;
        r17 = r4;
    L30:
        int r20 = r8.zzp();
        int r21 = r8.zzb();
        if (r20 == r21) goto L33;
        zzfk.zzf("PsshAtomUtil", "Atom data size (" + r20 + ") does not match the bytes left: " + r21);
        goto L11
    L33:
        byte[] r22 = new byte[r20];
        r8.zzG(r22, 0, r20);
        r2 = new zzakl(r14, r13, r22, r19);
        goto L34
    L29:
        r16 = r3;
        r17 = r4;
        r19 = null;
        goto L30
    L40:
        r16 = r3;
        goto L42
    L44:
        if (r4 != null) goto L47;
        return null;
    L47:
        return new zzae(r4);
    }

    private final void zzh() {
        this.zzq = 0;
        this.zzt = 0;
    }

    private static void zzi(zzfu r3, int r4, zzakr r5) throws zzch {
        r3.zzK(r4 + 8);
        int r6 = r3.zzg() & 16777215;
        if ((r6 & 1) != 0) goto L19;
        if ((r6 & 2) == 0) goto L7;
        boolean r7 = true;
    L8:
        int r1 = r3.zzp();
        if (r1 != 0) goto L12;
        Arrays.fill(r5.zzl, 0, r5.zze, false);
        return;
    L12:
        int r2 = r5.zze;
        if (r1 != r2) goto L17;
        Arrays.fill(r5.zzl, 0, r1, r7);
        r5.zza(r3.zzb());
        zzfu r8 = r5.zzn;
        r3.zzG(r8.zzM(), 0, r8.zze());
        r5.zzn.zzK(0);
        r5.zzo = false;
        return;
    L17:
        throw zzch.zza("Senc sample count " + r1 + " is different from fragment sample count" + r2, null);
    L7:
        r7 = false;
        goto L8
    L19:
        throw zzch.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    private final void zzj(long r47) throws zzch {
        final zzakd r0 = this;
    L4:
        if (r0.zzn.isEmpty() == true) goto L285;
        if (((zzajm) r0.zzn.peek()).zza != r47) goto L285;
        zzajm r2 = (zzajm) r0.zzn.pop();
        int r1 = r2.zzd;
        int r6 = 12;
        int r7 = 8;
        if (r1 == 1836019574) goto L9;
        if (r1 != 1836019558) goto L281;
        SparseArray r3 = r0.zzf;
        byte[] r4 = r0.zzj;
        int r8 = r2.zzc.size();
        int r9 = 0;
    L37:
        if (r9 >= r8) goto L257;
        zzajm r10 = (zzajm) r2.zzc.get(r9);
        if (r10.zzd != 1953653094) goto L255;
        zzajn r11 = r10.zzb(1952868452);
        r11.getClass();
        zzfu r12 = r11.zza;
        r12.zzK(r7);
        int r13 = r12.zzg() & 16777215;
        zzakc r14 = (zzakc) r3.get(r12.zzg());
        if (r14 != null) goto L44;
        r14 = null;
    L63:
        if (r14 == null) goto L255;
        zzakr r5 = r14.zzb;
        long r15 = r5.zzp;
        boolean r16 = r5.zzq;
        r14.zzi();
        zzakc.zzg(r14, true);
        zzajn r17 = r10.zzb(1952867444);
        if (r17 == null) goto L72;
        zzfu r18 = r17.zza;
        r18.zzK(r7);
        if (zzajo.zze(r18.zzg()) != 1) goto L70;
        long r19 = r18.zzv();
    L71:
        r5.zzp = r19;
        r5.zzq = true;
    L73:
        List r20 = r10.zzb;
        int r21 = r20.size();
        int r110 = 0;
        int r111 = 0;
        int r112 = 0;
    L74:
        int r113 = 1953658222;
        if (r110 >= r21) goto L82;
        zzajn r22 = (zzajn) r20.get(r110);
        SparseArray r114 = r3;
        if (r22.zzd != 1953658222) goto L81;
        zzfu r23 = r22.zza;
        r23.zzK(12);
        int r24 = r23.zzp();
        if (r24 <= 0) goto L81;
        r112 = r112 + r24;
        r111 = r111 + 1;
    L81:
        r110 = r110 + 1;
        r3 = r114;
        goto L74
    L82:
        SparseArray r115 = r3;
        r14.zzh = 0;
        r14.zzg = 0;
        r14.zzf = 0;
        zzakr r25 = r14.zzb;
        r25.zzd = r111;
        r25.zze = r112;
        if (r25.zzg.length >= r111) goto L86;
        r25.zzf = new long[r111];
        r25.zzg = new int[r111];
    L86:
        if (r25.zzh.length >= r112) goto L88;
        int r116 = (r112 * 125) / 100;
        r25.zzh = new int[r116];
        r25.zzi = new long[r116];
        r25.zzj = new boolean[r116];
        r25.zzl = new boolean[r116];
    L88:
        int r26 = 0;
        int r27 = 0;
        int r117 = 0;
    L89:
        long r118 = 0;
        if (r26 >= r21) goto L152;
        zzajn r119 = (zzajn) r20.get(r26);
        if (r119.zzd != r113) goto L150;
        int r120 = r27 + 1;
        zzfu r121 = r119.zza;
        r121.zzK(8);
        int r122 = r121.zzg() & 16777215;
        zzakp r28 = r14.zzd.zza;
        zzakr r29 = r14.zzb;
        zzajy r30 = r29.zza;
        int r210 = zzgd.zza;
        r29.zzg[r27] = r121.zzp();
        long[] r123 = r29.zzf;
        long r31 = r29.zzb;
        r123[r27] = r31;
        if ((r122 & 1) == 0) goto L98;
        r123[r27] = r31 + ((long) r121.zzg());
    L98:
        if ((r122 & 4) == 0) goto L100;
        boolean r32 = true;
    L101:
        int r33 = r30.zzd;
        if (r32 == false) goto L104;
        r33 = r121.zzg();
    L104:
        int r34 = r122 & 256;
        int r35 = r122 & 512;
        int r124 = r122 & Segment.SHARE_MINIMUM;
        int r125 = r122 & 2048;
        int r211 = r33;
        long[] r36 = r28.zzh;
        if (r36 == null) goto L119;
        zzajm r37 = r10;
        if (r36.length != 1) goto L118;
        long[] r38 = r28.zzi;
        if (r38 == null) goto L118;
        long r39 = r36[0];
        if (r39 != 0) goto L114;
        boolean r126 = r32;
        int r40 = r125;
        zzakc r310 = r14;
    L117:
        r118 = r28.zzi[0];
    L120:
        int[] r41 = r29.zzh;
        long[] r42 = r29.zzi;
        boolean[] r127 = r29.zzj;
        int r43 = r29.zzg[r27] + r117;
        zzakr r128 = r5;
        long r44 = r28.zzc;
        zzakr r45 = r128;
        long r129 = r29.zzp;
    L121:
        if (r117 >= r43) goto L149;
        if (r34 == 0) goto L124;
        int r46 = r121.zzg();
    L125:
        zza(r46);
        if (r35 == 0) goto L128;
        int r48 = r121.zzg();
    L129:
        zza(r48);
        if (r124 == 0) goto L132;
        int r49 = r43;
        int r50 = r121.zzg();
    L138:
        if (r40 == 0) goto L140;
        int r51 = r121.zzg();
    L141:
        long r52 = zzgd.zzt((((long) r51) + r129) - r118, 1000000, r44, RoundingMode.FLOOR);
        r42[r117] = r52;
        long r311 = r44;
        if (r29.zzq == true) goto L144;
        r42[r117] = r52 + r310.zzd.zzh;
    L144:
        r41[r117] = r48;
        if (1 == (((r50 >> 16) & 1) ^ 1)) goto L147;
        boolean r53 = false;
    L148:
        r127[r117] = r53;
        r129 = r129 + ((long) r46);
        r117 = r117 + 1;
        r44 = r311;
        r34 = r34;
        r35 = r35;
        r43 = r49;
        r40 = r40;
        r30 = r30;
        goto L121
    L147:
        r53 = true;
        goto L148
    L140:
        r51 = 0;
        goto L141
    L132:
        r49 = r43;
        if (r117 != 0) goto L137;
        if (r126 == false) goto L136;
        r50 = r211;
        r117 = 0;
        goto L138
    L136:
        r117 = 0;
    L137:
        r50 = r30.zzd;
        goto L138
    L128:
        r48 = r30.zzc;
        goto L129
    L124:
        r46 = r30.zzb;
        goto L125
    L149:
        int r410 = r43;
        r29.zzp = r129;
        r27 = r120;
        r117 = r410;
    L151:
        r26 = r26 + 1;
        r20 = r20;
        r8 = r8;
        r21 = r21;
        r2 = r2;
        r4 = r4;
        r9 = r9;
        r10 = r37;
        r14 = r310;
        r5 = r45;
        r113 = 1953658222;
        goto L89
    L114:
        long r312 = r39 + r38[0];
        r40 = r125;
        r126 = r32;
        r310 = r14;
        if (zzgd.zzt(r312, 1000000, r28.zzd, RoundingMode.FLOOR) >= r28.zze) goto L117;
    L118:
        r126 = r32;
        r40 = r125;
        r310 = r14;
        goto L120
    L119:
        r37 = r10;
        r40 = r125;
        r310 = r14;
        r126 = r32;
        goto L120
    L100:
        r32 = false;
        goto L101
    L150:
        r26 = r26;
        r45 = r5;
        r37 = r10;
        r310 = r14;
        goto L151
    L152:
        zzajm r212 = r2;
        byte[] r213 = r4;
        zzakr r411 = r5;
        int r214 = r8;
        int r215 = r9;
        zzajm r313 = r10;
        zzakp r54 = r14.zzd.zza;
        zzajy r55 = r411.zza;
        r55.getClass();
        zzakq r56 = r54.zza(r55.zza);
        zzajn r57 = r313.zzb(1935763834);
        if (r57 == null) goto L178;
        r56.getClass();
        zzfu r58 = r57.zza;
        r58.zzK(8);
        if ((r58.zzg() & 1) != 1) goto L157;
        r58.zzL(8);
    L157:
        int r59 = r58.zzm();
        int r60 = r58.zzp();
        int r61 = r411.zze;
        if (r60 > r61) goto L177;
        int r62 = r56.zzd;
        if (r59 != 0) goto L169;
        boolean[] r63 = r411.zzl;
        int r64 = 0;
        int r65 = 0;
    L162:
        if (r64 >= r60) goto L168;
        int r66 = r58.zzm();
        r65 = r65 + r66;
        if (r66 <= r62) goto L166;
        boolean r67 = true;
    L167:
        r63[r64] = r67;
        r64 = r64 + 1;
        goto L162
    L166:
        r67 = false;
        goto L167
    L168:
        boolean r68 = false;
    L173:
        Arrays.fill(r411.zzl, r60, r411.zze, r68);
        if (r65 <= 0) goto L178;
        r411.zza(r65);
        goto L178
    L169:
        if (r59 <= r62) goto L171;
        boolean r69 = true;
    L172:
        r65 = r59 * r60;
        r68 = false;
        Arrays.fill(r411.zzl, 0, r60, r69);
        goto L173
    L171:
        r69 = false;
        goto L172
    L177:
        throw zzch.zza("Saiz sample count " + r60 + " is greater than fragment sample count" + r61, null);
    L178:
        zzajn r70 = r313.zzb(1935763823);
        if (r70 == null) goto L192;
        zzfu r71 = r70.zza;
        r71.zzK(8);
        int r72 = r71.zzg();
        if ((r72 & 1) != 1) goto L183;
        r71.zzL(8);
    L183:
        int r73 = r71.zzp();
        if (r73 != 1) goto L191;
        int r74 = zzajo.zze(r72);
        long r75 = r411.zzc;
        if (r74 != 0) goto L188;
        long r76 = r71.zzu();
    L189:
        r411.zzc = r75 + r76;
        goto L192
    L188:
        r76 = r71.zzv();
        goto L189
    L191:
        throw zzch.zza("Unexpected saio entry count: " + r73, null);
    L192:
        zzajn r77 = r313.zzb(1936027235);
        if (r77 == null) goto L195;
        zzi(r77.zza, 0, r411);
    L195:
        if (r56 == null) goto L197;
        String r314 = r56.zzb;
    L198:
        zzfu r78 = null;
        zzfu r79 = null;
        int r80 = 0;
    L200:
        if (r80 >= r313.zzb.size()) goto L213;
        zzajn r81 = (zzajn) r313.zzb.get(r80);
        zzfu r82 = r81.zza;
        int r83 = r81.zzd;
        if (r83 != 1935828848) goto L207;
        r82.zzK(12);
        if (r82.zzg() != 1936025959) goto L211;
        r78 = r82;
    L211:
        r80 = r80 + 1;
        goto L200
    L207:
        if (r83 != 1936158820) goto L211;
        r82.zzK(12);
        if (r82.zzg() != 1936025959) goto L211;
        r79 = r82;
        goto L211
    L213:
        if (r78 == null) goto L245;
        if (r79 == null) goto L245;
        r78.zzK(8);
        int r84 = zzajo.zze(r78.zzg());
        r78.zzL(4);
        if (r84 != 1) goto L220;
        r78.zzL(4);
    L220:
        if (r78.zzg() != 1) goto L243;
        r79.zzK(8);
        int r85 = zzajo.zze(r79.zzg());
        r79.zzL(4);
        if (r85 != 1) goto L229;
        if (r79.zzu() == 0) goto L227;
    L232:
        if (r79.zzu() != 1) goto L241;
        r79.zzL(1);
        int r86 = r79.zzm();
        int r315 = (r86 & 240) >> 4;
        int r316 = r86 & 15;
        if (r79.zzm() != 1) goto L245;
        int r317 = r79.zzm();
        byte[] r87 = new byte[16];
        r79.zzG(r87, 0, 16);
        if (r317 != 0) goto L238;
        int r88 = r79.zzm();
        byte[] r89 = new byte[r88];
        r79.zzG(r89, 0, r88);
        byte[] r318 = r89;
    L239:
        r411.zzk = true;
        r411.zzm = new zzakq(true, r314, r317, r87, r315, r316, r318);
        goto L245
    L238:
        r318 = null;
        goto L239
    L241:
        throw zzch.zzc("Entry count in sgpd != 1 (unsupported).");
    L227:
        throw zzch.zzc("Variable length description in sgpd found (unsupported)");
    L229:
        if (r85 < 2) goto L232;
        r79.zzL(4);
        goto L232
    L243:
        throw zzch.zzc("Entry count in sbgp != 1 (unsupported).");
    L245:
        int r90 = r313.zzb.size();
        int r91 = 0;
    L246:
        if (r91 >= r90) goto L254;
        zzajn r92 = (zzajn) r313.zzb.get(r91);
        if (r92.zzd != 1970628964) goto L252;
        zzfu r93 = r92.zza;
        r93.zzK(8);
        byte[] r94 = r213;
        r93.zzG(r94, 0, 16);
        if (Arrays.equals(r94, zzb) == false) goto L253;
        zzi(r93, 16, r411);
    L253:
        r91 = r91 + 1;
        r213 = r94;
        goto L246
    L252:
        r94 = r213;
        goto L253
    L254:
        byte[] r95 = r213;
    L256:
        r4 = r95;
        r8 = r214;
        r2 = r212;
        r7 = 8;
        r9 = r215 + 1;
        r3 = r115;
        goto L37
    L197:
        r314 = null;
        goto L198
    L70:
        r19 = r18.zzu();
        goto L71
    L72:
        r5.zzp = r15;
        r5.zzq = r16;
        goto L73
    L44:
        if ((r13 & 1) == 0) goto L46;
        long r96 = r12.zzv();
        zzakr r130 = r14.zzb;
        r130.zzb = r96;
        r130.zzc = r96;
    L46:
        zzajy r97 = r14.zze;
        if ((r13 & 2) == 0) goto L49;
        int r98 = r12.zzg() - 1;
    L51:
        if ((r13 & 8) == 0) goto L53;
        int r131 = r12.zzg();
    L55:
        if ((r13 & 16) == 0) goto L57;
        int r99 = r12.zzg();
    L59:
        if ((r13 & 32) == 0) goto L61;
        int r100 = r12.zzg();
    L62:
        r14.zzb.zza = new zzajy(r98, r131, r99, r100);
        goto L63
    L61:
        r100 = r97.zzd;
        goto L62
    L57:
        r99 = r97.zzc;
        goto L59
    L53:
        r131 = r97.zzb;
        goto L55
    L49:
        r98 = r97.zza;
    L255:
        r115 = r3;
        r212 = r2;
        r214 = r8;
        r215 = r9;
        r95 = r4;
        goto L256
    L257:
        zzae r101 = zzg(r2.zzb);
        zzakd r102 = this;
        if (r101 == null) goto L267;
        int r103 = r102.zzf.size();
        int r104 = 0;
    L260:
        if (r104 >= r103) goto L267;
        zzakc r105 = (zzakc) r102.zzf.valueAt(r104);
        zzakp r106 = r105.zzd.zza;
        zzajy r107 = r105.zzb.zza;
        int r108 = zzgd.zza;
        zzakq r109 = r106.zza(r107.zza);
        if (r109 == null) goto L264;
        String r132 = r109.zzb;
    L265:
        zzae r133 = r101.zzb(r132);
        zzal r134 = r105.zzd.zza.zzf.zzb();
        r134.zzE(r133);
        r105.zza.zzl(r134.zzad());
        r104 = r104 + 1;
        goto L260
    L264:
        r132 = null;
    L267:
        if (r102.zzx == (-9223372036854775807L)) goto L284;
        int r135 = r102.zzf.size();
        int r136 = 0;
    L269:
        if (r136 >= r135) goto L280;
        zzakc r137 = (zzakc) r102.zzf.valueAt(r136);
        long r138 = r102.zzx;
        int r139 = r137.zzf;
    L271:
        zzakr r140 = r137.zzb;
        if (r139 >= r140.zze) goto L279;
        if (r140.zzi[r139] > r138) goto L279;
        if (r140.zzj[r139] == false) goto L278;
        r137.zzi = r139;
    L278:
        r139 = r139 + 1;
    L279:
        r136 = r136 + 1;
        goto L269
    L280:
        r102.zzx = -9223372036854775807L;
    L284:
        r0 = r102;
        goto L4
    L281:
        r102 = r0;
        if (r102.zzn.isEmpty() == true) goto L284;
        ((zzajm) r102.zzn.peek()).zzc(r2);
        goto L284
    L9:
        zzae r141 = zzg(r2.zzb);
        zzajm r142 = r2.zza(1836475768);
        r142.getClass();
        SparseArray r143 = new SparseArray();
        int r144 = r142.zzb.size();
        long r145 = -9223372036854775807L;
        int r146 = 0;
    L10:
        if (r146 >= r144) goto L21;
        zzajn r147 = (zzajn) r142.zzb.get(r146);
        int r148 = r147.zzd;
        if (r148 != 1953654136) goto L15;
        zzfu r149 = r147.zza;
        r149.zzK(r6);
        Pair r150 = Pair.create(Integer.valueOf(r149.zzg()), new zzajy(r149.zzg() - 1, r149.zzg(), r149.zzg(), r149.zzg()));
        r143.put(((Integer) r150.first).intValue(), (zzajy) r150.second);
    L20:
        r146 = r146 + 1;
        r6 = 12;
        goto L10
    L15:
        if (r148 != 1835362404) goto L20;
        zzfu r151 = r147.zza;
        r151.zzK(8);
        if (zzajo.zze(r151.zzg()) != 0) goto L19;
        r145 = r151.zzu();
        goto L20
    L19:
        r145 = r151.zzv();
        goto L20
    L21:
        List r152 = zzajw.zzd(r2, new zzaej(), r145, r141, false, false, new zzaka(r0));
        int r153 = r152.size();
        if (r0.zzf.size() == 0) goto L23;
        if (r0.zzf.size() != r153) goto L30;
        boolean r154 = true;
    L31:
        zzeq.zzf(r154);
        int r155 = 0;
    L32:
        if (r155 >= r153) goto L4;
        zzaks r156 = (zzaks) r152.get(r155);
        zzakp r157 = r156.zza;
        ((zzakc) r0.zzf.get(r157.zza)).zzh(r156, zzk(r143, r157.zza));
        r155 = r155 + 1;
        goto L32
    L30:
        r154 = false;
        goto L31
    L23:
        int r158 = 0;
    L24:
        if (r158 >= r153) goto L26;
        zzaks r159 = (zzaks) r152.get(r158);
        zzakp r160 = r159.zza;
        r0.zzf.put(r160.zza, new zzakc(r0.zzF.zzw(r158, r160.zzb), r159, zzk(r143, r160.zza)));
        r0.zzy = Math.max(r0.zzy, r160.zze);
        r158 = r158 + 1;
        goto L24
    L26:
        r0.zzF.zzD();
    L285:
        zzh();
    }

    private static final zzajy zzk(SparseArray r2, int r3) {
        if (r2.size() == 1) goto L5;
        zzajy r4 = (zzajy) r2.get(r3);
        r4.getClass();
        return r4;
    L5:
        return (zzajy) r2.valueAt(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r34, zzaeq r35) throws IOException {
    L3:
        int r2 = this.zzq;
        int r8 = 1;
        ?? r9 = 0;
        if (r2 != 0) goto L6;
        if (this.zzt == 0) goto L182;
    L186:
        long r5 = this.zzs;
        if (r5 != 1) goto L191;
        ((zzadi) r34).zzn(this.zzm.zzM(), 8, 8, false);
        this.zzt += 8;
        long r6 = this.zzm.zzv();
    L189:
        this.zzs = r6;
    L201:
        long r7 = this.zzs;
        long r10 = this.zzt;
        if (r7 < r10) goto L309;
        long r11 = r34.zzf() - r10;
        int r3 = this.zzr;
        if (r3 == 1836019558) goto L207;
        if (r3 == 1835295092) goto L207;
    L210:
        if (this.zzr != 1836019558) goto L214;
        int r4 = this.zzf.size();
        int r12 = 0;
    L212:
        if (r12 >= r4) goto L214;
        zzakr r13 = ((zzakc) this.zzf.valueAt(r12)).zzb;
        r13.zzc = r11;
        r13.zzb = r11;
        r12 = r12 + 1;
    L214:
        int r14 = this.zzr;
        if (r14 == 1835295092) goto L216;
        if (r14 == 1836019574) goto L305;
        if (r14 == 1953653099) goto L305;
        if (r14 == 1835297121) goto L305;
        if (r14 == 1835626086) goto L305;
        if (r14 == 1937007212) goto L305;
        if (r14 == 1836019558) goto L305;
        if (r14 == 1953653094) goto L305;
        if (r14 == 1836475768) goto L305;
        if (r14 == 1701082227) goto L305;
        if (r14 == 1751411826) goto L296;
        if (r14 == 1835296868) goto L296;
        if (r14 == 1836476516) goto L296;
        if (r14 == 1936286840) goto L296;
        if (r14 == 1937011556) goto L296;
        if (r14 == 1937011827) goto L296;
        if (r14 == 1668576371) goto L296;
        if (r14 == 1937011555) goto L296;
        if (r14 == 1937011578) goto L296;
        if (r14 == 1937013298) goto L296;
        if (r14 == 1937007471) goto L296;
        if (r14 == 1668232756) goto L296;
        if (r14 == 1937011571) goto L296;
        if (r14 == 1952867444) goto L296;
        if (r14 == 1952868452) goto L296;
        if (r14 == 1953196132) goto L296;
        if (r14 == 1953654136) goto L296;
        if (r14 == 1953658222) goto L296;
        if (r14 == 1886614376) goto L296;
        if (r14 == 1935763834) goto L296;
        if (r14 == 1935763823) goto L296;
        if (r14 == 1936027235) goto L296;
        if (r14 == 1970628964) goto L296;
        if (r14 == 1935828848) goto L296;
        if (r14 == 1936158820) goto L296;
        if (r14 == 1701606260) goto L296;
        if (r14 == 1835362404) goto L296;
        if (r14 == 1701671783) goto L296;
        if (this.zzs > 2147483647L) goto L294;
        zzfu r15 = null;
    L300:
        this.zzu = r15;
        int r16 = 1;
    L125:
        this.zzq = r16;
        goto L3
    L294:
        throw zzch.zzc("Skipping atom with length > 2147483647 (unsupported).");
    L296:
        if (this.zzt != 8) goto L304;
        if (this.zzs > 2147483647L) goto L302;
        r15 = new zzfu((int) this.zzs);
        System.arraycopy(this.zzm.zzM(), 0, r15.zzM(), 0, 8);
        goto L300
    L302:
        throw zzch.zzc("Leaf atom with length > 2147483647 (unsupported).");
    L304:
        throw zzch.zzc("Leaf atom defines extended atom size (unsupported).");
    L305:
        long r17 = (r34.zzf() + this.zzs) - 8;
        this.zzn.push(new zzajm(r14, r17));
        if (this.zzs != this.zzt) goto L30;
        zzj(r17);
    L30:
        zzh();
        goto L3
    L216:
        this.zzA = null;
        this.zzv = r11 + this.zzs;
        r16 = 2;
    L207:
        if (this.zzI == true) goto L210;
        this.zzF.zzO(new zzaes(this.zzy, r11));
        this.zzI = true;
        goto L210
    L309:
        throw zzch.zzc("Atom size less than header length (unsupported).");
    L191:
        if (r5 != 0) goto L201;
        long r18 = r34.zzd();
        if (r18 != (-1)) goto L199;
        if (this.zzn.isEmpty() == true) goto L197;
        r18 = ((zzajm) this.zzn.peek()).zza;
        goto L199
    L197:
        r18 = -1;
    L199:
        if (r18 == (-1)) goto L201;
        r6 = (r18 - r34.zzf()) + ((long) this.zzt);
        goto L189
    L182:
        if (r34.zzn(this.zzm.zzM(), 0, 8, true) == false) goto L183;
        this.zzt = 8;
        this.zzm.zzK(0);
        this.zzs = this.zzm.zzu();
        this.zzr = this.zzm.zzg();
        goto L186
    L183:
        return -1;
    L6:
        if (r2 != 1) goto L7;
        int r19 = ((int) this.zzs) - this.zzt;
        zzfu r20 = this.zzu;
        if (r20 == null) goto L177;
        ((zzadi) r34).zzn(r20.zzM(), 8, r19, false);
        zzajn r21 = new zzajn(this.zzr, r20);
        long r22 = r34.zzf();
        if (this.zzn.isEmpty() == true) goto L136;
        ((zzajm) this.zzn.peek()).zzd(r21);
    L178:
        zzj(r34.zzf());
        goto L3
    L136:
        int r23 = r21.zzd;
        if (r23 != 1936286840) goto L150;
        zzfu r24 = r21.zza;
        r24.zzK(8);
        int r25 = zzajo.zze(r24.zzg());
        r24.zzL(4);
        long r110 = r24.zzu();
        if (r25 != 0) goto L141;
        long r26 = r24.zzu();
        long r27 = r24.zzu();
    L142:
        long r28 = r22 + r27;
        long r29 = zzgd.zzt(r26, 1000000, r110, RoundingMode.FLOOR);
        r24.zzL(2);
        int r111 = r24.zzq();
        int[] r112 = new int[r111];
        long[] r113 = new long[r111];
        long[] r114 = new long[r111];
        long[] r115 = new long[r111];
        long r30 = r29;
        int r116 = 0;
    L143:
        if (r116 >= r111) goto L149;
        int r117 = r24.zzg();
        if ((r117 & Integer.MIN_VALUE) != 0) goto L148;
        long r210 = r24.zzu();
        r112[r116] = r117 & Integer.MAX_VALUE;
        r113[r116] = r28;
        r115[r116] = r30;
        long r31 = r26 + r210;
        long[] r32 = r115;
        int r211 = r116;
        long[] r212 = r114;
        int[] r33 = r112;
        r30 = zzgd.zzt(r31, 1000000, r110, RoundingMode.FLOOR);
        r212[r211] = r30 - r32[r211];
        r24.zzL(4);
        r28 = r28 + ((long) r33[r211]);
        r116 = r211 + 1;
        r112 = r33;
        r114 = r212;
        r115 = r32;
        r26 = r31;
        r113 = r113;
        goto L143
    L148:
        throw zzch.zza("Unhandled indirect reference", null);
    L149:
        int[] r36 = r112;
        Pair r37 = Pair.create(Long.valueOf(r29), new zzadg(r36, r113, r114, r115));
        this.zzz = ((Long) r37.first).longValue();
        this.zzF.zzO((zzaet) r37.second);
        this.zzI = true;
        goto L178
    L141:
        r26 = r24.zzv();
        r27 = r24.zzv();
        goto L142
    L150:
        if (r23 != 1701671783) goto L178;
        zzfu r38 = r21.zza;
        if (this.zzG.length == 0) goto L178;
        r38.zzK(8);
        int r39 = zzajo.zze(r38.zzg());
        if (r39 != 0) goto L156;
        String r118 = r38.zzx(0);
        r118.getClass();
        String r119 = r38.zzx(0);
        r119.getClass();
        long r40 = r38.zzu();
        long r41 = zzgd.zzt(r38.zzu(), 1000000, r40, RoundingMode.FLOOR);
        long r120 = this.zzz;
        if (r120 == (-9223372036854775807L)) goto L162;
        long r121 = r120 + r41;
    L163:
        long r213 = zzgd.zzt(r38.zzu(), 1000, r40, RoundingMode.FLOOR);
        String r214 = r118;
        String r215 = r119;
        long r310 = r38.zzu();
        long r122 = r121;
    L164:
        byte[] r42 = new byte[r38.zzb()];
        r38.zzG(r42, 0, r38.zzb());
        zzfu r43 = new zzfu(this.zzl.zza(new zzagt(r214, r215, r213, r310, r42)));
        int r44 = r43.zzb();
        zzafa[] r45 = this.zzG;
        int r46 = r45.length;
        int r123 = 0;
    L165:
        if (r123 >= r46) goto L168;
        zzafa r124 = r45[r123];
        r43.zzK(0);
        r124.zzq(r43, r44);
        r123 = r123 + 1;
        goto L165
    L168:
        if (r122 != (-9223372036854775807L)) goto L172;
        ArrayDeque r47 = this.zzo;
        zzakb r48 = new zzakb(r41, true, r44);
    L170:
        r47.addLast(r48);
        this.zzw += r44;
        goto L178
    L172:
        if (this.zzo.isEmpty() == true) goto L174;
        r47 = this.zzo;
        r48 = new zzakb(r122, false, r44);
        goto L170
    L174:
        zzafa[] r49 = this.zzG;
        int r50 = r49.length;
        int r51 = 0;
    L175:
        if (r51 >= r50) goto L178;
        r49[r51].zzs(r122, 1, r44, 0, null);
        r51 = r51 + 1;
        goto L175
    L162:
        r121 = -9223372036854775807L;
        goto L163
    L156:
        if (r39 == 1) goto L158;
        zzfk.zzf("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + r39);
        goto L178
    L158:
        long r52 = r38.zzu();
        long r53 = zzgd.zzt(r38.zzv(), 1000000, r52, RoundingMode.FLOOR);
        long r54 = zzgd.zzt(r38.zzu(), 1000, r52, RoundingMode.FLOOR);
        long r125 = r38.zzu();
        String r126 = r38.zzx(0);
        r126.getClass();
        String r127 = r38.zzx(0);
        r127.getClass();
        r213 = r54;
        r310 = r125;
        r214 = r126;
        r215 = r127;
        r122 = r53;
        r41 = -9223372036854775807L;
        goto L164
    L177:
        ((zzadi) r34).zzo(r19, false);
        goto L178
    L7:
        long r55 = Long.MAX_VALUE;
        if (r2 != 2) goto L9;
        int r56 = this.zzf.size();
        zzakc r57 = null;
        int r58 = 0;
    L116:
        if (r58 >= r56) goto L123;
        zzakr r59 = ((zzakc) this.zzf.valueAt(r58)).zzb;
        if (r59.zzo == false) goto L122;
        long r60 = r59.zzc;
        if (r60 >= r55) goto L122;
        r57 = (zzakc) this.zzf.valueAt(r58);
        r55 = r60;
    L122:
        r58 = r58 + 1;
        goto L116
    L123:
        if (r57 == null) goto L124;
        int r61 = (int) (r55 - r34.zzf());
        if (r61 < 0) goto L130;
        zzadi r62 = (zzadi) r34;
        r62.zzo(r61, false);
        zzakr r63 = r57.zzb;
        zzfu r64 = r63.zzn;
        r62.zzn(r64.zzM(), 0, r64.zze(), false);
        r63.zzn.zzK(0);
        r63.zzo = false;
        goto L3
    L130:
        throw zzch.zza("Offset to encryption data was negative.", null);
    L124:
        r16 = 3;
        goto L125
    L9:
        zzakc r65 = this.zzA;
        if (r65 != null) goto L37;
        SparseArray r66 = this.zzf;
        int r128 = r66.size();
        long r129 = Long.MAX_VALUE;
        zzakc r67 = null;
        int r68 = 0;
    L12:
        if (r68 >= r128) goto L26;
        zzakc r69 = (zzakc) r66.valueAt(r68);
        if (zzakc.zzj(r69) == true) goto L18;
        if (r69.zzf != r69.zzd.zzb) goto L18;
    L25:
        r68 = r68 + 1;
    L18:
        if (zzakc.zzj(r69) == true) goto L20;
    L22:
        long r130 = r69.zzd();
        if (r130 >= r129) goto L25;
        r67 = r69;
        r129 = r130;
        goto L25
    L20:
        if (r69.zzh != r69.zzb.zzd) goto L22;
    L26:
        if (r67 != null) goto L33;
        int r70 = (int) (this.zzv - r34.zzf());
        if (r70 < 0) goto L32;
        ((zzadi) r34).zzo(r70, false);
        goto L30
    L32:
        throw zzch.zza("Offset to end of mdat was negative.", null);
    L33:
        int r71 = (int) (r67.zzd() - r34.zzf());
        if (r71 >= 0) goto L36;
        zzfk.zzf("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
        r71 = 0;
    L36:
        ((zzadi) r34).zzo(r71, false);
        this.zzA = r67;
        r65 = r67;
    L37:
        char r72 = 6;
        if (this.zzq != 3) goto L62;
        int r73 = r65.zzb();
        this.zzB = r73;
        if (r65.zzf >= r65.zzi) goto L55;
        ((zzadi) r34).zzo(r73, false);
        zzakq r1 = r65.zzf();
        if (r1 == null) goto L51;
        zzfu r74 = r65.zzb.zzn;
        int r75 = r1.zzd;
        if (r75 == 0) goto L48;
        r74.zzL(r75);
    L48:
        if (r65.zzb.zzb(r65.zzf) == false) goto L51;
        r74.zzL(r74.zzq() * 6);
    L51:
        if (r65.zzk() == true) goto L113;
    L52:
        this.zzA = null;
    L113:
        this.zzq = 3;
        return 0;
    L55:
        if (r65.zzd.zza.zzg != 1) goto L58;
        this.zzB = r73 - 8;
        ((zzadi) r34).zzo(8, false);
    L58:
        if ("audio/ac4".equals(r65.zzd.zza.zzf.zzn) == false) goto L60;
        this.zzC = r65.zzc(this.zzB, 7);
        zzacw.zzb(this.zzB, this.zzk);
        r65.zza.zzq(this.zzk, 7);
        int r76 = this.zzC + 7;
    L61:
        this.zzC = r76;
        this.zzB += r76;
        this.zzq = 4;
        this.zzD = 0;
        goto L62
    L60:
        r76 = r65.zzc(this.zzB, 0);
    L62:
        zzakp r77 = r65.zzd.zza;
        zzafa r78 = r65.zza;
        long r131 = r65.zze();
        int r79 = r77.zzj;
        if (r79 != 0) goto L67;
    L64:
        int r80 = this.zzC;
        int r81 = this.zzB;
        if (r80 >= r81) goto L97;
        this.zzC += r78.zzf(r34, r81 - r80, false);
    L97:
        int r216 = r65.zza();
        zzakq r82 = r65.zzf();
        if (r82 == null) goto L100;
        zzaez r217 = r82.zzc;
    L101:
        r78.zzs(r131, r216, this.zzB, 0, r217);
    L103:
        if (this.zzo.isEmpty() == true) goto L111;
        zzakb r83 = (zzakb) this.zzo.removeFirst();
        this.zzw -= r83.zzc;
        long r84 = r83.zza;
        if (r83.zzb == false) goto L107;
        r84 = r84 + r131;
    L107:
        zzafa[] r85 = this.zzG;
        int r86 = r85.length;
        int r87 = 0;
    L108:
        if (r87 >= r86) goto L103;
        r85[r87].zzs(r84, 1, r83.zzc, this.zzw, null);
        r87 = r87 + 1;
        goto L108
    L111:
        if (r65.zzk() == true) goto L113;
    L100:
        r217 = null;
        goto L101
    L67:
        byte[] r132 = this.zzh.zzM();
        r132[0] = 0;
        r132[1] = 0;
        r132[2] = 0;
        int r133 = r79 + 1;
        int r88 = 4 - r79;
    L69:
        if (this.zzC >= this.zzB) goto L97;
        int r134 = this.zzD;
        if (r134 != 0) goto L92;
        ((zzadi) r34).zzn(r132, r88, r133, r9);
        this.zzh.zzK(r9);
        int r135 = this.zzh.zzg();
        if (r135 <= 0) goto L90;
        this.zzD = r135 - 1;
        this.zzg.zzK(r9);
        r78.zzq(this.zzg, 4);
        r78.zzq(this.zzh, r8);
        if (this.zzH.length <= 0) goto L87;
        String r136 = r77.zzf.zzn;
        byte r137 = r132[4];
        byte[] r89 = zzgr.zza;
        if ("video/avc".equals(r136) == false) goto L83;
        if ((r137 & 31) != r72) goto L83;
    L81:
        boolean r90 = true;
    L88:
        this.zzE = r90;
        this.zzC += 5;
        this.zzB += r88;
    L96:
        r9 = 0;
    L83:
        if ("video/hevc".equals(r136) == false) goto L87;
        if (((r137 & 126) >> r8) == 39) goto L81;
    L87:
        r90 = false;
        goto L88
    L90:
        throw zzch.zza("Invalid NAL length", null);
    L92:
        if (this.zzE == false) goto L94;
        this.zzi.zzH(r134);
        ((zzadi) r34).zzn(this.zzi.zzM(), 0, this.zzD, false);
        r78.zzq(this.zzi, this.zzD);
        int r91 = this.zzD;
        zzfu r92 = this.zzi;
        int r93 = zzgr.zzb(r92.zzM(), r92.zze());
        this.zzi.zzK("video/hevc".equals(r77.zzf.zzn) ? 1 : 0);
        this.zzi.zzJ(r93);
        zzadf.zza(r131, this.zzi, this.zzH);
    L95:
        this.zzC += r91;
        this.zzD -= r91;
        r72 = 6;
        r8 = 1;
        goto L96
    L94:
        r91 = r78.zzf(r34, r134, false);
        goto L95
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r6) {
        this.zzF = r6;
        zzh();
        zzafa[] r7 = new zzafa[2];
        this.zzG = r7;
        int r0 = 0;
        zzafa[] r8 = (zzafa[]) zzgd.zzP(r7, 0);
        this.zzG = r8;
        int r1 = r8.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r8[r2].zzl(zzc);
        r2 = r2 + 1;
        goto L3
    L5:
        this.zzH = new zzafa[this.zze.size()];
        int r9 = 100;
    L7:
        if (r0 >= this.zzH.length) goto L9;
        int r3 = r9 + 1;
        zzafa r10 = this.zzF.zzw(r9, 3);
        r10.zzl((zzan) this.zze.get(r0));
        this.zzH[r0] = r10;
        r0 = r0 + 1;
        r9 = r3;
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r3, long r5) {
        int r4 = this.zzf.size();
        int r0 = 0;
    L3:
        if (r0 >= r4) goto L5;
        ((zzakc) this.zzf.valueAt(r0)).zzi();
        r0 = r0 + 1;
        goto L3
    L5:
        this.zzo.clear();
        this.zzw = 0;
        this.zzx = r5;
        this.zzn.clear();
        zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r2) throws IOException {
        zzaex r3 = zzako.zza(r2);
        if (r3 == null) goto L5;
        zzgbc r0 = zzgbc.zzn(r3);
    L6:
        this.zzp = r0;
        if (r3 != null) goto L10;
        return true;
    L10:
        return false;
    L5:
        r0 = zzgbc.zzm();
        goto L6
    }
}
