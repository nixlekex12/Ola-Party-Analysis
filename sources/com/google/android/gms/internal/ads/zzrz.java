package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.impl.j30;
import com.inmobi.commons.core.configs.AdConfig;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrz implements zzqv {
    private static final Object zza = null;

    @Nullable
    @GuardedBy
    private static ExecutorService zzb;

    @GuardedBy
    private static int zzc;
    private zzrp zzA;
    private zzcl zzB;
    private boolean zzC;
    private long zzD;
    private long zzE;
    private long zzF;
    private long zzG;
    private int zzH;
    private boolean zzI;
    private boolean zzJ;
    private long zzK;
    private float zzL;

    @Nullable
    private ByteBuffer zzM;
    private int zzN;

    @Nullable
    private ByteBuffer zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private int zzT;
    private zzl zzU;

    @Nullable
    private zzpx zzV;
    private long zzW;
    private boolean zzX;
    private boolean zzY;

    @Nullable
    private Looper zzZ;
    private long zzaa;
    private long zzab;
    private Handler zzac;
    private final zzrn zzad;
    private final zzrd zzae;

    @Nullable
    private final Context zzd;
    private final zzra zze;
    private final zzsj zzf;
    private final zzgbc zzg;
    private final zzgbc zzh;
    private final zzeu zzi;
    private final zzqz zzj;
    private final ArrayDeque zzk;
    private zzrx zzl;
    private final zzrs zzm;
    private final zzrs zzn;
    private final zzrk zzo;

    @Nullable
    private zzpj zzp;

    @Nullable
    private zzqs zzq;

    @Nullable
    private zzrm zzr;
    private zzrm zzs;
    private zzdw zzt;

    @Nullable
    private AudioTrack zzu;
    private zzpp zzv;
    private zzpw zzw;

    @Nullable
    private zzrr zzx;
    private zzk zzy;

    @Nullable
    private zzrp zzz;

    static {
        zza = new Object();
    }

    /* synthetic */ zzrz(zzrl r9, zzry r10) {
        Context r11 = zzrl.zza(r9);
        this.zzd = r11;
        zzk r0 = zzk.zza;
        this.zzy = r0;
        if (r11 == null) goto L5;
        zzpp r2 = zzpp.zza;
        int r3 = zzgd.zza;
        zzpp r12 = zzpp.zzc(r11, r0, null);
    L6:
        this.zzv = r12;
        this.zzad = zzrl.zze(r9);
        int r13 = zzgd.zza;
        this.zzo = zzrl.zzc(r9);
        zzrd r14 = zzrl.zzf(r9);
        r14.getClass();
        this.zzae = r14;
        zzeu r15 = new zzeu(zzer.zza);
        this.zzi = r15;
        r15.zze();
        this.zzj = new zzqz(new zzru(this, null));
        zzra r16 = new zzra();
        this.zze = r16;
        zzsj r17 = new zzsj();
        this.zzf = r17;
        this.zzg = zzgbc.zzp(new zzed(), r16, r17);
        this.zzh = zzgbc.zzn(new zzsi());
        this.zzL = 1.0f;
        this.zzT = 0;
        this.zzU = new zzl(0, 0.0f);
        zzcl r1 = zzcl.zza;
        this.zzA = new zzrp(r1, 0, 0, null);
        this.zzB = r1;
        this.zzC = false;
        this.zzk = new ArrayDeque();
        this.zzm = new zzrs(100);
        this.zzn = new zzrs(100);
        return;
    L5:
        r12 = zzrl.zzb(r9);
        goto L6
    }

    static /* bridge */ /* synthetic */ long zzB(zzrz r2) {
        return r2.zzW;
    }

    static /* bridge */ /* synthetic */ long zzC(zzrz r2) {
        return r2.zzL();
    }

    static /* bridge */ /* synthetic */ long zzD(zzrz r2) {
        return r2.zzM();
    }

    static /* bridge */ /* synthetic */ AudioTrack zzE(zzrz r0) {
        return r0.zzu;
    }

    static /* bridge */ /* synthetic */ zzqs zzF(zzrz r0) {
        return r0.zzq;
    }

    public static /* synthetic */ void zzG(zzrz r5) {
        if (r5.zzab < 300000) goto L6;
        zzsf.zzah(((zzse) r5.zzq).zza, true);
        r5.zzab = 0;
        return;
    }

    static /* bridge */ /* synthetic */ void zzH(zzrz r0, boolean r1) {
        r0.zzR = true;
    }

    static /* synthetic */ void zzI(AudioTrack r2, final zzqs r3, Handler r4, final zzqp r5, zzeu r6) {
        r2.flush();     // Catch: Throwable -> L18
        r2.release();     // Catch: Throwable -> L18
        if (r3 != null) goto L6;
    L8:
        r6.zze();
        Object r7 = zza;
        monitor-enter(r7);
        int r8 = zzc - 1;     // Catch: Throwable -> L15
        zzc = r8;     // Catch: Throwable -> L15
        if (r8 != 0) goto L13;
        zzb.shutdown();     // Catch: Throwable -> L15
        zzb = null;     // Catch: Throwable -> L15
    L13:
        monitor-exit(r7);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L6:
        if (r4.getLooper().getThread().isAlive() == false) goto L8;
        r4.post(new zzrf(r3, r5));
    L18:
        th = move-exception;
        if (r3 != null) goto L21;
    L23:
        r6.zze();
        monitor-enter(zza);
        int r9 = zzc - 1;     // Catch: Throwable -> L30
        zzc = r9;     // Catch: Throwable -> L30
        if (r9 != 0) goto L28;
        zzb.shutdown();     // Catch: Throwable -> L30
        zzb = null;     // Catch: Throwable -> L30
    L28:
        throw th;
    L30:
        th = move-exception;
        throw th;
    L21:
        if (r4.getLooper().getThread().isAlive() == false) goto L23;
        r4.post(new zzrf(r3, r5));
        goto L23
    }

    static /* bridge */ /* synthetic */ boolean zzK(zzrz r0) {
        return r0.zzS;
    }

    private final long zzL() {
        zzrm r0 = this.zzs;
        if (r0.zzc != 0) goto L6;
        return this.zzD / ((long) r0.zzb);
    L6:
        return this.zzE;
    }

    private final long zzM() {
        zzrm r0 = this.zzs;
        if (r0.zzc != 0) goto L6;
        long r1 = this.zzF;
        long r3 = r0.zzd;
        int r2 = zzgd.zza;
        return ((r1 + r3) - 1) / r3;
    L6:
        return this.zzG;
    }

    private final AudioTrack zzN(zzrm r3) throws zzqr {
        return r3.zza(this.zzy, this.zzT);
    L4:
        e = move-exception;
        zzqs r0 = this.zzq;
        if (r0 == null) goto L9;
        r0.zza(e);
    L9:
        throw e;
    }

    private final void zzO(long r10) {
        if (zzaa() == false) goto L5;
        zzrn r0 = this.zzad;
        zzcl r1 = this.zzB;
        r0.zzc(r1);
    L6:
        zzcl r3 = r1;
        this.zzB = r3;
        if (zzaa() == false) goto L9;
        zzrn r2 = this.zzad;
        boolean r4 = this.zzC;
        r2.zzd(r4);
    L10:
        this.zzC = r4;
        ArrayDeque r5 = this.zzk;
        long r6 = Math.max(0, r10);
        zzrm r11 = this.zzs;
        r5.add(new zzrp(r3, r6, zzgd.zzs(zzM(), r11.zze), null));
        zzV();
        zzqs r12 = this.zzq;
        if (r12 == null) goto L14;
        boolean r13 = this.zzC;
        zzsf.zzae(((zzse) r12).zza).zzw(r13);
        return;
    L14:
        return;
    L9:
        r4 = false;
        goto L10
    L5:
        r1 = zzcl.zza;
        goto L6
    }

    private final void zzP() {
        if (this.zzs.zzc() == true) goto L5;
        return;
    L5:
        this.zzX = true;
    }

    private final void zzQ() {
        if (this.zzw == null) goto L5;
        return;
    L5:
        if (this.zzd == null) goto L9;
        this.zzZ = Looper.myLooper();
        zzpw r1 = new zzpw(this.zzd, new zzrh(this), this.zzy, this.zzV);
        this.zzw = r1;
        this.zzv = r1.zzc();
        return;
    }

    private final void zzR() {
        if (this.zzQ == true) goto L6;
        this.zzQ = true;
        this.zzj.zzb(zzM());
        this.zzu.stop();
        return;
    }

    private final void zzS(long r3) throws zzqu {
        if (this.zzt.zzh() == true) goto L5;
        ByteBuffer r0 = this.zzM;
        if (r0 != null) goto L20;
        r0 = zzdz.zza;
    L20:
        zzW(r0, r3);
        return;
    L5:
        if (this.zzt.zzg() == true) goto L16;
    L6:
        ByteBuffer r1 = this.zzt.zzb();
        if (r1.hasRemaining() == false) goto L11;
        zzW(r1, r3);
        if (r1.hasRemaining() == false) goto L6;
        return;
    L11:
        ByteBuffer r2 = this.zzM;
        if (r2 == null) goto L29;
        if (r2.hasRemaining() == false) goto L30;
        this.zzt.zze(this.zzM);
        goto L5
    L30:
        return;
    L29:
        return;
    }

    private final void zzT(zzcl r9) {
        zzrp r7 = new zzrp(r9, -9223372036854775807L, -9223372036854775807L, null);
        if (zzY() == false) goto L6;
        this.zzz = r7;
        return;
    L6:
        this.zzA = r7;
    }

    private final void zzU() {
        if (zzY() == true) goto L5;
        return;
    L5:
        int r0 = zzgd.zza;
        this.zzu.setVolume(this.zzL);
    }

    private final void zzV() {
        zzdw r0 = this.zzs.zzi;
        this.zzt = r0;
        r0.zzc();
    }

    private final void zzW(ByteBuffer r8, long r9) throws zzqu {
        if (r8.hasRemaining() == false) goto L60;
        ByteBuffer r10 = this.zzO;
        boolean r11 = false;
        if (r10 == null) goto L11;
        if (r10 != r8) goto L9;
        boolean r12 = true;
    L10:
        zzeq.zzd(r12);
    L12:
        int r13 = r8.remaining();
        int r1 = zzgd.zza;
        int r2 = this.zzu.write(r8, r13, 1);
        this.zzW = SystemClock.elapsedRealtime();
        if (r2 < 0) goto L15;
        this.zzn.zza();
        if (zzZ(this.zzu) == true) goto L38;
    L48:
        int r3 = this.zzs.zzc;
        if (r3 != 0) goto L51;
        this.zzF += (long) r2;
    L51:
        if (r2 != r13) goto L59;
        if (r3 != 0) goto L54;
    L57:
        this.zzO = null;
        return;
    L54:
        if (r8 != this.zzM) goto L56;
        r11 = true;
    L56:
        zzeq.zzf(r11);
        this.zzG += ((long) this.zzH) * ((long) this.zzN);
        goto L57
    L59:
        return;
    L38:
        if (this.zzG <= 0) goto L41;
        this.zzY = false;
    L41:
        if (this.zzS == false) goto L48;
        zzqs r4 = this.zzq;
        if (r4 == null) goto L48;
        if (r2 >= r13) goto L48;
        zzsf r5 = ((zzse) r4).zza;
        if (zzsf.zzad(r5) == null) goto L48;
        zzsf.zzad(r5).zza();
        goto L48
    L15:
        if (zzgd.zza < 24) goto L19;
        if (r2 != (-6)) goto L19;
    L21:
        if (zzM() <= 0) goto L24;
    L22:
        r11 = true;
    L26:
        zzqu r14 = new zzqu(r2, this.zzs.zza, r11);
        zzqs r15 = this.zzq;
        if (r15 == null) goto L30;
        r15.zza(r14);
    L30:
        if (r14.zzb == true) goto L33;
        this.zzn.zzb(r14);
        return;
    L33:
        this.zzv = zzpp.zza;
        throw r14;
    L24:
        if (zzZ(this.zzu) == false) goto L26;
        zzP();
    L19:
        if (r2 != (-32)) goto L26;
    L9:
        r12 = false;
        goto L10
    L11:
        this.zzO = r8;
        int r16 = zzgd.zza;
        goto L12
    }

    private final boolean zzX() throws zzqu {
        if (this.zzt.zzh() == true) goto L11;
        ByteBuffer r0 = this.zzO;
        if (r0 != null) goto L7;
        return true;
    L7:
        zzW(r0, Long.MIN_VALUE);
        if (this.zzO != null) goto L10;
        return true;
    L10:
        return false;
    L11:
        this.zzt.zzd();
        zzS(Long.MIN_VALUE);
        if (this.zzt.zzg() == false) goto L21;
        ByteBuffer r1 = this.zzO;
        if (r1 != null) goto L16;
        return true;
    L16:
        if (r1.hasRemaining() == true) goto L22;
        return true;
    L22:
        return false;
    L21:
        return false;
    }

    private final boolean zzY() {
        if (this.zzu == null) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean zzZ(AudioTrack r2) {
        if (zzgd.zza >= 29) goto L5;
        return false;
    L5:
        if (j30.a(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private final boolean zzaa() {
        zzrm r0 = this.zzs;
        if (r0.zzc != 0) goto L6;
        int r1 = r0.zza.zzC;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final boolean zzA(zzan r1) {
        if (zza(r1) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final void zzJ(zzpp r3) {
        if (this.zzZ != Looper.myLooper()) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        if (r3.equals(this.zzv) == true) goto L12;
        this.zzv = r3;
        zzqs r4 = this.zzq;
        if (r4 == null) goto L13;
        zzsf.zzai(((zzse) r4).zza);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final int zza(zzan r5) {
        zzQ();
        if ("audio/raw".equals(r5.zzn) == false) goto L13;
        boolean r0 = zzgd.zzK(r5.zzC);
        int r6 = r5.zzC;
        if (r0 == true) goto L8;
        zzfk.zzf("DefaultAudioSink", "Invalid PCM encoding: " + r6);
        return 0;
    L8:
        if (r6 == 2) goto L11;
        return 1;
    L11:
        return 2;
    L13:
        if (this.zzv.zzb(r5, this.zzy) == null) goto L15;
        return 2;
    L15:
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final long zzb(boolean r7) {
        if (zzY() == true) goto L5;
        return Long.MIN_VALUE;
    L5:
        if (this.zzJ == true) goto L31;
        long r0 = Math.min(this.zzj.zza(r7), zzgd.zzs(zzM(), this.zzs.zze));
    L9:
        if (this.zzk.isEmpty() == true) goto L13;
        if (r0 < ((zzrp) this.zzk.getFirst()).zzc) goto L13;
        this.zzA = (zzrp) this.zzk.remove();
    L13:
        zzrp r8 = this.zzA;
        long r2 = r0 - r8.zzc;
        if (r8.zza.equals(zzcl.zza) == false) goto L17;
        long r1 = this.zzA.zzb + r2;
    L20:
        long r3 = this.zzad.zzb();
        long r4 = r1 + zzgd.zzs(r3, this.zzs.zze);
        long r5 = this.zzaa;
        if (r3 <= r5) goto L26;
        long r6 = zzgd.zzs(r3 - r5, this.zzs.zze);
        this.zzaa = r3;
        this.zzab += r6;
        if (this.zzac != null) goto L25;
        this.zzac = new Handler(Looper.myLooper());
    L25:
        this.zzac.removeCallbacksAndMessages(null);
        this.zzac.postDelayed(new zzrg(this), 100);
    L26:
        return r4;
    L17:
        if (this.zzk.isEmpty() == false) goto L19;
        r1 = this.zzad.zza(r2) + this.zzA.zzb;
        goto L20
    L19:
        zzrp r9 = (zzrp) this.zzk.getFirst();
        r1 = r9.zzb - zzgd.zzp(r9.zzc - r0, this.zzA.zza.zzc);
        goto L20
    L31:
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final zzcl zzc() {
        return this.zzB;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final zzqa zzd(zzan r3) {
        if (this.zzX == false) goto L7;
        return zzqa.zza;
    L7:
        return this.zzae.zza(r3, this.zzy);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zze(zzan r19, int r20, @Nullable int[] r21) throws zzqq {
        zzQ();
        if ("audio/raw".equals(r19.zzn) == false) goto L13;
        zzeq.zzd(zzgd.zzK(r19.zzC));
        int r0 = zzgd.zzm(r19.zzC, r19.zzA);
        zzgaz r5 = new zzgaz();
        r5.zzh(this.zzg);
        r5.zzg(this.zzad.zze());
        zzdw r6 = new zzdw(r5.zzi());
        if (r6.equals(this.zzt) == false) goto L7;
        r6 = this.zzt;
    L7:
        this.zzf.zzq(r19.zzD, r19.zzE);
        this.zze.zzo(r21);
        zzdx r7 = r6.zza(new zzdx(r19.zzB, r19.zzA, r19.zzC));     // Catch: zzdy -> L10
        int r8 = r7.zzd;
        int r9 = r7.zzb;
        int r10 = r7.zzc;
        int r11 = zzgd.zzh(r10);
        zzdw r12 = r6;
        int r13 = zzgd.zzm(r8, r10);
        int r14 = 0;
    L17:
        if (r8 == 0) goto L55;
        if (r11 == 0) goto L53;
        int r15 = r19.zzj;
        if ("audio/vnd.dts.hd;profile=lbr".equals(r19.zzn) == false) goto L23;
        if (r15 != (-1)) goto L23;
        r15 = 768000;
    L23:
        int r16 = AudioTrack.getMinBufferSize(r9, r11, r8);
        if (r16 == (-2)) goto L26;
        boolean r17 = true;
    L27:
        zzeq.zzf(r17);
        if (r13 == (-1)) goto L30;
        int r18 = r13;
    L31:
        int r110 = 250000;
        if (r14 != 0) goto L34;
        int r2 = Math.max(zzsb.zza(250000, r9, r18), Math.min(r16 * 4, zzsb.zza(750000, r9, r18)));
    L46:
        int r111 = (((Math.max(r16, r2) + r18) - 1) / r18) * r18;
        this.zzX = false;
        zzrm r112 = new zzrm(r19, r0, r14, r13, r9, r11, r8, r111, r12, false, false, false);
        if (zzY() == false) goto L50;
        this.zzr = r112;
        return;
    L50:
        this.zzs = r112;
        return;
    L34:
        if (r14 != 1) goto L36;
        r2 = zzgea.zzb((((long) zzsb.zzb(r8)) * 50000000) / 1000000);
        goto L46
    L36:
        if (r8 != 5) goto L38;
        r110 = 500000;
    L40:
        if (r15 == (-1)) goto L42;
        int r3 = zzgds.zza(r15, 8, RoundingMode.CEILING);
    L43:
        r2 = zzgea.zzb((((long) r110) * ((long) r3)) / 1000000);
        goto L46
    L42:
        r3 = zzsb.zzb(r8);
        goto L43
    L38:
        if (r8 != 8) goto L40;
        r110 = 1000000;
        r8 = 8;
        goto L40
    L30:
        r18 = 1;
        goto L31
    L26:
        r17 = false;
        goto L27
    L53:
        throw new zzqq("Invalid output channel config (mode=" + r14 + ") for: " + String.valueOf(r19), r19);
    L55:
        throw new zzqq("Invalid output encoding (mode=" + r14 + ") for: " + String.valueOf(r19), r19);
    L10:
        e = move-exception;
        throw new zzqq(e, r19);
    L13:
        zzdw r1 = new zzdw(zzgbc.zzm());
        int r22 = r19.zzB;
        zzqa r23 = zzqa.zza;
        Pair r24 = this.zzv.zzb(r19, this.zzy);
        if (r24 == null) goto L57;
        r8 = ((Integer) r24.first).intValue();
        r12 = r1;
        r9 = r22;
        r11 = ((Integer) r24.second).intValue();
        r0 = -1;
        r14 = 2;
        r13 = -1;
        goto L17
    L57:
        throw new zzqq("Unable to configure passthrough for: ".concat(String.valueOf(r19)), r19);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzf() {
        if (zzY() == false) goto L29;
        this.zzD = 0;
        this.zzE = 0;
        this.zzF = 0;
        this.zzG = 0;
        this.zzY = false;
        this.zzH = 0;
        this.zzA = new zzrp(this.zzB, 0, 0, null);
        this.zzK = 0;
        this.zzz = null;
        this.zzk.clear();
        this.zzM = null;
        this.zzN = 0;
        this.zzO = null;
        this.zzQ = false;
        this.zzP = false;
        this.zzR = false;
        this.zzf.zzp();
        zzV();
        if (this.zzj.zzh() == false) goto L8;
        this.zzu.pause();
    L8:
        if (zzZ(this.zzu) == false) goto L10;
        zzrx r0 = this.zzl;
        r0.getClass();
        r0.zzb(this.zzu);
    L10:
        int r1 = zzgd.zza;
        final zzqp r8 = this.zzs.zzb();
        zzrm r2 = this.zzr;
        if (r2 == null) goto L13;
        this.zzs = r2;
        this.zzr = null;
    L13:
        this.zzj.zzc();
        if (zzgd.zza < 24) goto L18;
        zzrr r3 = this.zzx;
        if (r3 == null) goto L18;
        r3.zzb();
        this.zzx = null;
    L18:
        final AudioTrack r5 = this.zzu;
        final zzeu r9 = this.zzi;
        final zzqs r6 = this.zzq;
        r9.zzc();
        final Handler r7 = new Handler(Looper.myLooper());
        Object r4 = zza;
        monitor-enter(r4);
    L26:
        th = move-exception;
        throw th;
    L21:
        if (zzb != null) goto L23;
        zzb = zzgd.zzE("ExoPlayer:AudioTrackReleaseThread");     // Catch: Throwable -> L26
    L23:
        zzc++;     // Catch: Throwable -> L26
        zzb.execute(new zzre(r5, r6, r7, r8, r9));     // Catch: Throwable -> L26
        monitor-exit(r4);     // Catch: Throwable -> L26
        this.zzu = null;
    L29:
        this.zzn.zza();
        this.zzm.zza();
        this.zzaa = 0;
        this.zzab = 0;
        Handler r10 = this.zzac;
        if (r10 == null) goto L35;
        r10.removeCallbacksAndMessages(null);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzg() {
        this.zzI = true;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzh() {
        this.zzS = false;
        if (zzY() == true) goto L5;
        return;
    L5:
        if (this.zzj.zzk() == false) goto L7;
    L8:
        this.zzu.pause();
        return;
    L7:
        if (zzZ(this.zzu) == true) goto L8;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzi() {
        this.zzS = true;
        if (zzY() == false) goto L6;
        this.zzj.zzf();
        this.zzu.play();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzj() throws zzqu {
        if (this.zzP == false) goto L5;
        return;
    L5:
        if (zzY() == true) goto L7;
        return;
    L7:
        if (zzX() == false) goto L12;
        zzR();
        this.zzP = true;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzk() {
        zzpw r0 = this.zzw;
        if (r0 == null) goto L6;
        r0.zzi();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzl() {
        zzf();
        zzgbc r0 = this.zzg;
        int r1 = r0.size();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        ((zzdz) r0.get(r3)).zzf();
        r3 = r3 + 1;
        goto L3
    L5:
        zzgbc r2 = this.zzh;
        int r4 = r2.size();
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L8;
        ((zzdz) r2.get(r5)).zzf();
        r5 = r5 + 1;
        goto L6
    L8:
        zzdw r6 = this.zzt;
        if (r6 == null) goto L11;
        r6.zzf();
    L11:
        this.zzS = false;
        this.zzX = false;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzm(zzk r2) {
        if (this.zzy.equals(r2) == false) goto L5;
        return;
    L5:
        this.zzy = r2;
        zzpw r0 = this.zzw;
        if (r0 == null) goto L8;
        r0.zzg(r2);
    L8:
        zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzn(int r2) {
        if (this.zzT == r2) goto L6;
        this.zzT = r2;
        zzf();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzo(zzl r2) {
        if (this.zzU.equals(r2) == false) goto L6;
        return;
    L6:
        if (this.zzu == null) goto L8;
        int r0 = this.zzU.zza;
    L8:
        this.zzU = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzp(zzer r2) {
        this.zzj.zze(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzq(zzqs r1) {
        this.zzq = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    @RequiresApi
    public final void zzr(int r1, int r2) {
        AudioTrack r3 = this.zzu;
        if (r3 == null) goto L6;
        zzZ(r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzs(zzcl r6) {
        this.zzB = new zzcl(Math.max(0.1f, Math.min(r6.zzc, 8.0f)), Math.max(0.1f, Math.min(r6.zzd, 8.0f)));
        zzT(r6);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzt(@Nullable zzpj r1) {
        this.zzp = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    @RequiresApi
    public final void zzu(@Nullable AudioDeviceInfo r2) {
        if (r2 != null) goto L4;
        zzpx r0 = null;
    L5:
        this.zzV = r0;
        zzpw r1 = this.zzw;
        if (r1 == null) goto L8;
        r1.zzh(r2);
    L8:
        AudioTrack r3 = this.zzu;
        if (r3 == null) goto L12;
        zzri.zza(r3, this.zzV);
        return;
    L12:
        return;
    L4:
        r0 = new zzpx(r2);
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzv(boolean r1) {
        this.zzC = r1;
        zzT(this.zzB);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zzw(float r2) {
        if (this.zzL == r2) goto L6;
        this.zzL = r2;
        zzU();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzqv
    public final boolean zzx(ByteBuffer r28, long r29, int r31) throws zzqr, zzqu {
        ByteBuffer r0 = this.zzM;
        if (r0 == null) goto L7;
        if (r28 == r0) goto L7;
        boolean r1 = false;
    L8:
        zzeq.zzd(r1);
        if (this.zzr == null) goto L34;
        if (zzX() == true) goto L13;
        return false;
    L13:
        zzrm r2 = this.zzr;
        zzrm r9 = this.zzs;
        if (r9.zzc == r2.zzc) goto L16;
    L28:
        zzR();
        if (zzy() == false) goto L31;
        return false;
    L31:
        zzf();
    L32:
        zzO(r29);
        goto L34
    L16:
        if (r9.zzg != r2.zzg) goto L28;
        if (r9.zze != r2.zze) goto L28;
        if (r9.zzf != r2.zzf) goto L28;
        if (r9.zzd != r2.zzd) goto L28;
        this.zzs = r2;
        this.zzr = null;
        AudioTrack r3 = this.zzu;
        if (r3 == null) goto L32;
        if (zzZ(r3) == false) goto L32;
        boolean r4 = this.zzs.zzk;
    L34:
        if (zzY() == false) goto L204;
    L79:
        this.zzm.zza();
        if (this.zzJ == false) goto L85;
        this.zzK = Math.max(0, r29);
        this.zzI = false;
        this.zzJ = false;
        zzO(r29);
        if (this.zzS == false) goto L85;
        zzi();
    L85:
        if (this.zzj.zzj(zzM()) == true) goto L89;
        return false;
    L89:
        if (this.zzM == null) goto L91;
    L185:
        zzS(r29);
        if (this.zzM.hasRemaining() == true) goto L190;
        this.zzM = null;
        this.zzN = 0;
        return true;
    L190:
        if (this.zzj.zzi(zzM()) == false) goto L193;
        zzfk.zzf("DefaultAudioSink", "Resetting stalled audio track");
        zzf();
        return true;
    L193:
        return false;
    L91:
        if (r28.order() != ByteOrder.LITTLE_ENDIAN) goto L93;
        boolean r5 = true;
    L94:
        zzeq.zzd(r5);
        if (r28.hasRemaining() == true) goto L98;
        return true;
    L98:
        zzrm r6 = this.zzs;
        if (r6.zzc == 0) goto L156;
        if (this.zzH != 0) goto L156;
        int r7 = r6.zzg;
        switch(r7) {
            case 5: goto L150;
            case 6: goto L150;
            case 7: goto L130;
            case 8: goto L130;
            case 9: goto L125;
            case 10: goto L124;
            case 11: goto L123;
            case 12: goto L123;
            case 13: goto L105;
            case 14: goto L109;
            case 15: goto L108;
            case 16: goto L124;
            case 17: goto L107;
            case 18: goto L150;
            case 19: goto L105;
            case 20: goto L106;
            default: goto L105;
        };
    L106:
        int r8 = zzaep.zzb(r28);
    L127:
        boolean r10 = true;
    L151:
        this.zzH = r8;
        if (r8 != 0) goto L156;
        return r10;
    L107:
        int r11 = zzacw.zza;
        byte[] r12 = new byte[16];
        int r13 = r28.position();
        r28.get(r12);
        r28.position(r13);
        r8 = zzacw.zza(new zzft(r12, 16)).zzc;
        goto L127
    L108:
        r8 = 512;
        goto L127
    L109:
        int r14 = zzact.zza;
        int r15 = r28.position();
        int r16 = r28.limit() - 10;
        int r17 = r15;
    L110:
        if (r17 > r16) goto L115;
        if ((zzgd.zzi(r28, r17 + 4) & (-2)) == (-126718022)) goto L113;
        r17 = r17 + 1;
        goto L110
    L113:
        int r18 = r17 - r15;
    L116:
        if (r18 != (-1)) goto L118;
        r8 = 0;
        goto L127
    L118:
        boolean r19 = r28.get((r28.position() + r18) + 7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r20 = r28.position() + r18;
        if (r19 != 187) goto L121;
        int r21 = 9;
    L122:
        r8 = (40 << ((r28.get(r20 + r21) >> 4) & 7)) * 16;
        goto L127
    L121:
        r21 = 8;
        goto L122
    L115:
        r18 = -1;
        goto L116
    L123:
        r8 = 2048;
    L124:
        r8 = Segment.SHARE_MINIMUM;
        goto L127
    L125:
        r8 = zzaeo.zzc(zzgd.zzi(r28, r28.position()));
        if (r8 != (-1)) goto L127;
        throw new IllegalArgumentException();
    L130:
        int r22 = zzadr.zza;
        if (r28.getInt(0) != (-233094848)) goto L133;
        r10 = true;
        r8 = Segment.SHARE_MINIMUM;
        goto L151
    L133:
        if (r28.getInt(0) == (-398277519)) goto L124;
        if (r28.getInt(0) != 622876772) goto L138;
        r8 = 4096;
        goto L127
    L138:
        int r23 = r28.position();
        byte r110 = r28.get(r23);
        if (r110 == (-2)) goto L147;
        if (r110 == (-1)) goto L144;
        if (r110 == 31) goto L143;
        int r24 = (r28.get(r23 + 4) & 1) << 6;
        int r25 = r28.get(r23 + 5) & 252;
        int r26 = 2;
    L146:
        int r27 = (r25 >> r26) | r24;
        r10 = true;
    L148:
        r8 = (r27 + (r10 ? 1 : 0)) * 32;
        goto L151
    L143:
        r26 = 2;
        r24 = (r28.get(r23 + 5) & 7) << 4;
        int r30 = r23 + 6;
    L145:
        r25 = r28.get(r30) & 60;
        goto L146
    L144:
        r26 = 2;
        r24 = (r28.get(r23 + 4) & 7) << 4;
        r30 = r23 + 7;
        goto L145
    L147:
        r10 = true;
        r27 = ((r28.get(r23 + 5) & 1) << 6) | ((r28.get(r23 + 4) & 252) >> 2);
        goto L148
    L150:
        r10 = true;
        r8 = zzact.zza(r28);
        goto L151
    L105:
        throw new IllegalStateException("Unexpected audio encoding: " + r7);
    L156:
        if (this.zzz != null) goto L158;
    L162:
        long r32 = this.zzK + zzgd.zzs(zzL() - this.zzf.zzo(), this.zzs.zza.zzB);
        if (this.zzI == true) goto L171;
        if (Math.abs(r32 - r29) <= 200000) goto L171;
        zzqs r33 = this.zzq;
        if (r33 == null) goto L169;
        r33.zza(new zzqt(r29, r32));
    L169:
        this.zzI = true;
    L171:
        if (this.zzI == false) goto L181;
        if (zzX() == true) goto L175;
        return false;
    L175:
        long r34 = r29 - r32;
        this.zzK += r34;
        this.zzI = false;
        zzO(r29);
        zzqs r35 = this.zzq;
        if (r35 == null) goto L181;
        if (r34 == 0) goto L181;
        ((zzse) r35).zza.zzao();
    L181:
        if (this.zzs.zzc != 0) goto L183;
        this.zzD += (long) r28.remaining();
    L184:
        this.zzM = r28;
        this.zzN = r31;
        goto L185
    L183:
        this.zzE += ((long) this.zzH) * ((long) r31);
        goto L184
    L158:
        if (zzX() == true) goto L161;
        return false;
    L161:
        zzO(r29);
        this.zzz = null;
        goto L162
    L93:
        r5 = false;
        goto L94
    L204:
    L198:
        e = move-exception;
        if (e.zzb == true) goto L203;
        this.zzm.zzb(e);
        return false;
    L203:
        throw e;
    L37:
        if (this.zzi.zzd() == true) goto L205;
        return false;
    L205:
        zzrm r36 = this.zzs;     // Catch: zzqr -> L43
        r36.getClass();
        AudioTrack r37 = zzN(r36);     // Catch: zzqr -> L43
    L49:
        this.zzu = r37;     // Catch: zzqr -> L198
        if (zzZ(r37) == false) goto L55;
        AudioTrack r38 = this.zzu;     // Catch: zzqr -> L198
        if (this.zzl != null) goto L54;
        this.zzl = new zzrx(this);     // Catch: zzqr -> L198
    L54:
        this.zzl.zza(r38);     // Catch: zzqr -> L198
        boolean r39 = this.zzs.zzk;     // Catch: zzqr -> L198
    L55:
        int r40 = zzgd.zza;     // Catch: zzqr -> L198
        if (r40 < 31) goto L60;
        zzpj r41 = this.zzp;     // Catch: zzqr -> L198
        if (r41 == null) goto L60;
        zzrj.zza(this.zzu, r41);     // Catch: zzqr -> L198
    L60:
        this.zzT = this.zzu.getAudioSessionId();     // Catch: zzqr -> L198
        zzqz r111 = this.zzj;     // Catch: zzqr -> L198
        AudioTrack r112 = this.zzu;     // Catch: zzqr -> L198
        zzrm r42 = this.zzs;     // Catch: zzqr -> L198
        if (r42.zzc != 2) goto L63;
        boolean r113 = true;
    L64:
        r111.zzd(r112, r113, r42.zzg, r42.zzd, r42.zzh);     // Catch: zzqr -> L198
        zzU();     // Catch: zzqr -> L198
        int r43 = this.zzU.zza;     // Catch: zzqr -> L198
        zzpx r44 = this.zzV;     // Catch: zzqr -> L198
        if (r44 == null) goto L72;
        if (r40 < 23) goto L72;
        zzri.zza(this.zzu, r44);     // Catch: zzqr -> L198
        zzpw r45 = this.zzw;     // Catch: zzqr -> L198
        if (r45 == null) goto L72;
        r45.zzh(this.zzV.zza);     // Catch: zzqr -> L198
    L72:
        if (r40 < 24) goto L76;
        zzpw r46 = this.zzw;     // Catch: zzqr -> L198
        if (r46 == null) goto L76;
        this.zzx = new zzrr(this.zzu, r46);     // Catch: zzqr -> L198
    L76:
        this.zzJ = true;     // Catch: zzqr -> L198
        zzqs r47 = this.zzq;     // Catch: zzqr -> L198
        if (r47 == null) goto L79;
        zzsf.zzae(((zzse) r47).zza).zzc(this.zzs.zzb());     // Catch: zzqr -> L198
        goto L79
    L63:
        r113 = false;
        goto L64
    L43:
        e = move-exception;
        zzrm r48 = this.zzs;     // Catch: zzqr -> L198
        if (r48.zzh <= 1000000) goto L196;
        zzrm r114 = new zzrm(r48.zza, r48.zzb, r48.zzc, r48.zzd, r48.zze, r48.zzf, r48.zzg, 1000000, r48.zzi, false, false, false);     // Catch: zzqr -> L198
        r37 = zzN(r114);     // Catch: zzqr -> L194
        this.zzs = r114;     // Catch: zzqr -> L194
    L194:
        e = move-exception;
        e.addSuppressed(e);     // Catch: zzqr -> L198
    L196:
        zzP();     // Catch: zzqr -> L198
        throw e;     // Catch: zzqr -> L198
    L7:
        r1 = true;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final boolean zzy() {
        if (zzY() == true) goto L5;
        return false;
    L5:
        if (zzgd.zza < 29) goto L11;
        if (j30.a(this.zzu) == false) goto L11;
        if (this.zzR == false) goto L11;
        return false;
    L11:
        if (this.zzj.zzg(zzM()) == false) goto L17;
        return true;
    L17:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final boolean zzz() {
        if (zzY() == true) goto L5;
    L10:
        return true;
    L5:
        if (this.zzP == true) goto L7;
        return false;
    L7:
        if (zzy() == false) goto L10;
        return false;
    }
}
