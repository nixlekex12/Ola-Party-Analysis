package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzwr implements zzvm, zzadx, zzaaa, zzaaf, zzxd {
    private static final Map zzb = null;
    private static final zzan zzc = null;
    private long zzA;
    private boolean zzB;
    private int zzC;
    private boolean zzD;
    private boolean zzE;
    private int zzF;
    private boolean zzG;
    private long zzH;
    private long zzI;
    private boolean zzJ;
    private int zzK;
    private boolean zzL;
    private boolean zzM;
    private final zzzz zzN;
    private final zzzv zzO;
    private final Uri zzd;
    private final zzhb zze;
    private final zzst zzf;
    private final zzvx zzg;
    private final zzso zzh;
    private final zzwn zzi;
    private final long zzj;
    private final zzaai zzk;
    private final zzwg zzl;
    private final zzeu zzm;
    private final Runnable zzn;
    private final Runnable zzo;
    private final Handler zzp;
    private final boolean zzq;

    @Nullable
    private zzvl zzr;

    @Nullable
    private zzaha zzs;
    private zzxe[] zzt;
    private zzwp[] zzu;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private zzwq zzy;
    private zzaet zzz;

    static {
        HashMap r0 = new HashMap();
        r0.put("Icy-MetaData", "1");
        zzb = Collections.unmodifiableMap(r0);
        zzal r1 = new zzal();
        r1.zzK("icy");
        r1.zzX("application/x-icy");
        zzc = r1.zzad();
    }

    public zzwr(Uri r1, zzhb r2, zzwg r3, zzst r4, zzso r5, zzzz r6, zzvx r7, zzwn r8, zzzv r9, @Nullable String r10, int r11, long r12) {
        this.zzd = r1;
        this.zze = r2;
        this.zzf = r4;
        this.zzh = r5;
        this.zzN = r6;
        this.zzg = r7;
        this.zzi = r8;
        this.zzO = r9;
        this.zzj = r11;
        this.zzk = new zzaai("ProgressiveMediaPeriod");
        this.zzl = r3;
        this.zzA = r12;
        if (r12 == (-9223372036854775807L)) goto L5;
        boolean r13 = true;
    L6:
        this.zzq = r13;
        this.zzm = new zzeu(zzer.zza);
        this.zzn = new zzwi(this);
        this.zzo = new zzwj(this);
        this.zzp = zzgd.zzx(null);
        this.zzu = new zzwp[0];
        this.zzt = new zzxe[0];
        this.zzI = -9223372036854775807L;
        this.zzC = 1;
        return;
    L5:
        r13 = false;
        goto L6
    }

    public static /* synthetic */ void zzA(zzwr r0) {
        r0.zzU();
    }

    static /* bridge */ /* synthetic */ void zzB(zzwr r0, zzaha r1) {
        r0.zzs = r1;
    }

    static /* bridge */ /* synthetic */ void zzC(final zzwr r1) {
        Runnable r0 = new zzwh(r1);
        r1.zzp.post(r0);
    }

    private final int zzQ() {
        zzxe[] r0 = this.zzt;
        int r1 = r0.length;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r3 = r3 + r0[r2].zzd();
        r2 = r2 + 1;
        goto L3
    L5:
        return r3;
    }

    private final long zzR(boolean r6) {
        int r0 = 0;
        long r1 = Long.MIN_VALUE;
    L3:
        zzxe[] r3 = this.zzt;
        if (r0 >= r3.length) goto L10;
        if (r6 == true) goto L8;
        zzwq r4 = this.zzy;
        r4.getClass();
        if (r4.zzc[r0] == true) goto L8;
    L9:
        r0 = r0 + 1;
    L8:
        r1 = Math.max(r1, r3[r0].zzh());
        goto L9
    L10:
        return r1;
    }

    private final zzafa zzS(zzwp r6) {
        int r0 = this.zzt.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (r6.equals(this.zzu[r1]) == true) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return this.zzt[r1];
    L9:
        zzxe r4 = new zzxe(this.zzO, this.zzf, this.zzh);
        r4.zzu(this);
        int r2 = r0 + 1;
        zzwp[] r3 = (zzwp[]) Arrays.copyOf(this.zzu, r2);
        r3[r0] = r6;
        int r7 = zzgd.zza;
        this.zzu = r3;
        zzxe[] r8 = (zzxe[]) Arrays.copyOf(this.zzt, r2);
        r8[r0] = r4;
        this.zzt = r8;
        return r4;
    }

    @EnsuresNonNull
    private final void zzT() {
        zzeq.zzf(this.zzw);
        this.zzy.getClass();
        this.zzz.getClass();
    }

    private final void zzU() {
        if (this.zzM == false) goto L5;
        return;
    L5:
        if (this.zzw == false) goto L7;
        return;
    L7:
        if (this.zzv == true) goto L9;
        return;
    L9:
        if (this.zzz == null) goto L59;
        zzxe[] r0 = this.zzt;
        int r1 = r0.length;
        int r3 = 0;
    L12:
        if (r3 >= r1) goto L16;
        if (r0[r3].zzi() == null) goto L60;
        r3 = r3 + 1;
        goto L12
    L60:
        return;
    L16:
        this.zzm.zzc();
        int r2 = this.zzt.length;
        zzde[] r4 = new zzde[r2];
        boolean[] r5 = new boolean[r2];
        int r6 = 0;
    L18:
        if (r6 >= r2) goto L45;
        zzan r7 = this.zzt[r6].zzi();
        r7.getClass();
        String r8 = r7.zzn;
        boolean r9 = zzcg.zzg(r8);
        if (r9 == false) goto L22;
    L25:
        boolean r10 = true;
    L26:
        r5[r6] = r10;
        this.zzx = r10 | this.zzx;
        zzaha r11 = this.zzs;
        if (r11 == null) goto L44;
        if (r9 == false) goto L30;
    L31:
        zzcd r12 = r7.zzl;
        if (r12 != null) goto L34;
        zzcd r13 = new zzcd(-9223372036854775807L, new zzcc[]{r11});
    L35:
        zzal r14 = r7.zzb();
        r14.zzQ(r13);
        r7 = r14.zzad();
    L36:
        if (r9 == false) goto L44;
        if (r7.zzh != (-1)) goto L44;
        if (r7.zzi != (-1)) goto L44;
        int r15 = r11.zza;
        if (r15 == (-1)) goto L44;
        zzal r16 = r7.zzb();
        r16.zzx(r15);
        r7 = r16.zzad();
        goto L44
    L34:
        r13 = r12.zzc(new zzcc[]{r11});
        goto L35
    L30:
        if (this.zzu[r6].zzb == false) goto L36;
    L44:
        zzan r17 = r7.zzc(this.zzf.zza(r7));
        r4[r6] = new zzde(Integer.toString(r6), new zzan[]{r17});
        r6 = r6 + 1;
        goto L18
    L22:
        if (zzcg.zzh(r8) == true) goto L25;
        r10 = false;
        goto L26
    L45:
        this.zzy = new zzwq(new zzxr(r4), r5);
        this.zzw = true;
        zzvl r18 = this.zzr;
        r18.getClass();
        r18.zzi(this);
        return;
    }

    private final void zzV(int r15) {
        zzT();
        zzwq r0 = this.zzy;
        boolean[] r1 = r0.zzd;
        if (r1[r15] == true) goto L6;
        zzan r6 = r0.zza.zzb(r15).zzb(0);
        this.zzg.zzc(new zzvk(1, zzcg.zzb(r6.zzn), r6, 0, null, zzgd.zzu(this.zzH), -9223372036854775807L));
        r1[r15] = true;
        return;
    }

    private final void zzW(int r5) {
        zzT();
        boolean[] r0 = this.zzy.zzb;
        if (this.zzJ == true) goto L5;
        return;
    L5:
        if (r0[r5] == true) goto L7;
        return;
    L7:
        if (this.zzt[r5].zzx(false) == true) goto L17;
        this.zzI = 0;
        this.zzJ = false;
        this.zzE = true;
        this.zzH = 0;
        this.zzK = 0;
        zzxe[] r6 = this.zzt;
        int r1 = r6.length;
        int r2 = 0;
    L10:
        if (r2 >= r1) goto L12;
        r6[r2].zzp(false);
        r2 = r2 + 1;
        goto L10
    L12:
        zzvl r7 = this.zzr;
        r7.getClass();
        r7.zzg(this);
        return;
    }

    private final void zzX() {
        zzwm r8 = new zzwm(this, this.zzd, this.zze, this.zzl, this, this.zzm);
        if (this.zzw == false) goto L15;
        zzeq.zzf(zzY());
        long r0 = this.zzA;
        if (r0 != (-9223372036854775807L)) goto L7;
    L11:
        zzaet r1 = this.zzz;
        r1.getClass();
        zzaeu r2 = r1.zzg(this.zzI).zza;
        long r4 = this.zzI;
        zzwm.zzf(r8, r2.zzc, r4);
        zzxe[] r3 = this.zzt;
        int r5 = r3.length;
        int r6 = 0;
    L12:
        if (r6 >= r5) goto L14;
        r3[r6].zzt(this.zzI);
        r6 = r6 + 1;
        goto L12
    L14:
        this.zzI = -9223372036854775807L;
        goto L15
    L7:
        if (this.zzI <= r0) goto L11;
        this.zzL = true;
        this.zzI = -9223372036854775807L;
        return;
    L15:
        this.zzK = zzQ();
        long r15 = this.zzk.zza(r8, this, zzzz.zza(this.zzC));
        zzhh r12 = zzwm.zzd(r8);
        zzvx r7 = this.zzg;
        zzvf r9 = new zzvf(zzwm.zzb(r8), r12, r12.zza, Collections.emptyMap(), r15, 0, 0);
        long r10 = zzwm.zzc(r8);
        long r11 = this.zzA;
        r7.zzg(r9, new zzvk(1, -1, null, 0, null, zzgd.zzu(r10), zzgd.zzu(r11)));
    }

    private final boolean zzY() {
        if (this.zzI == (-9223372036854775807L)) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzZ() {
        if (this.zzE == false) goto L5;
        return true;
    L5:
        if (zzY() == true) goto L11;
        return false;
    L11:
        return true;
    }

    static /* bridge */ /* synthetic */ long zzn(zzwr r2) {
        return r2.zzj;
    }

    static /* bridge */ /* synthetic */ long zzq(zzwr r2) {
        return r2.zzA;
    }

    static /* bridge */ /* synthetic */ long zzr(zzwr r0, boolean r1) {
        return r0.zzR(true);
    }

    static /* bridge */ /* synthetic */ Handler zzs(zzwr r0) {
        return r0.zzp;
    }

    static /* bridge */ /* synthetic */ zzan zzt() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ zzaha zzx(zzwr r0) {
        return r0.zzs;
    }

    static /* bridge */ /* synthetic */ Runnable zzy(zzwr r0) {
        return r0.zzo;
    }

    static /* bridge */ /* synthetic */ Map zzz() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzD() {
        this.zzv = true;
        this.zzp.post(this.zzn);
    }

    final /* synthetic */ void zzE() {
        if (this.zzM == true) goto L6;
        zzvl r0 = this.zzr;
        r0.getClass();
        r0.zzg(this);
        return;
    }

    final /* synthetic */ void zzF() {
        this.zzG = true;
    }

    final /* synthetic */ void zzG(zzaet r8) {
        if (this.zzs != null) goto L5;
        zzaet r0 = r8;
    L6:
        this.zzz = r0;
        if (r8.zza() == (-9223372036854775807L)) goto L9;
    L11:
        this.zzA = this.zzz.zza();
        boolean r3 = false;
        int r4 = 1;
        if (this.zzG == false) goto L14;
    L16:
        this.zzB = r3;
        if (true != r3) goto L20;
        r4 = 7;
    L20:
        this.zzC = r4;
        this.zzi.zza(this.zzA, r8.zzh(), this.zzB);
        if (this.zzw == true) goto L24;
        zzU();
        return;
    L24:
        return;
    L14:
        if (r8.zza() != (-9223372036854775807L)) goto L16;
        r3 = true;
        goto L16
    L9:
        if (this.zzA == (-9223372036854775807L)) goto L11;
        this.zzz = new zzwl(this, this.zzz);
        goto L11
    L5:
        r0 = new zzaes(-9223372036854775807L, 0);
        goto L6
    }

    final void zzH() throws IOException {
        int r0 = zzzz.zza(this.zzC);
        this.zzk.zzi(r0);
    }

    final void zzI(int r2) throws IOException {
        this.zzt[r2].zzm();
        zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzaaa
    public final /* bridge */ /* synthetic */ void zzJ(zzaae r17, long r18, long r20, boolean r22) {
        zzwm r1 = (zzwm) r17;
        zzid r2 = zzwm.zze(r1);
        zzvf r15 = new zzvf(zzwm.zzb(r1), zzwm.zzd(r1), r2.zzh(), r2.zzi(), r18, r20, r2.zzg());
        zzwm.zzb(r1);
        long r3 = zzwm.zzc(r1);
        long r4 = this.zzA;
        zzvk r13 = new zzvk(1, -1, null, 0, null, zzgd.zzu(r3), zzgd.zzu(r4));
        this.zzg.zzd(r15, r13);
        if (r22 == true) goto L12;
        zzxe[] r5 = this.zzt;
        int r6 = r5.length;
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L8;
        r5[r7].zzp(false);
        r7 = r7 + 1;
        goto L5
    L8:
        if (this.zzF <= 0) goto L13;
        zzvl r8 = this.zzr;
        r8.getClass();
        r8.zzg(this);
        return;
    L13:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzaaa
    public final /* bridge */ /* synthetic */ void zzK(zzaae r20, long r21, long r23) {
        if (this.zzA != (-9223372036854775807L)) goto L11;
        zzaet r1 = this.zzz;
        if (r1 == null) goto L11;
        boolean r2 = r1.zzh();
        long r4 = zzR(true);
        if (r4 != Long.MIN_VALUE) goto L9;
        long r5 = 0;
    L10:
        this.zzA = r5;
        this.zzi.zza(r5, r2, this.zzB);
        goto L11
    L9:
        r5 = r4 + 10000;
    L11:
        zzwm r3 = (zzwm) r20;
        zzid r6 = zzwm.zze(r3);
        zzvf r14 = new zzvf(zzwm.zzb(r3), zzwm.zzd(r3), r6.zzh(), r6.zzi(), r21, r23, r6.zzg());
        zzwm.zzb(r3);
        zzvx r7 = this.zzg;
        long r8 = zzwm.zzc(r3);
        long r9 = this.zzA;
        r7.zze(r14, new zzvk(1, -1, null, 0, null, zzgd.zzu(r8), zzgd.zzu(r9)));
        this.zzL = true;
        zzvl r10 = this.zzr;
        r10.getClass();
        r10.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzaaf
    public final void zzL() {
        zzxe[] r0 = this.zzt;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0[r2].zzo();
        r2 = r2 + 1;
        goto L3
    L5:
        this.zzl.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzxd
    public final void zzM(zzan r2) {
        this.zzp.post(this.zzn);
    }

    public final void zzN() {
        if (this.zzw == false) goto L7;
        zzxe[] r0 = this.zzt;
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        r0[r2].zzn();
        r2 = r2 + 1;
    L7:
        this.zzk.zzj(this);
        this.zzp.removeCallbacksAndMessages(null);
        this.zzr = null;
        this.zzM = true;
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzO(final zzaet r2) {
        Runnable r0 = new zzwk(this, r2);
        this.zzp.post(r0);
    }

    final boolean zzP(int r2) {
        if (zzZ() == false) goto L5;
        return false;
    L5:
        if (this.zzt[r2].zzx(this.zzL) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zza(long r21, zzmr r23) {
        zzT();
        if (this.zzz.zzh() == true) goto L5;
        return 0;
    L5:
        zzaer r4 = this.zzz.zzg(r21);
        zzaeu r7 = r4.zza;
        zzaeu r5 = r4.zzb;
        long r8 = r23.zzf;
        if (r8 == 0) goto L8;
    L11:
        long r10 = r7.zzb;
        int r9 = zzgd.zza;
        long r12 = r21 - r8;
        long r6 = r23.zzg;
        long r16 = r21 + r6;
        long r18 = r21 ^ r16;
        long r11 = r6 ^ r16;
        if (((r21 ^ r8) & (r21 ^ r12)) >= 0) goto L15;
        r12 = Long.MIN_VALUE;
    L15:
        if ((r18 & r11) >= 0) goto L17;
        r16 = Long.MAX_VALUE;
    L17:
        boolean r3 = true;
        if (r12 <= r10) goto L20;
    L22:
        boolean r13 = false;
    L23:
        long r14 = r5.zzb;
        if (r12 <= r14) goto L26;
    L28:
        r3 = false;
    L29:
        if (r13 == false) goto L35;
        if (r3 == false) goto L35;
        if (Math.abs(r10 - r21) <= Math.abs(r14 - r21)) goto L41;
        return r14;
    L41:
        return r10;
    L35:
        if (r13 == true) goto L41;
        if (r3 == true) goto L39;
        return r12;
    L39:
        return r14;
    L26:
        if (r14 > r16) goto L28;
    L20:
        if (r10 > r16) goto L22;
        r13 = true;
        goto L23
    L8:
        if (r23.zzg == 0) goto L42;
        r8 = 0;
        goto L11
    L42:
        return r21;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzb() {
        zzT();
        if (this.zzL == false) goto L5;
    L32:
        return Long.MIN_VALUE;
    L5:
        if (this.zzF == 0) goto L32;
        if (zzY() == false) goto L12;
        return this.zzI;
    L12:
        if (this.zzx == false) goto L23;
        int r0 = this.zzt.length;
        long r7 = Long.MAX_VALUE;
        int r6 = 0;
    L14:
        if (r6 >= r0) goto L25;
        zzwq r9 = this.zzy;
        if (r9.zzb[r6] == false) goto L22;
        if (r9.zzc[r6] == false) goto L22;
        if (this.zzt[r6].zzw() == true) goto L22;
        r7 = Math.min(r7, this.zzt[r6].zzh());
    L22:
        r6 = r6 + 1;
    L25:
        if (r7 != Long.MAX_VALUE) goto L28;
        r7 = zzR(false);
    L28:
        if (r7 == Long.MIN_VALUE) goto L30;
        return r7;
    L30:
        return this.zzH;
    L23:
        r7 = Long.MAX_VALUE;
        goto L25
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzc() {
        return zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzd() {
        if (this.zzE == true) goto L5;
        return -9223372036854775807L;
    L5:
        if (this.zzL == false) goto L7;
    L8:
        this.zzE = false;
        return this.zzH;
    L7:
        if (zzQ() > this.zzK) goto L8;
        return -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zze(long r7) {
        zzT();
        boolean[] r0 = this.zzy.zzb;
        if (true == this.zzz.zzh()) goto L5;
        r7 = 0;
    L5:
        int r1 = 0;
        this.zzE = false;
        this.zzH = r7;
        if (zzY() == false) goto L10;
        this.zzI = r7;
        return r7;
    L10:
        if (this.zzC == 7) goto L24;
        int r2 = this.zzt.length;
        int r3 = 0;
    L12:
        if (r3 >= r2) goto L33;
        zzxe r4 = this.zzt[r3];
        if (this.zzq == false) goto L16;
        boolean r5 = r4.zzy(r4.zza());
    L17:
        if (r5 == true) goto L23;
        if (r0[r3] == true) goto L24;
        if (this.zzx == false) goto L24;
    L23:
        r3 = r3 + 1;
        goto L12
    L16:
        r5 = r4.zzz(r7, false);
    L33:
        return r7;
    L24:
        this.zzJ = false;
        this.zzI = r7;
        this.zzL = false;
        zzaai r6 = this.zzk;
        if (r6.zzl() == false) goto L30;
        zzxe[] r8 = this.zzt;
        int r9 = r8.length;
    L27:
        if (r1 >= r9) goto L29;
        r8[r1].zzk();
        r1 = r1 + 1;
        goto L27
    L29:
        this.zzk.zzg();
        goto L33
    L30:
        r6.zzh();
        zzxe[] r10 = this.zzt;
        int r11 = r10.length;
        int r12 = 0;
    L31:
        if (r12 >= r11) goto L33;
        r10[r12].zzp(false);
        r12 = r12 + 1;
        goto L31
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzf(zzzg[] r8, boolean[] r9, zzxf[] r10, boolean[] r11, long r12) {
        zzT();
        zzwq r0 = this.zzy;
        zzxr r1 = r0.zza;
        boolean[] r2 = r0.zzc;
        int r3 = this.zzF;
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r8.length) goto L14;
        zzxf r6 = r10[r5];
        if (r6 == null) goto L12;
        if (r8[r5] != null) goto L10;
    L11:
        int r7 = zzwo.zzc((zzwo) r6);
        zzeq.zzf(r2[r7]);
        this.zzF--;
        r2[r7] = false;
        r10[r5] = null;
        goto L12
    L10:
        if (r9[r5] == false) goto L11;
    L12:
        r5 = r5 + 1;
        goto L4
    L14:
        if (this.zzq == false) goto L16;
    L23:
        boolean r13 = false;
    L24:
        int r14 = 0;
    L26:
        if (r14 >= r8.length) goto L49;
        if (r10[r14] != null) goto L47;
        zzzg r15 = r8[r14];
        if (r15 == null) goto L47;
        if (r15.zzc() != 1) goto L34;
        boolean r16 = true;
    L35:
        zzeq.zzf(r16);
        if (r15.zza(0) != 0) goto L38;
        boolean r17 = true;
    L39:
        zzeq.zzf(r17);
        int r18 = r1.zza(r15.zze());
        zzeq.zzf(!r2[r18]);
        this.zzF++;
        r2[r18] = true;
        r10[r14] = new zzwo(this, r18);
        r11[r14] = true;
        if (r13 == true) goto L47;
        zzxe r19 = this.zzt[r18];
        if (r19.zzb() != 0) goto L44;
    L46:
        r13 = false;
        goto L47
    L44:
        if (r19.zzz(r12, true) == true) goto L46;
        r13 = true;
        goto L47
    L38:
        r17 = false;
        goto L39
    L34:
        r16 = false;
    L47:
        r14 = r14 + 1;
        goto L26
    L49:
        if (this.zzF != 0) goto L59;
        this.zzJ = false;
        this.zzE = false;
        if (this.zzk.zzl() == false) goto L56;
        zzxe[] r20 = this.zzt;
        int r21 = r20.length;
    L53:
        if (r4 >= r21) goto L55;
        r20[r4].zzk();
        r4 = r4 + 1;
        goto L53
    L55:
        this.zzk.zzg();
    L67:
        this.zzD = true;
        return r12;
    L56:
        zzxe[] r22 = this.zzt;
        int r23 = r22.length;
        int r110 = 0;
    L57:
        if (r110 >= r23) goto L67;
        r22[r110].zzp(false);
        r110 = r110 + 1;
        goto L57
    L59:
        if (r13 == false) goto L67;
        r12 = zze(r12);
    L62:
        if (r4 >= r10.length) goto L67;
        if (r10[r4] == null) goto L66;
        r11[r4] = true;
    L66:
        r4 = r4 + 1;
        goto L62
    L16:
        if (this.zzD == false) goto L20;
        if (r3 != 0) goto L23;
    L21:
        r13 = true;
        goto L24
    L20:
        if (r12 != 0) goto L21;
        r12 = 0;
        goto L23
    }

    final int zzg(int r4, zzlj r5, zzin r6, int r7) {
        if (zzZ() == false) goto L5;
        return -3;
    L5:
        zzV(r4);
        int r8 = this.zzt[r4].zze(r5, r6, r7, this.zzL);
        if (r8 != (-3)) goto L8;
        zzW(r4);
    L8:
        return r8;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final zzxr zzh() {
        zzT();
        return this.zzy.zza;
    }

    final int zzi(int r4, long r5) {
        if (zzZ() == false) goto L5;
        return 0;
    L5:
        zzV(r4);
        zzxe r0 = this.zzt[r4];
        int r6 = r0.zzc(r5, this.zzL);
        r0.zzv(r6);
        if (r6 != 0) goto L9;
        zzW(r4);
        return 0;
    L9:
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzj(long r6, boolean r8) {
        if (this.zzq == true) goto L12;
        zzT();
        if (zzY() == true) goto L10;
        boolean[] r9 = this.zzy.zzc;
        int r0 = this.zzt.length;
        int r2 = 0;
    L8:
        if (r2 >= r0) goto L13;
        this.zzt[r2].zzj(r6, false, r9[r2]);
        r2 = r2 + 1;
        goto L8
    L13:
        return;
    L10:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzk() throws IOException {
        zzH();
        if (this.zzL == true) goto L5;
        return;
    L5:
        if (this.zzw == false) goto L8;
        return;
    L8:
        throw zzch.zza("Loading finished before preparation is complete.", null);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzl(zzvl r1, long r2) {
        this.zzr = r1;
        this.zzm.zze();
        zzX();
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final void zzm(long r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzo(zzlo r2) {
        if (this.zzL == true) goto L17;
        zzaai r3 = this.zzk;
        if (r3.zzk() == false) goto L7;
        return false;
    L7:
        if (this.zzJ == false) goto L9;
        return false;
    L9:
        if (this.zzw == true) goto L11;
    L12:
        boolean r0 = this.zzm.zze();
        if (r3.zzl() == true) goto L16;
        zzX();
        return true;
    L16:
        return r0;
    L11:
        if (this.zzF != 0) goto L12;
        return false;
    L17:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzp() {
        if (this.zzk.zzl() == true) goto L5;
        return false;
    L5:
        if (this.zzm.zzd() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaaa
    public final /* bridge */ /* synthetic */ zzaac zzu(zzaae r22, long r23, long r25, IOException r27, int r28) {
        zzwm r2 = (zzwm) r22;
        zzid r3 = zzwm.zze(r2);
        zzvf r14 = new zzvf(zzwm.zzb(r2), zzwm.zzd(r2), r3.zzh(), r3.zzi(), r23, r25, r3.zzg());
        zzwm.zzc(r2);
        int r4 = zzgd.zza;
        if ((r27 instanceof zzch) == false) goto L5;
    L19:
        long r7 = -9223372036854775807L;
    L21:
        if (r7 != (-9223372036854775807L)) goto L23;
        zzaac r5 = zzaai.zzd;
    L45:
        boolean r6 = true ^ r5.zzc();
        this.zzg.zzf(r14, new zzvk(1, -1, null, 0, null, zzgd.zzu(zzwm.zzc(r2)), zzgd.zzu(this.zzA)), r27, r6);
        if (r6 == false) goto L48;
        zzwm.zzb(r2);
    L48:
        return r5;
    L23:
        int r9 = zzQ();
        if (r9 <= this.zzK) goto L26;
        boolean r10 = true;
    L28:
        if (this.zzG == true) goto L43;
        zzaet r12 = this.zzz;
        if (r12 != null) goto L32;
    L34:
        boolean r8 = this.zzw;
        if (r8 == true) goto L37;
    L39:
        this.zzE = r8;
        this.zzH = 0;
        this.zzK = 0;
        zzxe[] r11 = this.zzt;
        int r13 = r11.length;
        int r15 = 0;
    L40:
        if (r15 >= r13) goto L42;
        r11[r15].zzp(false);
        r15 = r15 + 1;
        goto L40
    L42:
        zzwm.zzf(r2, 0, 0);
    L44:
        r5 = zzaai.zzb(r10, r7);
        goto L45
    L37:
        if (zzZ() == true) goto L39;
        this.zzJ = true;
        r5 = zzaai.zzc;
        goto L45
    L32:
        if (r12.zza() == (-9223372036854775807L)) goto L34;
    L43:
        this.zzK = r9;
        goto L44
    L26:
        r10 = false;
        goto L28
    L5:
        if ((r27 instanceof FileNotFoundException) == true) goto L19;
        if ((r27 instanceof zzhu) == true) goto L19;
        if ((r27 instanceof zzaah) == true) goto L19;
        Throwable r16 = r27;
    L11:
        if (r16 == null) goto L18;
        if ((r16 instanceof zzhc) == false) goto L17;
        if (((zzhc) r16).zza == 2008) goto L19;
    L17:
        r16 = r16.getCause();
        goto L11
    L18:
        r7 = Math.min((r28 - 1) * 1000, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        goto L21
    }

    final zzafa zzv() {
        return zzS(new zzwp(0, true));
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final zzafa zzw(int r2, int r3) {
        return zzS(new zzwp(r2, false));
    }
}
