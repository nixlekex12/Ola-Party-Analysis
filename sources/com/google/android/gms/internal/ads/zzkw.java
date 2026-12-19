package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
final class zzkw extends zzm implements zzjr {
    public static final /* synthetic */ int zzd = 0;
    private final zzmw zzA;
    private final long zzB;
    private int zzC;
    private int zzD;
    private boolean zzE;
    private int zzF;
    private zzmr zzG;
    private zzcp zzH;
    private zzca zzI;
    private zzca zzJ;

    @Nullable
    private zzan zzK;

    @Nullable
    private zzan zzL;

    @Nullable
    private Object zzM;

    @Nullable
    private Surface zzN;
    private int zzO;
    private zzfv zzP;

    @Nullable
    private zzix zzQ;

    @Nullable
    private zzix zzR;
    private int zzS;
    private zzk zzT;
    private float zzU;
    private boolean zzV;
    private zzek zzW;
    private boolean zzX;
    private boolean zzY;
    private zzaa zzZ;
    private zzdv zzaa;
    private zzca zzab;
    private zzmg zzac;
    private int zzad;
    private long zzae;
    private final zzjs zzaf;
    private zzxi zzag;
    final zzzn zzb;
    final zzcp zzc;
    private final zzeu zze;
    private final Context zzf;
    private final zzct zzg;
    private final zzmn[] zzh;
    private final zzzm zzi;
    private final zzfb zzj;
    private final zzlh zzk;
    private final zzfh zzl;
    private final CopyOnWriteArraySet zzm;
    private final zzcz zzn;
    private final List zzo;
    private final boolean zzp;
    private final zzvn zzq;
    private final zzmx zzr;
    private final Looper zzs;
    private final zzzu zzt;
    private final zzer zzu;
    private final zzks zzv;
    private final zzku zzw;
    private final zzir zzx;
    private final zziv zzy;
    private final zzmv zzz;

    static {
        zzbv.zzb("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.gms.internal.ads.zzmx, com.google.android.gms.internal.ads.zzzt, java.lang.Object] */
    @SuppressLint({"HandlerLeak"})
    public zzkw(zzjq r42, @Nullable zzct r43) {
        zzeu r3 = new zzeu(zzer.zza);
        this.zze = r3;
        zzfk.zze("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.0-alpha01] [" + zzgd.zze + "]");     // Catch: Throwable -> L17
        Context r4 = r42.zza.getApplicationContext();     // Catch: Throwable -> L17
        this.zzf = r4;     // Catch: Throwable -> L17
        ?? r5 = r42.zzh.apply(r42.zzb);     // Catch: Throwable -> L17
        this.zzr = r5;     // Catch: Throwable -> L17
        this.zzT = r42.zzj;     // Catch: Throwable -> L17
        this.zzO = r42.zzk;     // Catch: Throwable -> L17
        this.zzV = false;     // Catch: Throwable -> L17
        this.zzB = r42.zzo;     // Catch: Throwable -> L17
        zzks r15 = new zzks(this, null);     // Catch: Throwable -> L17
        this.zzv = r15;     // Catch: Throwable -> L17
        zzku r7 = new zzku(null == true ? 1 : 0);     // Catch: Throwable -> L17
        this.zzw = r7;     // Catch: Throwable -> L17
        Handler r14 = new Handler(r42.zzi);     // Catch: Throwable -> L17
        zzmn[] r9 = ((zzjj) r42.zzc).zza.zza(r14, r15, r15, r15, r15);     // Catch: Throwable -> L17
        this.zzh = r9;     // Catch: Throwable -> L17
        int r10 = r9.length;     // Catch: Throwable -> L17
        zzzm r12 = (zzzm) r42.zze.zza();     // Catch: Throwable -> L17
        this.zzi = r12;     // Catch: Throwable -> L17
        this.zzq = zzjq.zza(((zzjk) r42.zzd).zza);     // Catch: Throwable -> L17
        zzzy r11 = zzzy.zzg(((zzjn) r42.zzg).zza);     // Catch: Throwable -> L17
        this.zzt = r11;     // Catch: Throwable -> L17
        this.zzp = r42.zzl;     // Catch: Throwable -> L17
        this.zzG = r42.zzm;     // Catch: Throwable -> L17
        Looper r13 = r42.zzi;     // Catch: Throwable -> L17
        this.zzs = r13;     // Catch: Throwable -> L17
        zzer r16 = r42.zzb;     // Catch: Throwable -> L17
        this.zzu = r16;     // Catch: Throwable -> L17
        this.zzg = r43;     // Catch: Throwable -> L17
        zzfh r17 = new zzfh(r13, r16, new zzkm(this));     // Catch: Throwable -> L17
        this.zzl = r17;     // Catch: Throwable -> L17
        CopyOnWriteArraySet r8 = new CopyOnWriteArraySet();     // Catch: Throwable -> L17
        this.zzm = r8;     // Catch: Throwable -> L17
        this.zzo = new ArrayList();     // Catch: Throwable -> L17
        this.zzag = new zzxi(0);     // Catch: Throwable -> L17
        int r18 = r9.length;     // Catch: Throwable -> L17
        zzzn r6 = new zzzn(new zzmq[2], new zzzg[2], zzdp.zza, null);     // Catch: Throwable -> L17
        this.zzb = r6;     // Catch: Throwable -> L17
        this.zzn = new zzcz();     // Catch: Throwable -> L17
        zzcn r19 = new zzcn();     // Catch: Throwable -> L17
        r19.zzc(new int[]{1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32});     // Catch: Throwable -> L17
        r12.zzn();     // Catch: Throwable -> L17
        r19.zzd(29, true);     // Catch: Throwable -> L17
        r19.zzd(23, false);     // Catch: Throwable -> L17
        r19.zzd(25, false);     // Catch: Throwable -> L17
        r19.zzd(33, false);     // Catch: Throwable -> L17
        r19.zzd(26, false);     // Catch: Throwable -> L17
        r19.zzd(34, false);     // Catch: Throwable -> L17
        zzcp r20 = r19.zze();     // Catch: Throwable -> L17
        this.zzc = r20;     // Catch: Throwable -> L17
        zzcn r110 = new zzcn();     // Catch: Throwable -> L17
        r110.zzb(r20);     // Catch: Throwable -> L17
        r110.zza(4);     // Catch: Throwable -> L17
        r110.zza(10);     // Catch: Throwable -> L17
        this.zzH = r110.zze();     // Catch: Throwable -> L17
        this.zzj = r16.zzb(r13, null);     // Catch: Throwable -> L17
        zzjs r111 = new zzjs(this);     // Catch: Throwable -> L17
        this.zzaf = r111;     // Catch: Throwable -> L17
        this.zzac = zzmg.zzg(r6);     // Catch: Throwable -> L17
        r5.zzR(r43, r13);     // Catch: Throwable -> L17
        if (zzgd.zza >= 31) goto L7;
        zzpj r2 = new zzpj(r42.zzr);     // Catch: Throwable -> L17
    L8:
        this.zzk = new zzlh(r9, r12, r6, (zzlk) r42.zzf.zza(), r11, 0, false, r5, this.zzG, r42.zzs, r42.zzn, false, r13, r16, r111, r2, null);     // Catch: Throwable -> L17
        this.zzU = 1.0f;     // Catch: Throwable -> L17
        zzca r21 = zzca.zza;     // Catch: Throwable -> L17
        this.zzI = r21;     // Catch: Throwable -> L17
        this.zzJ = r21;     // Catch: Throwable -> L17
        this.zzab = r21;     // Catch: Throwable -> L17
        int r22 = -1;
        this.zzad = -1;     // Catch: Throwable -> L17
        AudioManager r23 = (AudioManager) r4.getSystemService("audio");     // Catch: Throwable -> L17
        if (r23 == null) goto L12;
        r22 = r23.generateAudioSessionId();     // Catch: Throwable -> L17
    L12:
        this.zzS = r22;     // Catch: Throwable -> L17
        this.zzW = zzek.zza;     // Catch: Throwable -> L17
        this.zzX = true;     // Catch: Throwable -> L17
        r5.getClass();
        r17.zzb(r5);     // Catch: Throwable -> L17
        r11.zze(new Handler(r13), r5);     // Catch: Throwable -> L17
        r8.add(r15);     // Catch: Throwable -> L17
        this.zzx = new zzir(r42.zza, r14, r15);     // Catch: Throwable -> L17
        this.zzy = new zziv(r42.zza, r14, r15);     // Catch: Throwable -> L17
        zzgd.zzG(null, null);     // Catch: Throwable -> L17
        this.zzz = new zzmv(r42.zza);     // Catch: Throwable -> L17
        this.zzA = new zzmw(r42.zza);     // Catch: Throwable -> L17
        this.zzZ = new zzy(0).zza();     // Catch: Throwable -> L17
        this.zzaa = zzdv.zza;     // Catch: Throwable -> L17
        this.zzP = zzfv.zza;     // Catch: Throwable -> L17
        r12.zzk(this.zzT);     // Catch: Throwable -> L17
        zzag(1, 10, Integer.valueOf(this.zzS));     // Catch: Throwable -> L17
        zzag(2, 10, Integer.valueOf(this.zzS));     // Catch: Throwable -> L17
        zzag(1, 3, this.zzT);     // Catch: Throwable -> L17
        zzag(2, 4, Integer.valueOf(this.zzO));     // Catch: Throwable -> L17
        zzag(2, 5, 0);     // Catch: Throwable -> L17
        zzag(1, 9, Boolean.valueOf(this.zzV));     // Catch: Throwable -> L17
        zzag(2, 7, r7);     // Catch: Throwable -> L17
        zzag(6, 8, r7);     // Catch: Throwable -> L17
        r3.zze();
        return;
    L7:
        r2 = zzkn.zza(r4, this, r42.zzp, r42.zzr);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        this.zze.zze();
        throw th;
    }

    static /* bridge */ /* synthetic */ int zzC(boolean r0, int r1) {
        return zzX(r0, r1);
    }

    static /* bridge */ /* synthetic */ zzfh zzD(zzkw r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ zzmx zzF(zzkw r0) {
        return r0.zzr;
    }

    static /* bridge */ /* synthetic */ Object zzG(zzkw r0) {
        return r0.zzM;
    }

    static /* bridge */ /* synthetic */ void zzH(zzkw r0, zzix r1) {
        r0.zzR = r1;
    }

    static /* bridge */ /* synthetic */ void zzI(zzkw r0, zzan r1) {
        r0.zzL = r1;
    }

    static /* bridge */ /* synthetic */ void zzJ(zzkw r0, boolean r1) {
        r0.zzV = r1;
    }

    static /* bridge */ /* synthetic */ void zzK(zzkw r0, zzix r1) {
        r0.zzQ = r1;
    }

    static /* bridge */ /* synthetic */ void zzL(zzkw r0, zzan r1) {
        r0.zzK = r1;
    }

    static /* bridge */ /* synthetic */ void zzM(zzkw r0, zzdv r1) {
        r0.zzaa = r1;
    }

    static /* bridge */ /* synthetic */ void zzN(zzkw r0, int r1, int r2) {
        r0.zzaf(r1, r2);
    }

    static /* bridge */ /* synthetic */ void zzO(zzkw r0) {
        r0.zzah();
    }

    static /* bridge */ /* synthetic */ void zzP(zzkw r1, SurfaceTexture r2) {
        Surface r0 = new Surface(r2);
        r1.zzai(r0);
        r1.zzN = r0;
    }

    static /* bridge */ /* synthetic */ void zzQ(zzkw r0, Object r1) {
        r0.zzai(null);
    }

    static /* bridge */ /* synthetic */ void zzR(zzkw r0, boolean r1, int r2, int r3) {
        r0.zzak(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ boolean zzV(zzkw r0) {
        return r0.zzV;
    }

    private final int zzW(zzmg r3) {
        if (r3.zza.zzo() == false) goto L7;
        return this.zzad;
    L7:
        return r3.zza.zzn(r3.zzb.zza, this.zzn).zzd;
    }

    private static int zzX(boolean r1, int r2) {
        if (r1 == false) goto L7;
        if (r2 == 1) goto L7;
        return 2;
    L7:
        return 1;
    }

    private final long zzY(zzmg r8) {
        if (r8.zzb.zzb() == false) goto L10;
        r8.zza.zzn(r8.zzb.zza, this.zzn);
        long r0 = r8.zzc;
        if (r0 != (-9223372036854775807L)) goto L8;
        long r1 = r8.zza.zze(zzW(r8), this.zza, 0).zzn;
        return zzgd.zzu(0);
    L8:
        return zzgd.zzu(r0) + zzgd.zzu(0);
    L10:
        return zzgd.zzu(zzZ(r8));
    }

    private final long zzZ(zzmg r4) {
        if (r4.zza.zzo() == true) goto L5;
        long r0 = r4.zzr;
        if (r4.zzb.zzb() == false) goto L9;
        return r0;
    L9:
        zzab(r4.zza, r4.zzb, r0);
        return r0;
    L5:
        return zzgd.zzr(this.zzae);
    }

    private static long zzaa(zzmg r7) {
        zzdb r0 = new zzdb();
        zzcz r1 = new zzcz();
        r7.zza.zzn(r7.zzb.zza, r1);
        long r2 = r7.zzc;
        if (r2 != (-9223372036854775807L)) goto L6;
        long r3 = r7.zza.zze(r1.zzd, r0, 0).zzn;
        return 0;
    L6:
        return r2;
    }

    private final long zzab(zzdc r2, zzvo r3, long r4) {
        r2.zzn(r3.zza, this.zzn);
        return r4;
    }

    @Nullable
    private final Pair zzac(zzdc r7, int r8, long r9) {
        if (r7.zzo() == false) goto L10;
        this.zzad = r8;
        if (r9 != (-9223372036854775807L)) goto L7;
        r9 = 0;
    L7:
        this.zzae = r9;
        return null;
    L10:
        if (r8 != (-1)) goto L12;
    L13:
        r8 = r7.zzg(false);
        long r10 = r7.zze(r8, this.zza, 0).zzn;
        r9 = zzgd.zzu(0);
    L15:
        return r7.zzl(this.zza, this.zzn, r8, zzgd.zzr(r9));
    L12:
        if (r8 < r7.zzc()) goto L15;
        goto L13
    }

    private final zzmg zzad(zzmg r23, zzdc r24, @Nullable Pair r25) {
        if (r24.zzo() == true) goto L7;
        if (r25 != null) goto L7;
        boolean r3 = false;
    L8:
        zzeq.zzd(r3);
        zzdc r6 = r23.zza;
        long r7 = zzY(r23);
        zzmg r9 = r23.zzf(r24);
        if (r24.zzo() == false) goto L12;
        zzvo r1 = zzmg.zzh();
        long r15 = zzgd.zzr(this.zzae);
        zzmg r2 = r9.zzb(r1, r15, r15, r15, 0, zzxr.zza, this.zzb, zzgbc.zzm()).zza(r1);
        r2.zzp = r2.zzr;
        return r2;
    L12:
        Object r4 = r9.zzb.zza;
        int r10 = zzgd.zza;
        boolean r11 = !r4.equals(r25.first);
        if (r11 == false) goto L15;
        zzvo r12 = new zzvo(r25.first, -1);
    L16:
        zzvo r16 = r12;
        long r13 = ((Long) r25.second).longValue();
        long r8 = zzgd.zzr(r7);
        if (r6.zzo() == true) goto L19;
        r6.zzn(r4, this.zzn);
    L19:
        if (r11 == false) goto L21;
    L37:
        zzeq.zzf(!r16.zzb());
        if (r11 == false) goto L40;
        zzxr r5 = zzxr.zza;
    L41:
        zzxr r19 = r5;
        if (r11 == false) goto L44;
        zzzn r14 = this.zzb;
    L45:
        zzzn r20 = r14;
        if (r11 == false) goto L48;
        List r17 = zzgbc.zzm();
    L49:
        zzmg r18 = r9.zzb(r16, r13, r13, r13, 0, r19, r20, r17).zza(r16);
        r18.zzp = r13;
        return r18;
    L48:
        r17 = r9.zzj;
        goto L49
    L44:
        r14 = r9.zzi;
        goto L45
    L40:
        r5 = r9.zzh;
        goto L41
    L21:
        if (r13 < r8) goto L37;
        if (r13 != r8) goto L33;
        int r21 = r24.zza(r9.zzk.zza);
        if (r21 != (-1)) goto L27;
    L28:
        r24.zzn(r16.zza, this.zzn);
        if (r16.zzb() == false) goto L31;
        long r22 = this.zzn.zzh(r16.zzb, r16.zzc);
    L32:
        zzmg r26 = r9.zzb(r16, r9.zzr, r9.zzr, r9.zzd, r22 - r9.zzr, r9.zzh, r9.zzi, r9.zzj).zza(r16);
        r26.zzp = r22;
        return r26;
    L31:
        r22 = this.zzn.zze;
        goto L32
    L27:
        if (r24.zzd(r21, this.zzn, false).zzd != r24.zzn(r16.zza, this.zzn).zzd) goto L28;
        return r9;
    L33:
        zzeq.zzf(!r16.zzb());
        long r110 = Math.max(0, r9.zzq - (r13 - r8));
        long r27 = r9.zzp;
        if (r9.zzk.equals(r9.zzb) == false) goto L36;
        r27 = r13 + r110;
    L36:
        zzmg r28 = r9.zzb(r16, r13, r13, r13, r110, r9.zzh, r9.zzi, r9.zzj);
        r28.zzp = r27;
        return r28;
    L15:
        r12 = r9.zzb;
    L7:
        r3 = true;
        goto L8
    }

    private final zzmj zzae(zzmi r10) {
        int r0 = zzW(this.zzac);
        zzdc r4 = this.zzac.zza;
        if (r0 != (-1)) goto L5;
        int r5 = 0;
    L6:
        zzer r6 = this.zzu;
        zzlh r2 = this.zzk;
        return new zzmj(r2, r10, r4, r5, r6, r2.zzb());
    L5:
        r5 = r0;
        goto L6
    }

    private final void zzaf(final int r4, final int r5) {
        if (r4 == this.zzP.zzb()) goto L5;
    L8:
        this.zzP = new zzfv(r4, r5);
        zzfh r0 = this.zzl;
        r0.zzd(24, new zzkj(r4, r5));
        r0.zzc();
        zzag(2, 14, new zzfv(r4, r5));
        return;
    L5:
        if (r5 != this.zzP.zza()) goto L8;
    }

    private final void zzag(int r5, int r6, @Nullable Object r7) {
        zzmn[] r0 = this.zzh;
        int r1 = r0.length;
        int r2 = 0;
    L4:
        if (r2 >= 2) goto L9;
        zzmn r3 = r0[r2];
        if (r3.zzb() != r5) goto L8;
        zzmj r4 = zzae(r3);
        r4.zzf(r6);
        r4.zze(r7);
        r4.zzd();
    L8:
        r2 = r2 + 1;
        goto L4
    }

    private final void zzah() {
        zziv r0 = this.zzy;
        zzag(1, 2, Float.valueOf(this.zzU * r0.zza()));
    }

    private final void zzai(@Nullable Object r9) {
        ArrayList r0 = new ArrayList();
        zzmn[] r1 = this.zzh;
        int r2 = r1.length;
        boolean r3 = false;
        int r4 = 0;
    L4:
        if (r4 >= 2) goto L9;
        zzmn r6 = r1[r4];
        if (r6.zzb() != 2) goto L8;
        zzmj r5 = zzae(r6);
        r5.zzf(1);
        r5.zze(r9);
        r5.zzd();
        r0.add(r5);
    L8:
        r4 = r4 + 1;
        goto L4
    L9:
        Object r7 = this.zzM;
        if (r7 == null) goto L22;
        if (r7 == r9) goto L22;
        Iterator r8 = r0.iterator();     // Catch: TimeoutException -> L17 InterruptedException -> L18
    L14:
        if (r8.hasNext() == false) goto L19;
        ((zzmj) r8.next()).zzi(this.zzB);     // Catch: TimeoutException -> L17 InterruptedException -> L18
    L19:
        Object r10 = this.zzM;
        Surface r11 = this.zzN;
        if (r10 != r11) goto L22;
        r11.release();
        this.zzN = null;
    L18:
        Thread.currentThread().interrupt();
    L17:
        r3 = true;
    L22:
        this.zzM = r9;
        if (r3 == false) goto L33;
        zzaj(zzjh.zzd(new zzli(3), 1003));
        return;
    }

    private final void zzaj(@Nullable zzjh r13) {
        zzmg r0 = this.zzac;
        zzmg r1 = r0.zza(r0.zzb);
        r1.zzp = r1.zzr;
        r1.zzq = 0;
        zzmg r2 = r1.zze(1);
        if (r13 == null) goto L5;
        r2 = r2.zzd(r13);
    L5:
        this.zzC++;
        this.zzk.zzo();
        zzal(r2, 0, 1, false, 5, -9223372036854775807L, -1, false);
    }

    private final void zzak(boolean r11, int r12, int r13) {
        int r2 = 0;
        if (r11 == true) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L11;
        if (r12 == 1) goto L11;
        r2 = 1;
    L11:
        zzmg r0 = this.zzac;
        if (r0.zzl == r3) goto L14;
    L16:
        this.zzC++;
        zzmg r1 = r0.zzc(r3, r2);
        this.zzk.zzn(r3, r2);
        zzal(r1, 0, r13, false, 5, -9223372036854775807L, -1, false);
        return;
    L14:
        if (r0.zzm != r2) goto L16;
        return;
    L5:
        if (r12 == (-1)) goto L7;
        r3 = true;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    private final void zzal(final zzmg r43, final int r44, final int r45, boolean r46, int r47, long r48, int r50, boolean r51) {
        final int r2 = r47;
        zzmg r3 = this.zzac;
        this.zzac = r43;
        boolean r4 = !r3.zza.equals(r43.zza);
        zzdc r6 = r3.zza;
        zzdc r7 = r43.zza;
        if (r7.zzo() == false) goto L8;
        if (r6.zzo() == false) goto L8;
        Pair r8 = new Pair(Boolean.FALSE, -1);
    L10:
        Pair r9 = r8;
        boolean r10 = r46;
    L35:
        boolean r11 = ((Boolean) r9.first).booleanValue();
        final int r12 = ((Integer) r9.second).intValue();
        if (r11 == true) goto L38;
        final zzbu r13 = null;
    L43:
        if (r11 == false) goto L45;
    L46:
        zzby r14 = this.zzab.zza();
        List r15 = r43.zzj;
        int r16 = 0;
    L48:
        if (r16 >= r15.size()) goto L54;
        zzcd r17 = (zzcd) r15.get(r16);
        int r5 = 0;
    L51:
        if (r5 >= r17.zza()) goto L53;
        r17.zzb(r5).zza(r14);
        r5 = r5 + 1;
        goto L51
    L53:
        r16 = r16 + 1;
        goto L48
    L54:
        this.zzab = r14.zzu();
    L55:
        zzdc r18 = zzn();
        if (r18.zzo() == false) goto L58;
        zzca r19 = this.zzab;
    L59:
        boolean r110 = !r19.equals(this.zzI);
        this.zzI = r19;
        if (r3.zzl == r43.zzl) goto L62;
        boolean r111 = true;
    L64:
        if (r3.zze == r43.zze) goto L66;
        boolean r20 = true;
    L67:
        if (r20 == true) goto L69;
        if (r111 == true) goto L69;
    L71:
        if (r3.zzg == r43.zzg) goto L73;
        boolean r112 = true;
    L74:
        if (r4 == false) goto L76;
        this.zzl.zzd(0, new zzju(r43, r44));
    L76:
        if (r10 == false) goto L102;
        zzcz r21 = new zzcz();
        if (r3.zza.zzo() == true) goto L80;
        Object r113 = r3.zzb.zza;
        r3.zza.zzn(r113, r21);
        int r114 = r21.zzd;
        int r115 = r3.zza.zza(r113);
        Object r23 = r113;
        Object r22 = r3.zza.zze(r114, this.zza, 0).zzc;
        zzbu r24 = this.zza.zze;
        int r25 = r114;
        int r26 = r115;
    L81:
        boolean r27 = r3.zzb.zzb();
        if (r2 != 0) goto L89;
        if (r27 == false) goto L86;
        zzvo r28 = r3.zzb;
        long r116 = r21.zzh(r28.zzb, r28.zzc);
    L91:
        long r117 = zzaa(r3);
    L93:
        int r29 = zzgd.zza;
        zzvo r30 = r3.zzb;
        final zzcs r31 = new zzcs(r22, r25, r24, r23, r26, zzgd.zzu(r116), zzgd.zzu(r117), r30.zzb, r30.zzc);
        int r32 = zzd();
        if (this.zzac.zza.zzo() == true) goto L96;
        zzmg r118 = this.zzac;
        Object r119 = r118.zzb.zza;
        r118.zza.zzn(r119, this.zzn);
        int r120 = this.zzac.zza.zza(r119);
        int r34 = r120;
        Object r33 = this.zzac.zza.zze(r32, this.zza, 0).zzc;
        zzbu r35 = this.zza.zze;
        Object r36 = r119;
    L97:
        long r37 = zzgd.zzu(r48);
        if (this.zzac.zzb.zzb() == false) goto L100;
        long r38 = zzgd.zzu(zzaa(this.zzac));
    L101:
        zzvo r121 = this.zzac.zzb;
        final zzcs r122 = new zzcs(r33, r32, r35, r36, r34, r37, r38, r121.zzb, r121.zzc);
        this.zzl.zzd(11, new zzjz(r2, r31, r122));
    L103:
        if (r11 == false) goto L107;
        this.zzl.zzd(1, new zzkb(r13, r12));
    L107:
        if (r3.zzf == r43.zzf) goto L111;
        this.zzl.zzd(10, new zzkc(r43));
        if (r43.zzf == null) goto L111;
        this.zzl.zzd(10, new zzkd(r43));
    L111:
        zzzn r39 = r3.zzi;
        zzzn r40 = r43.zzi;
        if (r39 == r40) goto L114;
        this.zzi.zzq(r40.zze);
        this.zzl.zzd(2, new zzke(r43));
    L114:
        if (r110 == false) goto L116;
        final zzca r41 = this.zzI;
        this.zzl.zzd(14, new zzkf(r41));
    L116:
        if (r112 == false) goto L118;
        this.zzl.zzd(3, new zzkg(r43));
    L118:
        if (r20 == true) goto L120;
        if (r111 == true) goto L120;
    L122:
        if (r20 == false) goto L125;
        this.zzl.zzd(4, new zzki(r43));
    L125:
        if (r111 == false) goto L128;
        this.zzl.zzd(5, new zzjv(r43, r45));
    L128:
        if (r3.zzm == r43.zzm) goto L131;
        this.zzl.zzd(6, new zzjw(r43));
    L131:
        if (r3.zzi() == r43.zzi()) goto L134;
        this.zzl.zzd(7, new zzjx(r43));
    L134:
        if (r3.zzn.equals(r43.zzn) == true) goto L136;
        this.zzl.zzd(12, new zzjy(r43));
    L136:
        zzcp r1 = this.zzH;
        zzct r42 = this.zzg;
        zzcp r49 = this.zzc;
        int r123 = zzgd.zza;
        boolean r124 = r42.zzx();
        zzm r125 = (zzm) r42;
        zzdc r126 = r125.zzn();
        if (r126.zzo() == false) goto L139;
    L141:
        boolean r52 = false;
    L142:
        zzdc r53 = r125.zzn();
        if (r53.zzo() == false) goto L146;
        int r127 = -1;
        boolean r128 = false;
    L145:
        boolean r129 = false;
        ?? r130 = r128;
    L149:
        zzdc r54 = r125.zzn();
        if (r54.zzo() == false) goto L152;
    L151:
        boolean r55 = false;
    L155:
        zzdc r131 = r125.zzn();
        if (r131.zzo() == true) goto L160;
        long r56 = 0;
        if (r131.zze(r125.zzd(), r125.zza, 0).zzb() == false) goto L161;
        boolean r132 = true;
    L162:
        zzdc r133 = r125.zzn();
        if (r133.zzo() == false) goto L165;
    L167:
        boolean r57 = false;
    L168:
        boolean r58 = r42.zzn().zzo();
        zzcn r59 = new zzcn();
        r59.zzb(r49);
        boolean r60 = !r124;
        r59.zzd(4, r60);
        if (r52 == false) goto L172;
        if (r124 == true) goto L172;
        boolean r61 = true;
    L173:
        r59.zzd(5, r61);
        if (r129 == false) goto L177;
        if (r124 == true) goto L177;
        boolean r62 = true;
    L178:
        r59.zzd(6, r62);
        if (r58 == true) goto L185;
        if (r129 == true) goto L183;
        if (r132 == false) goto L183;
        if (r52 == false) goto L185;
    L183:
        if (r124 == true) goto L185;
        boolean r63 = true;
    L186:
        r59.zzd(7, r63);
        if (r55 == false) goto L190;
        if (r124 == true) goto L190;
        boolean r64 = true;
    L191:
        r59.zzd(8, r64);
        if (r58 == true) goto L198;
        if (r55 == true) goto L196;
        if (r132 == false) goto L198;
        if (r57 == false) goto L198;
    L196:
        if (r124 == true) goto L198;
        boolean r134 = true;
    L199:
        r59.zzd(9, r134);
        r59.zzd(10, r60);
        if (r52 == false) goto L203;
        if (r124 == true) goto L203;
        int r65 = 11;
        boolean r135 = true;
    L204:
        r59.zzd(r65, r135);
        if (r52 == false) goto L208;
        if (r124 == true) goto L208;
        int r66 = 12;
        boolean r67 = true;
    L209:
        r59.zzd(r66, r67);
        zzcp r68 = r59.zze();
        this.zzH = r68;
        if (r68.equals(r1) == true) goto L212;
        this.zzl.zzd(13, new zzjt(this));
    L212:
        this.zzl.zzc();
        return;
    L208:
        r66 = 12;
        r67 = false;
    L203:
        r65 = 11;
        r135 = false;
    L198:
        r134 = false;
    L190:
        r64 = false;
    L185:
        r63 = false;
    L177:
        r62 = false;
    L172:
        r61 = false;
        goto L173
    L165:
        if (r133.zze(r125.zzd(), r125.zza, r56).zzj == false) goto L167;
        r57 = true;
    L161:
        r132 = false;
        goto L162
    L160:
        r56 = 0;
        goto L161
    L152:
        int r136 = r125.zzd();
        r125.zzh();
        r125.zzw();
        if (r54.zzj(r136, r130, r130) == r127) goto L151;
        r55 = true;
        goto L155
    L146:
        int r137 = r125.zzd();
        r125.zzh();
        r125.zzw();
        r128 = false;
        r130 = 0;
        int r69 = r53.zzk(r137, 0, false);
        r127 = -1;
        if (r69 == (-1)) goto L145;
        r129 = true;
        goto L149
    L139:
        if (r126.zze(r125.zzd(), r125.zza, 0).zzi == false) goto L141;
        r52 = true;
    L120:
        this.zzl.zzd(-1, new zzkh(r43));
        goto L122
    L100:
        r38 = r37;
        goto L101
    L96:
        r33 = null;
        r35 = null;
        r36 = null;
        r34 = -1;
        goto L97
    L86:
        if (r3.zzb.zze == (-1)) goto L88;
        r116 = zzaa(this.zzac);
    L92:
        r117 = r116;
        goto L93
    L88:
        r116 = r21.zze;
        goto L92
    L89:
        r116 = r3.zzr;
        if (r27 == false) goto L92;
    L80:
        r25 = r50;
        r22 = null;
        r24 = null;
        r23 = null;
        r26 = -1;
        goto L81
    L102:
        r111 = r111;
        r112 = r112;
        goto L103
    L73:
        r112 = false;
    L69:
        zzam();
        goto L71
    L66:
        r20 = false;
        goto L67
    L62:
        r111 = false;
        goto L64
    L58:
        zzbu r70 = r18.zze(zzd(), this.zza, 0).zze;
        zzby r138 = this.zzab.zza();
        r138.zzb(r70.zzg);
        r19 = r138.zzu();
        goto L59
    L45:
        if (r3.zzj.equals(r43.zzj) == true) goto L55;
    L38:
        if (r43.zza.zzo() == true) goto L40;
        r13 = r43.zza.zze(r43.zza.zzn(r43.zzb.zza, this.zzn).zzd, this.zza, 0).zze;
    L41:
        this.zzab = zzca.zza;
        goto L43
    L40:
        r13 = null;
    L8:
        if (r7.zzo() == r6.zzo()) goto L12;
        r8 = new Pair(Boolean.TRUE, 3);
        goto L10
    L12:
        if (r6.zze(r6.zzn(r3.zzb.zza, this.zzn).zzd, this.zza, 0).zzc.equals(r7.zze(r7.zzn(r43.zzb.zza, this.zzn).zzd, this.zza, 0).zzc) == true) goto L26;
        if (r46 == false) goto L17;
        if (r2 != 0) goto L16;
        r2 = 0;
        r10 = true;
        int r71 = 1;
    L23:
        r9 = new Pair(Boolean.TRUE, Integer.valueOf(r71));
        goto L35
    L16:
        r10 = true;
        boolean r72 = true;
    L18:
        if (r10 == false) goto L21;
        if (r2 != 1) goto L21;
        r10 = r72;
        r71 = 2;
    L21:
        if (r4 == false) goto L25;
        r71 = 3;
        goto L23
    L25:
        throw new IllegalStateException();
    L17:
        r10 = false;
        r72 = false;
        goto L18
    L26:
        if (r46 == false) goto L33;
        if (r2 == 0) goto L29;
        int r73 = r2;
        boolean r74 = true;
    L34:
        r9 = new Pair(Boolean.FALSE, -1);
        int r410 = r73;
        r10 = r74;
        r2 = r410;
        goto L35
    L29:
        if (r3.zzb.zzd >= r43.zzb.zzd) goto L31;
        r9 = new Pair(Boolean.TRUE, 0);
        r2 = 0;
        r10 = true;
        goto L35
    L31:
        r74 = true;
        r73 = 0;
        goto L34
    L33:
        r73 = r2;
        r74 = false;
        goto L34
    }

    private final void zzam() {
        int r0 = zzf();
        if (r0 != 2) goto L5;
    L7:
        zzan();
        boolean r1 = this.zzac.zzo;
        zzv();
        zzv();
        return;
    L5:
        if (r0 == 3) goto L7;
    }

    private final void zzan() {
        this.zze.zzb();
        if (Thread.currentThread() == this.zzs.getThread()) goto L14;
        String r0 = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", new Object[]{Thread.currentThread().getName(), this.zzs.getThread().getName()});
        if (this.zzX == true) goto L13;
        if (this.zzY == false) goto L9;
        IllegalStateException r1 = null;
    L10:
        zzfk.zzg("ExoPlayerImpl", r0, r1);
        this.zzY = true;
        return;
    L9:
        r1 = new IllegalStateException();
        goto L10
    L13:
        throw new IllegalStateException(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final void zzA(zzna r2) {
        zzan();
        this.zzr.zzQ(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final void zzB(zzvq r12) {
        zzan();
        List r0 = Collections.singletonList(r12);
        zzan();
        zzan();
        zzW(this.zzac);
        zzk();
        this.zzC++;
        if (this.zzo.isEmpty() == true) goto L8;
        int r1 = this.zzo.size();
        int r4 = r1 - 1;
    L5:
        if (r4 < 0) goto L7;
        this.zzo.remove(r4);
        r4 = r4 - 1;
        goto L5
    L7:
        this.zzag = this.zzag.zzh(0, r1);
    L8:
        ArrayList r5 = new ArrayList();
        int r2 = 0;
    L10:
        if (r2 >= r0.size()) goto L12;
        zzmd r6 = new zzmd((zzvq) r0.get(r2), this.zzp);
        r5.add(r6);
        this.zzo.add(r2, new zzkv(r6.zzb, r6.zza));
        r2 = r2 + 1;
        goto L10
    L12:
        this.zzag = this.zzag.zzg(0, r5.size());
        zzml r3 = new zzml(this.zzo, this.zzag);
        if (r3.zzo() == false) goto L15;
    L19:
        int r7 = r3.zzg(false);
        zzmg r8 = zzad(this.zzac, r3, zzac(r3, r7, -9223372036854775807L));
        int r9 = r8.zze;
        if (r7 == (-1)) goto L29;
        if (r9 == 1) goto L29;
        if (r3.zzo() == false) goto L25;
    L28:
        r9 = 4;
        goto L29
    L25:
        if (r7 >= r3.zzc()) goto L28;
        r9 = 2;
    L29:
        zzmg r10 = r8.zze(r9);
        this.zzk.zzq(r5, r7, zzgd.zzr(-9223372036854775807L), this.zzag);
        if (this.zzac.zzb.zza.equals(r10.zzb.zza) == false) goto L32;
    L34:
        boolean r11 = false;
    L35:
        zzal(r10, 0, 1, r11, 4, zzZ(r10), -1, false);
        return;
    L32:
        if (this.zzac.zza.zzo() == true) goto L34;
        r11 = true;
        goto L35
    L15:
        if (r3.zzc() >= 0) goto L19;
        throw new zzar(r3, -1, -9223372036854775807L);
    }

    @Nullable
    public final zzjh zzE() {
        zzan();
        return this.zzac.zzf;
    }

    final /* synthetic */ void zzS(zzlf r13) {
        int r1 = this.zzC - r13.zzb;
        this.zzC = r1;
        boolean r3 = true;
        if (r13.zzc == false) goto L6;
        this.zzD = r13.zzd;
        this.zzE = true;
    L6:
        if (r13.zze == false) goto L8;
        this.zzF = r13.zzf;
    L8:
        if (r1 != 0) goto L46;
        zzdc r2 = r13.zza.zza;
        if (this.zzac.zza.zzo() == true) goto L15;
        if (r2.zzo() == false) goto L15;
        this.zzad = -1;
        this.zzae = 0;
    L15:
        if (r2.zzo() == true) goto L25;
        List r4 = ((zzml) r2).zzw();
        if (r4.size() != this.zzo.size()) goto L19;
        boolean r5 = true;
    L20:
        zzeq.zzf(r5);
        int r6 = 0;
    L22:
        if (r6 >= r4.size()) goto L25;
        ((zzkv) this.zzo.get(r6)).zzc((zzdc) r4.get(r6));
        r6 = r6 + 1;
        goto L22
    L19:
        r5 = false;
    L25:
        if (this.zzE == true) goto L27;
        long r7 = -9223372036854775807L;
        boolean r8 = false;
    L43:
        this.zzE = false;
        zzal(r13.zza, 1, this.zzF, r8, this.zzD, r7, -1, false);
        return;
    L27:
        if (r13.zza.zzb.equals(this.zzac.zzb) == true) goto L29;
    L32:
        if (r3 == true) goto L34;
        r7 = -9223372036854775807L;
    L41:
        r8 = r3;
        goto L43
    L34:
        if (r2.zzo() == false) goto L36;
    L39:
        r7 = r13.zza.zzd;
        goto L41
    L36:
        if (r13.zza.zzb.zzb() == true) goto L39;
        zzmg r9 = r13.zza;
        zzvo r10 = r9.zzb;
        r7 = r9.zzd;
        zzab(r2, r10, r7);
        goto L41
    L29:
        if (r13.zza.zzd != this.zzac.zzr) goto L32;
        r3 = false;
        goto L32
    }

    final /* synthetic */ void zzT(final zzlf r2) {
        Runnable r0 = new zzkl(this, r2);
        this.zzj.zzh(r0);
    }

    final /* synthetic */ void zzU(zzcq r2) {
        r2.zza(this.zzH);
    }

    @Override // com.google.android.gms.internal.ads.zzm
    public final void zza(int r11, long r12, int r14, boolean r15) {
        zzan();
        if (r11 != (-1)) goto L6;
        return;
    L6:
        if (r11 < 0) goto L8;
        boolean r16 = true;
    L9:
        zzeq.zzd(r16);
        zzdc r17 = this.zzac.zza;
        if (r17.zzo() == false) goto L12;
    L15:
        this.zzr.zzu();
        this.zzC++;
        if (zzx() == false) goto L19;
        zzfk.zzf("ExoPlayerImpl", "seekTo ignored because an ad is playing");
        zzlf r13 = new zzlf(this.zzac);
        r13.zza(1);
        this.zzaf.zza.zzT(r13);
        return;
    L19:
        zzmg r18 = this.zzac;
        int r0 = r18.zze;
        if (r0 != 3) goto L22;
    L25:
        r18 = this.zzac.zze(2);
    L26:
        int r8 = zzd();
        zzmg r1 = zzad(r18, r17, zzac(r17, r11, r12));
        this.zzk.zzl(r17, r11, zzgd.zzr(r12));
        zzal(r1, 0, 1, true, 1, zzZ(r1), r8, false);
        return;
    L22:
        if (r0 != 4) goto L26;
        if (r17.zzo() == true) goto L26;
    L12:
        if (r11 < r17.zzc()) goto L15;
        return;
    L8:
        r16 = false;
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzb() {
        zzan();
        if (zzx() == true) goto L5;
        return -1;
    L5:
        return this.zzac.zzb.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzc() {
        zzan();
        if (zzx() == true) goto L5;
        return -1;
    L5:
        return this.zzac.zzb.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzd() {
        zzan();
        int r0 = zzW(this.zzac);
        if (r0 != (-1)) goto L6;
        return 0;
    L6:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zze() {
        zzan();
        if (this.zzac.zza.zzo() == false) goto L6;
        return 0;
    L6:
        zzmg r0 = this.zzac;
        return r0.zza.zza(r0.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzf() {
        zzan();
        return this.zzac.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzg() {
        zzan();
        return this.zzac.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzh() {
        zzan();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzi() {
        zzan();
        if (zzx() == false) goto L9;
        zzmg r0 = this.zzac;
        if (r0.zzk.equals(r0.zzb) == false) goto L22;
        long r1 = this.zzac.zzp;
    L21:
        return zzgd.zzu(r1);
    L22:
        return zzl();
    L9:
        zzan();
        if (this.zzac.zza.zzo() == true) goto L23;
        zzmg r2 = this.zzac;
        long r5 = 0;
        if (r2.zzk.zzd == r2.zzb.zzd) goto L15;
        r1 = r2.zza.zze(zzd(), this.zza, 0).zzo;
        goto L21
    L15:
        long r3 = r2.zzp;
        if (this.zzac.zzk.zzb() == false) goto L18;
        zzmg r4 = this.zzac;
        r4.zza.zzn(r4.zzk.zza, this.zzn).zzi(this.zzac.zzk.zzb);
    L19:
        zzmg r6 = this.zzac;
        zzab(r6.zza, r6.zzk, r5);
        return zzgd.zzu(r5);
    L18:
        r5 = r3;
        goto L19
    L23:
        return this.zzae;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzj() {
        zzan();
        return zzY(this.zzac);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzk() {
        zzan();
        return zzgd.zzu(zzZ(this.zzac));
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzl() {
        zzan();
        if (zzx() == true) goto L11;
        zzdc r0 = zzn();
        if (r0.zzo() == false) goto L8;
        return -9223372036854775807L;
    L8:
        long r1 = r0.zze(zzd(), this.zza, 0).zzo;
    L10:
        return zzgd.zzu(r1);
    L11:
        zzmg r2 = this.zzac;
        zzvo r3 = r2.zzb;
        r2.zza.zzn(r3.zza, this.zzn);
        r1 = this.zzn.zzh(r3.zzb, r3.zzc);
        goto L10
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzm() {
        zzan();
        return zzgd.zzu(this.zzac.zzq);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final zzdc zzn() {
        zzan();
        return this.zzac.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final zzdp zzo() {
        zzan();
        return this.zzac.zzi.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzp() {
        zzan();
        zziv r0 = this.zzy;
        boolean r1 = zzv();
        int r2 = 2;
        int r3 = r0.zzb(r1, 2);
        zzak(r1, r3, zzX(r1, r3));
        zzmg r4 = this.zzac;
        if (r4.zze == 1) goto L5;
        return;
    L5:
        zzmg r5 = r4.zzd(null);
        if (true != r5.zza.zzo()) goto L9;
        r2 = 4;
    L9:
        zzmg r6 = r5.zze(r2);
        this.zzC++;
        this.zzk.zzk();
        zzal(r6, 1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzq() {
        zzfk.zze("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.0-alpha01] [" + zzgd.zze + "] [" + zzbv.zza() + "]");
        zzan();
        this.zzy.zzd();
        if (this.zzk.zzp() == true) goto L5;
        zzfh r0 = this.zzl;
        r0.zzd(10, new zzkk());
        r0.zzc();
    L5:
        this.zzl.zze();
        this.zzj.zze(null);
        this.zzt.zzf(this.zzr);
        zzmg r1 = this.zzac;
        boolean r2 = r1.zzo;
        zzmg r3 = r1.zze(1);
        this.zzac = r3;
        zzmg r4 = r3.zza(r3.zzb);
        this.zzac = r4;
        r4.zzp = r4.zzr;
        this.zzac.zzq = 0;
        this.zzr.zzP();
        this.zzi.zzj();
        Surface r5 = this.zzN;
        if (r5 == null) goto L8;
        r5.release();
        this.zzN = null;
    L8:
        this.zzW = zzek.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzr(boolean r3) {
        zzan();
        int r0 = zzf();
        int r1 = this.zzy.zzb(r3, r0);
        zzak(r3, r1, zzX(r3, r1));
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzs(@Nullable Surface r1) {
        zzan();
        zzai(r1);
        if (r1 != null) goto L5;
        int r2 = 0;
    L6:
        zzaf(r2, r2);
        return;
    L5:
        r2 = -1;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzt(float r4) {
        zzan();
        final float r5 = Math.max(0.0f, Math.min(r4, 1.0f));
        if (this.zzU != r5) goto L5;
        return;
    L5:
        this.zzU = r5;
        zzah();
        zzfh r0 = this.zzl;
        r0.zzd(22, new zzka(r5));
        r0.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzu() {
        zzan();
        this.zzy.zzb(zzv(), 1);
        zzaj(null);
        this.zzW = new zzek(zzgbc.zzm(), this.zzac.zzr);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final boolean zzv() {
        zzan();
        return this.zzac.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final boolean zzw() {
        zzan();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final boolean zzx() {
        zzan();
        return this.zzac.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final int zzy() {
        zzan();
        int r0 = this.zzh.length;
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final void zzz(zzna r2) {
        this.zzr.zzt(r2);
    }
}
