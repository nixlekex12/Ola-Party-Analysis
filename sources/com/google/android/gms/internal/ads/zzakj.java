package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzakj implements zzadu, zzaet {

    @Deprecated
    public static final zzaea zza = null;
    private int zzA;

    @Nullable
    private zzaie zzB;
    private final zzalt zzb;
    private final int zzc;
    private final zzfu zzd;
    private final zzfu zze;
    private final zzfu zzf;
    private final zzfu zzg;
    private final ArrayDeque zzh;
    private final zzakn zzi;
    private final List zzj;
    private zzgbc zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzo;

    @Nullable
    private zzfu zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private boolean zzu;
    private zzadx zzv;
    private zzaki[] zzw;
    private long[][] zzx;
    private int zzy;
    private long zzz;

    static {
        zza = new zzakh();
    }

    @Deprecated
    public zzakj() {
        this(zzalt.zza, 16);
    }

    public zzakj(zzalt r3, int r4) {
        this.zzb = r3;
        this.zzc = r4;
        this.zzk = zzgbc.zzm();
        if ((r4 & 4) == 0) goto L5;
        int r5 = 3;
    L6:
        this.zzl = r5;
        this.zzi = new zzakn();
        this.zzj = new ArrayList();
        this.zzg = new zzfu(16);
        this.zzh = new ArrayDeque();
        this.zzd = new zzfu(zzgr.zza);
        this.zze = new zzfu(4);
        this.zzf = new zzfu();
        this.zzq = -1;
        this.zzv = zzadx.zza;
        this.zzw = new zzaki[0];
        return;
    L5:
        r5 = 0;
        goto L6
    }

    private static int zzi(int r1) {
        if (r1 != 1751476579) goto L5;
        return 2;
    L5:
        if (r1 == 1903435808) goto L8;
        return 0;
    L8:
        return 1;
    }

    private static int zzj(zzaks r2, long r3) {
        int r0 = r2.zza(r3);
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        return r2.zzb(r3);
    }

    private static long zzk(zzaks r0, long r1, long r3) {
        int r2 = zzj(r0, r1);
        if (r2 != (-1)) goto L6;
        return r3;
    L6:
        return Math.min(r0.zzc[r2], r3);
    }

    private final void zzl() {
        this.zzl = 0;
        this.zzo = 0;
    }

    private final void zzm(long r28) throws zzch {
    L4:
        if (this.zzh.isEmpty() == true) goto L116;
        if (((zzajm) this.zzh.peek()).zza != r28) goto L116;
        zzajm r3 = (zzajm) this.zzh.pop();
        if (r3.zzd == 1836019574) goto L9;
        if (this.zzh.isEmpty() == true) goto L4;
        ((zzajm) this.zzh.peek()).zzc(r3);
        goto L4
    L9:
        ArrayList r1 = new ArrayList();
        int r4 = this.zzA;
        zzaej r11 = new zzaej();
        zzajn r5 = r3.zzb(1969517665);
        if (r5 == null) goto L12;
        zzcd r6 = zzajw.zzb(r5);
        r11.zzb(r6);
        zzcd r13 = r6;
    L13:
        zzajm r7 = r3.zza(1835365473);
        if (r7 == null) goto L16;
        zzcd r14 = zzajw.zza(r7);
    L17:
        zzcc[] r8 = new zzcc[1];
        zzajn r9 = r3.zzb(1836476516);
        r9.getClass();
        if (r4 != 1) goto L20;
        boolean r16 = true;
    L21:
        r8[0] = zzajw.zzc(r9.zza);
        zzcd r15 = new zzcd(-9223372036854775807L, r8);
        if (1 == (this.zzc & 1)) goto L24;
        boolean r17 = false;
    L25:
        zzcd r20 = r13;
        long r12 = -9223372036854775807L;
        List r10 = zzajw.zzd(r3, r11, -9223372036854775807L, null, r17, r16, new zzakg());
        long r18 = -9223372036854775807L;
        int r19 = 0;
        int r21 = -1;
        int r22 = 0;
    L26:
        long r110 = 0;
        if (r22 >= r10.size()) goto L91;
        zzaks r111 = (zzaks) r10.get(r22);
        if (r111.zzb == 0) goto L90;
        zzakp r23 = r111.zza;
        long r2 = r23.zze;
        if (r2 != r12) goto L35;
        r2 = r111.zzh;
    L35:
        long r24 = Math.max(r18, r2);
        int r25 = r19 + 1;
        zzaki r112 = new zzaki(r23, r111, this.zzv.zzw(r19, r23.zzb));
        if ("audio/true-hd".equals(r23.zzf.zzn) == false) goto L38;
        int r26 = r111.zze * 16;
    L39:
        zzal r27 = r23.zzf.zzb();
        r27.zzP(r26);
        if (r23.zzb == 2) goto L42;
    L53:
        int r29 = r23.zzb;
        int r30 = zzakf.zzb;
        if (r29 == 1) goto L56;
    L58:
        int r31 = r23.zzb;
        zzcd[] r113 = new zzcd[3];
        if (this.zzj.isEmpty() == false) goto L61;
        int r32 = 0;
        zzcd r114 = null;
    L62:
        r113[r32] = r114;
        r113[1] = r20;
        r113[2] = r15;
        int r210 = r21;
        zzcd r115 = new zzcd(-9223372036854775807L, new zzcc[r32]);
        if (r14 == null) goto L76;
        int r33 = 0;
    L66:
        if (r33 >= r14.zza()) goto L76;
        zzcc r34 = r14.zzb(r33);
        if ((r34 instanceof zzgh) == false) goto L75;
        zzgh r35 = (zzgh) r34;
        if (r35.zza.equals("com.android.capture.fps") == true) goto L72;
        r115 = r115.zzc(new zzcc[]{r35});
        goto L75
    L72:
        if (r31 != 2) goto L75;
        r115 = r115.zzc(new zzcc[]{r35});
    L75:
        r33 = r33 + 1;
    L76:
        int r36 = 0;
    L77:
        if (r36 >= 3) goto L80;
        r115 = r115.zzd(r113[r36]);
        r36 = r36 + 1;
        goto L77
    L80:
        if (r115.zza() <= 0) goto L82;
        r27.zzQ(r115);
    L82:
        r112.zzc.zzl(r27.zzad());
        if (r23.zzb != 2) goto L88;
        if (r210 != (-1)) goto L88;
        r21 = r1.size();
    L89:
        r1.add(r112);
        r19 = r25;
        r18 = r24;
    L88:
        r21 = r210;
        goto L89
    L61:
        r114 = new zzcd(this.zzj);
        r32 = 0;
        goto L62
    L56:
        if (r11.zza() == false) goto L58;
        r27.zzF(r11.zza);
        r27.zzG(r11.zzb);
        goto L58
    L42:
        if ((this.zzc & 8) == 0) goto L49;
        zzan r37 = r23.zzf;
        if (r21 != (-1)) goto L46;
        int r38 = 1;
    L47:
        r27.zzV(r37.zzg | r38);
        goto L49
    L46:
        r38 = 2;
    L49:
        if (r2 <= 0) goto L53;
        int r39 = r111.zzb;
        if (r39 <= 0) goto L53;
        r27.zzH(r39 / (r2 / 1000000.0f));
        goto L53
    L38:
        r26 = r111.zze + 30;
    L90:
        r22 = r22 + 1;
        r10 = r10;
        r12 = -9223372036854775807L;
        goto L26
    L91:
        this.zzy = r21;
        this.zzz = r18;
        zzaki[] r40 = (zzaki[]) r1.toArray(new zzaki[0]);
        this.zzw = r40;
        int r41 = r40.length;
        long[][] r42 = new long[r41][];
        int[] r43 = new int[r41];
        long[] r44 = new long[r41];
        boolean[] r45 = new boolean[r41];
        int r46 = 0;
    L93:
        if (r46 >= r40.length) goto L95;
        r42[r46] = new long[r40[r46].zzb.zzb];
        r44[r46] = r40[r46].zzb.zzf[0];
        r46 = r46 + 1;
        goto L93
    L95:
        int r47 = 0;
    L97:
        if (r47 >= r40.length) goto L111;
        long r116 = Long.MAX_VALUE;
        int r48 = -1;
        int r117 = 0;
    L100:
        if (r117 >= r40.length) goto L107;
        if (r45[r117] == true) goto L106;
        long r118 = r44[r117];
        if (r118 > r116) goto L106;
        r48 = r117;
        r116 = r118;
    L106:
        r117 = r117 + 1;
        goto L100
    L107:
        int r119 = r43[r48];
        long[] r120 = r42[r48];
        r120[r119] = r110;
        zzaks r121 = r40[r48].zzb;
        r110 = r110 + ((long) r121.zzd[r119]);
        int r122 = r119 + 1;
        r43[r48] = r122;
        if (r122 < r120.length) goto L109;
        r45[r48] = true;
        r47 = r47 + 1;
        goto L97
    L109:
        r44[r48] = r121.zzf[r122];
        goto L97
    L111:
        this.zzx = r42;
        this.zzv.zzD();
        this.zzv.zzO(this);
        this.zzh.clear();
        this.zzl = 2;
        goto L4
    L24:
        r17 = true;
        goto L25
    L20:
        r16 = false;
        goto L21
    L16:
        r14 = null;
        goto L17
    L12:
        r13 = null;
    L116:
        if (this.zzl == 2) goto L148;
        zzl();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r33, zzaeq r34) throws IOException {
    L3:
        int r3 = this.zzl;
        if (r3 != 0) goto L6;
        if (this.zzo == 0) goto L128;
    L141:
        long r5 = this.zzn;
        if (r5 != 1) goto L146;
        r33.zzi(this.zzg.zzM(), 8, 8);
        this.zzo += 8;
        long r6 = this.zzg.zzv();
    L144:
        this.zzn = r6;
    L156:
        long r7 = this.zzn;
        int r4 = this.zzo;
        if (r7 < r4) goto L231;
        int r8 = this.zzm;
        if (r8 == 1836019574) goto L221;
        if (r8 == 1953653099) goto L221;
        if (r8 == 1835297121) goto L221;
        if (r8 == 1835626086) goto L221;
        if (r8 == 1937007212) goto L221;
        if (r8 == 1701082227) goto L221;
        if (r8 == 1835365473) goto L221;
        if (r8 != 1835296868) goto L175;
    L212:
        if (r4 != 8) goto L214;
        boolean r9 = true;
    L215:
        zzeq.zzf(r9);
        if (this.zzn > 2147483647L) goto L218;
        boolean r10 = true;
    L219:
        zzeq.zzf(r10);
        zzfu r11 = new zzfu((int) this.zzn);
        System.arraycopy(this.zzg.zzM(), 0, r11.zzM(), 0, 8);
    L220:
        this.zzp = r11;
        this.zzl = 1;
        goto L3
    L218:
        r10 = false;
        goto L219
    L214:
        r9 = false;
        goto L215
    L175:
        if (r8 == 1836476516) goto L212;
        if (r8 == 1751411826) goto L212;
        if (r8 == 1937011556) goto L212;
        if (r8 == 1937011827) goto L212;
        if (r8 == 1937011571) goto L212;
        if (r8 == 1668576371) goto L212;
        if (r8 == 1701606260) goto L212;
        if (r8 == 1937011555) goto L212;
        if (r8 == 1937011578) goto L212;
        if (r8 == 1937013298) goto L212;
        if (r8 == 1937007471) goto L212;
        if (r8 == 1668232756) goto L212;
        if (r8 == 1953196132) goto L212;
        if (r8 == 1718909296) goto L212;
        if (r8 == 1969517665) goto L212;
        if (r8 == 1801812339) goto L212;
        if (r8 == 1768715124) goto L212;
        long r12 = r33.zzf();
        long r13 = this.zzo;
        long r14 = r12 - r13;
        if (this.zzm != 1836086884) goto L211;
        this.zzB = new zzaie(0, r14, -9223372036854775807L, r14 + r13, this.zzn - r13);
    L211:
        r11 = null;
    L221:
        long r15 = r33.zzf();
        long r16 = this.zzn;
        long r17 = r15 + r16;
        long r18 = this.zzo;
        if (r16 != r18) goto L224;
    L226:
        long r19 = r17 - r18;
        this.zzh.push(new zzajm(this.zzm, r19));
        if (this.zzn == this.zzo) goto L228;
        zzl();
        goto L3
    L228:
        zzm(r19);
        goto L3
    L224:
        if (this.zzm != 1835365473) goto L226;
        this.zzf.zzH(8);
        r33.zzh(this.zzf.zzM(), 0, 8);
        zzajw.zze(this.zzf);
        r33.zzk(this.zzf.zzd());
        r33.zzj();
        goto L226
    L231:
        throw zzch.zzc("Atom size less than header length (unsupported).");
    L146:
        if (r5 != 0) goto L156;
        long r20 = r33.zzd();
        if (r20 != (-1)) goto L154;
        zzajm r21 = (zzajm) this.zzh.peek();
        if (r21 == null) goto L152;
        r20 = r21.zza;
        goto L154
    L152:
        r20 = -1;
    L154:
        if (r20 == (-1)) goto L156;
        r6 = (r20 - r33.zzf()) + ((long) this.zzo);
        goto L144
    L128:
        if (r33.zzn(this.zzg.zzM(), 0, 8, true) == false) goto L130;
        this.zzo = 8;
        this.zzg.zzK(0);
        this.zzn = this.zzg.zzu();
        this.zzm = this.zzg.zzg();
        goto L141
    L130:
        if (this.zzA == 2) goto L132;
        return -1;
    L132:
        if ((this.zzc & 2) == 0) goto L274;
        zzafa r1 = this.zzv.zzw(0, 4);
        zzaie r2 = this.zzB;
        if (r2 != null) goto L136;
        zzcd r22 = null;
    L137:
        zzal r23 = new zzal();
        r23.zzQ(r22);
        r1.zzl(r23.zzad());
        this.zzv.zzD();
        this.zzv.zzO(new zzaes(-9223372036854775807L, 0));
        return -1;
    L136:
        r22 = new zzcd(-9223372036854775807L, new zzcc[]{r2});
        goto L137
    L274:
        return -1;
    L6:
        if (r3 != 1) goto L7;
        long r24 = this.zzn - ((long) this.zzo);
        long r25 = r33.zzf() + r24;
        zzfu r26 = this.zzp;
        if (r26 == null) goto L110;
        r33.zzi(r26.zzM(), this.zzo, (int) r24);
        if (this.zzm != 1718909296) goto L107;
        this.zzu = true;
        r26.zzK(8);
        int r27 = zzi(r26.zzg());
        if (r27 != 0) goto L105;
        r26.zzL(4);
    L100:
        if (r26.zzb() <= 0) goto L104;
        r27 = zzi(r26.zzg());
        if (r27 == 0) goto L100;
    L104:
        r27 = 0;
    L105:
        this.zzA = r27;
    L117:
        boolean r110 = false;
    L119:
        zzm(r25);
        if (r110 == false) goto L3;
        if (this.zzl == 2) goto L3;
        return 1;
    L107:
        if (this.zzh.isEmpty() == true) goto L117;
        ((zzajm) this.zzh.peek()).zzd(new zzajn(this.zzm, r26));
        goto L117
    L110:
        if (this.zzu == true) goto L115;
        if (this.zzm != 1835295092) goto L115;
        this.zzA = 1;
    L115:
        if (r24 >= 262144) goto L118;
        r33.zzk((int) r24);
        goto L117
    L118:
        r34.zza = r33.zzf() + r24;
        r110 = true;
        goto L119
    L7:
        if (r3 == 2) goto L12;
        this.zzi.zza(r33, r34, this.zzj);
        if (r34.zza != 0) goto L11;
        zzl();
    L11:
        return 1;
    L12:
        long r28 = r33.zzf();
        int r111 = this.zzq;
        if (r111 != (-1)) goto L50;
        long r112 = Long.MAX_VALUE;
        long r29 = Long.MAX_VALUE;
        long r210 = Long.MAX_VALUE;
        int r113 = 0;
        boolean r211 = true;
        int r212 = -1;
        int r213 = -1;
        boolean r214 = true;
    L15:
        zzaki[] r30 = this.zzw;
        if (r113 >= r30.length) goto L41;
        zzaki r31 = r30[r113];
        int r32 = r31.zze;
        zzaks r35 = r31.zzb;
        if (r32 == r35.zzb) goto L39;
        long r215 = r35.zzc[r32];
        long[][] r36 = this.zzx;
        int r37 = zzgd.zza;
        long r38 = r36[r113][r32];
        long r216 = r215 - r28;
        if (r216 >= 0) goto L23;
    L26:
        boolean r39 = true;
    L27:
        if (r39 == true) goto L30;
        if (r214 == true) goto L34;
        boolean r40 = false;
    L31:
        if (r39 == r40) goto L33;
    L35:
        r214 = r40;
    L37:
        if (r38 >= r112) goto L39;
        r211 = r39;
        r212 = r113;
        r112 = r38;
        goto L39
    L33:
        if (r216 >= r210) goto L35;
    L34:
        r214 = r39;
        r213 = r113;
        r210 = r216;
        r29 = r38;
        goto L37
    L30:
        r40 = r214;
        goto L31
    L23:
        if (r216 >= 262144) goto L26;
        r39 = false;
    L39:
        r113 = r113 + 1;
        goto L15
    L41:
        if (r112 == Long.MAX_VALUE) goto L46;
        if (r211 == false) goto L46;
        if (r29 < (r112 + 10485760)) goto L46;
        r111 = r212;
    L47:
        this.zzq = r111;
        if (r111 != (-1)) goto L50;
        return -1;
    L46:
        r111 = r213;
    L50:
        zzaki r41 = this.zzw[r111];
        zzafa r42 = r41.zzc;
        int r43 = r41.zze;
        zzaks r114 = r41.zzb;
        long r115 = r114.zzc[r43];
        int r116 = r114.zzd[r43];
        zzafb r117 = r41.zzd;
        long r44 = (r115 - r28) + ((long) this.zzr);
        if (r44 >= 0) goto L53;
    L89:
        r34.zza = r115;
        return 1;
    L53:
        if (r44 >= 262144) goto L89;
        if (r41.zza.zzg != 1) goto L58;
        r44 = r44 + 8;
        r116 = r116 - 8;
    L58:
        r33.zzk((int) r44);
        zzakp r45 = r41.zza;
        int r46 = r45.zzj;
        if (r46 == 0) goto L72;
        byte[] r47 = this.zze.zzM();
        r47[0] = 0;
        r47[1] = 0;
        r47[2] = 0;
        int r48 = 4 - r46;
    L62:
        if (this.zzs >= r116) goto L82;
        int r49 = this.zzt;
        if (r49 == 0) goto L65;
        int r50 = r42.zzf(r33, r49, false);
        this.zzr += r50;
        this.zzs += r50;
        this.zzt -= r50;
        goto L62
    L65:
        r33.zzi(r47, r48, r46);
        this.zzr += r46;
        this.zze.zzK(0);
        int r51 = this.zze.zzg();
        if (r51 < 0) goto L69;
        this.zzt = r51;
        this.zzd.zzK(0);
        r42.zzq(this.zzd, 4);
        this.zzs += 4;
        r116 = r116 + r48;
        goto L62
    L69:
        throw zzch.zza("Invalid NAL length", null);
    L82:
        zzaks r52 = r41.zzb;
        long r53 = r52.zzf[r43];
        int r54 = r52.zzg[r43];
        if (r117 == null) goto L87;
        r117.zzc(r42, r53, r54, r116, 0, null);
        if ((r43 + 1) != r41.zzb.zzb) goto L88;
        r117.zza(r42, null);
    L88:
        r41.zze++;
        this.zzq = -1;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = 0;
        return 0;
    L87:
        r42.zzs(r53, r54, r116, 0, null);
        goto L88
    L72:
        if ("audio/ac4".equals(r45.zzf.zzn) == true) goto L74;
        if (r117 == null) goto L79;
        r117.zzd(r33);
    L79:
        int r55 = this.zzs;
        if (r55 >= r116) goto L82;
        int r56 = r42.zzf(r33, r116 - r55, false);
        this.zzr += r56;
        this.zzs += r56;
        this.zzt -= r56;
        goto L79
    L74:
        if (this.zzs != 0) goto L76;
        zzacw.zzb(r116, this.zzf);
        r42.zzq(this.zzf, 7);
        this.zzs += 7;
    L76:
        r116 = r116 + 7;
        goto L79
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r3) {
        if ((this.zzc & 16) != 0) goto L5;
        r3 = new zzalw(r3, this.zzb);
    L5:
        this.zzv = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r6, long r8) {
        this.zzh.clear();
        int r0 = 0;
        this.zzo = 0;
        this.zzq = -1;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = 0;
        if (r6 == 0) goto L5;
        zzaki[] r7 = this.zzw;
        int r9 = r7.length;
    L11:
        if (r0 >= r9) goto L19;
        zzaki r2 = r7[r0];
        zzaks r3 = r2.zzb;
        int r4 = r3.zza(r8);
        if (r4 != (-1)) goto L15;
        r4 = r3.zzb(r8);
    L15:
        r2.zze = r4;
        zzafb r5 = r2.zzd;
        if (r5 == null) goto L18;
        r5.zzb();
    L18:
        r0 = r0 + 1;
        goto L11
    L19:
        return;
    L5:
        if (this.zzl == 3) goto L8;
        zzl();
        return;
    L8:
        this.zzi.zzb();
        this.zzj.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r4) throws IOException {
        if ((this.zzc & 2) == 0) goto L5;
        boolean r0 = true;
    L6:
        zzaex r5 = zzako.zzb(r4, r0);
        if (r5 == null) goto L9;
        zzgbc r1 = zzgbc.zzn(r5);
    L10:
        this.zzk = r1;
        if (r5 != null) goto L13;
        return true;
    L13:
        return false;
    L9:
        r1 = zzgbc.zzm();
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r13) {
        zzaki[] r0 = this.zzw;
        if (r0.length != 0) goto L5;
        zzaeu r14 = zzaeu.zza;
        return new zzaer(r14, r14);
    L5:
        int r1 = this.zzy;
        long r3 = -1;
        if (r1 == (-1)) goto L20;
        zzaks r2 = r0[r1].zzb;
        int r4 = zzj(r2, r13);
        if (r4 != (-1)) goto L10;
        zzaeu r15 = zzaeu.zza;
        return new zzaer(r15, r15);
    L10:
        long r8 = r2.zzf[r4];
        long r10 = r2.zzc[r4];
        if (r8 < r13) goto L13;
    L18:
        long r5 = -9223372036854775807L;
    L19:
        r13 = r8;
    L21:
        int r6 = 0;
    L22:
        zzaki[] r7 = this.zzw;
        if (r6 >= r7.length) goto L31;
        if (r6 == this.zzy) goto L30;
        zzaks r9 = r7[r6].zzb;
        long r11 = zzk(r9, r13, r10);
        if (r5 == (-9223372036854775807L)) goto L29;
        r3 = zzk(r9, r5, r3);
    L29:
        r10 = r11;
    L30:
        r6 = r6 + 1;
        goto L22
    L31:
        zzaeu r12 = new zzaeu(r13, r10);
        if (r5 != (-9223372036854775807L)) goto L35;
        return new zzaer(r12, r12);
    L35:
        return new zzaer(r12, new zzaeu(r5, r3));
    L13:
        if (r4 >= (r2.zzb - 1)) goto L18;
        int r16 = r2.zzb(r13);
        if (r16 == (-1)) goto L18;
        if (r16 == r4) goto L18;
        r5 = r2.zzf[r16];
        r3 = r2.zzc[r16];
        goto L19
    L20:
        r10 = Long.MAX_VALUE;
        r5 = -9223372036854775807L;
        goto L21
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
