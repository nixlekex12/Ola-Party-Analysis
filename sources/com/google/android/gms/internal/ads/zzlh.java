package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
final class zzlh implements Handler.Callback, zzvl, zzzl, zzme, zzje, zzmh {
    private boolean zzA;
    private long zzB;
    private boolean zzC;
    private int zzD;
    private boolean zzE;
    private boolean zzF;
    private int zzG;

    @Nullable
    private zzlg zzH;
    private long zzI;
    private int zzJ;
    private boolean zzK;

    @Nullable
    private zzjh zzL;
    private long zzM;
    private final zzjs zzN;
    private final zzja zzO;
    private final zzmn[] zza;
    private final Set zzb;
    private final zzmp[] zzc;
    private final zzzm zzd;
    private final zzzn zze;
    private final zzlk zzf;
    private final zzzu zzg;
    private final zzfb zzh;

    @Nullable
    private final HandlerThread zzi;
    private final Looper zzj;
    private final zzdb zzk;
    private final zzcz zzl;
    private final long zzm;
    private final zzjf zzn;
    private final ArrayList zzo;
    private final zzer zzp;
    private final zzlt zzq;
    private final zzmf zzr;
    private final long zzs;
    private final zzpj zzt;
    private zzmr zzu;
    private zzmg zzv;
    private zzlf zzw;
    private boolean zzx;
    private boolean zzy;
    private boolean zzz;

    public zzlh(zzmn[] r13, zzzm r14, zzzn r15, zzlk r16, zzzu r17, int r18, boolean r19, zzmx r20, zzmr r21, zzja r22, long r23, boolean r25, Looper r26, zzer r27, zzjs r28, zzpj r29, Looper r30) {
        this.zzN = r28;
        this.zza = r13;
        this.zzd = r14;
        this.zze = r15;
        this.zzf = r16;
        this.zzg = r17;
        this.zzu = r21;
        this.zzO = r22;
        this.zzs = r23;
        this.zzp = r27;
        this.zzt = r29;
        this.zzM = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzm = r16.zzb(r29);
        r16.zzg(r29);
        zzmg r3 = zzmg.zzg(r15);
        this.zzv = r3;
        this.zzw = new zzlf(r3);
        int r4 = r13.length;
        this.zzc = new zzmp[2];
        zzmo r8 = r14.zze();
        int r9 = 0;
    L3:
        if (r9 >= 2) goto L5;
        r13[r9].zzu(r9, r29, r27);
        this.zzc[r9] = r13[r9].zzl();
        this.zzc[r9].zzL(r8);
        r9 = r9 + 1;
        goto L3
    L5:
        this.zzn = new zzjf(this, r27);
        this.zzo = new ArrayList();
        this.zzb = Collections.newSetFromMap(new IdentityHashMap());
        this.zzk = new zzdb();
        this.zzl = new zzcz();
        r14.zzs(this, r17);
        this.zzK = true;
        zzfb r1 = r27.zzb(r26, null);
        this.zzq = new zzlt(r20, r1, new zzkz(this));
        this.zzr = new zzmf(this, r20, r1, r29);
        com.yy.base.taskexecutor.hook.b r2 = new com.yy.base.taskexecutor.hook.b("ExoPlayer:Playback", -16, "\u200bcom.google.android.gms.internal.ads.zzlh", "com.google.android.gms.internal.ads.zzlh#<init>");
        this.zzi = r2;
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bcom.google.android.gms.internal.ads.zzlh").start();
        Looper r5 = r2.getLooper();
        this.zzj = r5;
        this.zzh = r27.zzb(r5, this);
    }

    private final void zzA(zzmn r2) throws zzjh {
        if (zzaf(r2) == true) goto L5;
        return;
    L5:
        this.zzn.zzd(r2);
        zzam(r2);
        r2.zzq();
        this.zzG--;
    }

    private final void zzB() throws zzjh {
        int r0 = this.zza.length;
        zzC(new boolean[2], this.zzq.zzf().zzf());
    }

    private final void zzC(boolean[] r25, long r26) throws zzjh {
        zzlq r1 = this.zzq.zzf();
        zzzn r2 = r1.zzi();
        int r4 = 0;
    L3:
        int r5 = this.zza.length;
        if (r4 >= 2) goto L11;
        if (r2.zzb(r4) == true) goto L10;
        if (this.zzb.remove(this.zza[r4]) == false) goto L10;
        this.zza[r4].zzI();
    L10:
        r4 = r4 + 1;
        goto L3
    L11:
        int r6 = 0;
    L12:
        int r7 = this.zza.length;
        if (r6 >= 2) goto L38;
        if (r2.zzb(r6) == false) goto L37;
        boolean r8 = r25[r6];
        zzmn r9 = this.zza[r6];
        if (zzaf(r9) == true) goto L37;
        zzlt r10 = this.zzq;
        zzlq r11 = r10.zzf();
        if (r11 != r10.zze()) goto L22;
        boolean r22 = true;
    L23:
        zzzn r12 = r11.zzi();
        zzmq r13 = r12.zzb[r6];
        zzan[] r14 = zzak(r12.zzc[r6]);
        if (zzai() == true) goto L26;
    L28:
        boolean r23 = false;
    L29:
        if (r8 == true) goto L32;
        if (r23 == false) goto L32;
        boolean r15 = true;
    L33:
        this.zzG++;
        this.zzb.add(r9);
        r9.zzr(r13, r14, r11.zzc[r6], this.zzI, r15, r22, r26, r11.zze(), r11.zzf.zza);
        r9.zzt(11, new zzla(this));
        this.zzn.zze(r9);
        if (r23 == false) goto L37;
        if (r22 == false) goto L37;
        r9.zzO();
    L32:
        r15 = false;
        goto L33
    L26:
        if (this.zzv.zze != 3) goto L28;
        r23 = true;
        goto L29
    L22:
        r22 = false;
    L37:
        r6 = r6 + 1;
        goto L12
    L38:
        r1.zzg = true;
    }

    private final void zzD(IOException r2, int r3) {
        zzlt r0 = this.zzq;
        zzjh r4 = zzjh.zzc(r2, r3);
        zzlq r5 = r0.zze();
        if (r5 == null) goto L5;
        r4 = r4.zza(r5.zzf.zza);
    L5:
        zzfk.zzd("ExoPlayerImplInternal", "Playback error", r4);
        zzW(false, false);
        this.zzv = this.zzv.zzd(r4);
    }

    private final void zzE(boolean r6) {
        zzlq r0 = this.zzq.zzd();
        if (r0 != null) goto L5;
        zzvo r1 = this.zzv.zzb;
    L6:
        boolean r2 = !this.zzv.zzk.equals(r1);
        if (r2 == false) goto L9;
        this.zzv = this.zzv.zza(r1);
    L9:
        zzmg r3 = this.zzv;
        if (r0 != null) goto L12;
        long r4 = r3.zzr;
    L13:
        r3.zzp = r4;
        this.zzv.zzq = zzt();
        if (r2 == true) goto L16;
        if (r6 == true) goto L16;
        return;
    L16:
        if (r0 != null) goto L18;
        return;
    L18:
        if (r0.zzd == false) goto L23;
        zzZ(r0.zzf.zza, r0.zzh(), r0.zzi());
        return;
    L23:
        return;
    L12:
        r4 = r0.zzc();
        goto L13
    L5:
        r1 = r0.zzf.zza;
        goto L6
    }

    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0376: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:183:0x0376 */
    private final void zzF(zzdc r29, boolean r30) throws zzjh {
        zzmg r0 = this.zzv;
        zzlg r8 = this.zzH;
        int r4 = this.zzD;
        boolean r9 = this.zzE;
        if (r29.zzo() == false) goto L5;
        zzvo r10 = zzmg.zzh();
        long r17 = -9223372036854775807L;
        boolean r5 = false;
        boolean r6 = true;
        boolean r7 = false;
        boolean r11 = true;
        long r13 = 0;
        long r23 = 0;
    L95:
        if (this.zzv.zzb.equals(r10) == true) goto L97;
    L100:
        boolean r15 = true;
    L101:
        int r20 = 3;
        if (r6 == false) goto L109;
    L185:
        Throwable th = th;
        boolean r1 = r7;
    L187:
        boolean r12 = false;
    L188:
        zzmg r2 = this.zzv;
        zzdc r14 = r2.zza;
        zzvo r16 = r2.zzb;
        if (true == r1) goto L191;
        long r25 = -9223372036854775807L;
    L192:
        boolean r22 = true;
        zzab(r29, r10, r14, r16, r25, false);
        if (r15 == false) goto L195;
    L198:
        zzmg r3 = this.zzv;
        Object r18 = r3.zzb.zza;
        zzdc r19 = r3.zza;
        if (r15 == false) goto L206;
        if (r30 == false) goto L206;
        if (r19.zzo() == true) goto L206;
        if (r19.zzn(r18, this.zzl).zzg == true) goto L206;
    L207:
        long r21 = this.zzv.zzd;
        if (r29.zza(r18) != (-1)) goto L210;
        r20 = 4;
    L210:
        this.zzv = zzz(r10, r13, r17, r21, r22, r20);
    L211:
        zzN();
        zzP(r29, this.zzv.zza);
        this.zzv = this.zzv.zzf(r29);
        if (r29.zzo() == true) goto L214;
        this.zzH = r12;
    L214:
        zzE(false);
        throw th;
    L206:
        r22 = false;
        goto L207
    L195:
        if (r17 == this.zzv.zzc) goto L211;
    L191:
        r25 = r13;
        goto L192
    L104:
        if (this.zzv.zze == r11) goto L107;
        zzU(4);     // Catch: Throwable -> L185
    L107:
        zzM(false, false, false, r11);     // Catch: Throwable -> L185
    L109:
        zzmn[] r24 = this.zza;     // Catch: Throwable -> L185
        int r26 = r24.length;     // Catch: Throwable -> L185
        int r27 = 0;
    L110:
        int r28 = 2;
        if (r27 >= 2) goto L216;
        r24[r27].zzN(r29);     // Catch: Throwable -> L185
        r27 = r27 + 1;
        goto L110
    L216:
        if (r15 == false) goto L217;
        boolean r110 = r7;
        if (r29.zzo() == true) goto L154;
        zzlq r31 = this.zzq.zze();     // Catch: Throwable -> L182
    L147:
        if (r31 == null) goto L153;
        if (r31.zzf.zza.equals(r10) == false) goto L151;
        r31.zzf = this.zzq.zzh(r29, r31.zzf);     // Catch: Throwable -> L182
        r31.zzq();     // Catch: Throwable -> L182
    L151:
        r31 = r31.zzg();     // Catch: Throwable -> L182
        goto L147
    L153:
        r13 = zzv(r10, r13, r5);     // Catch: Throwable -> L182
    L154:
        zzmg r32 = this.zzv;
        zzdc r33 = r32.zza;
        zzvo r34 = r32.zzb;
        if (true == r110) goto L157;
        long r35 = -9223372036854775807L;
    L158:
        zzab(r29, r10, r33, r34, r35, false);
        if (r15 == false) goto L161;
    L164:
        zzmg r36 = this.zzv;
        Object r37 = r36.zzb.zza;
        zzdc r38 = r36.zza;
        if (r15 == false) goto L172;
        if (r30 == false) goto L172;
        if (r38.zzo() == true) goto L172;
        if (r38.zzn(r37, this.zzl).zzg == true) goto L172;
        boolean r210 = true;
    L173:
        long r39 = this.zzv.zzd;
        if (r29.zza(r37) != (-1)) goto L176;
        r20 = 4;
    L176:
        boolean r111 = false;
        this.zzv = zzz(r10, r13, r17, r39, r210, r20);
    L177:
        zzN();
        zzP(r29, this.zzv.zza);
        this.zzv = this.zzv.zzf(r29);
        if (r29.zzo() == true) goto L180;
        this.zzH = null;
    L180:
        zzE(r111);
        return;
    L172:
        r210 = false;
        goto L173
    L161:
        if (r17 != this.zzv.zzc) goto L164;
        r111 = false;
        goto L177
    L157:
        r35 = r13;
        goto L158
    L217:
        zzlt r40 = this.zzq;     // Catch: Throwable -> L142
        long r41 = this.zzI;     // Catch: Throwable -> L142
        zzlq r42 = r40.zzf();     // Catch: Throwable -> L142
        if (r42 != null) goto L118;
    L117:
        r110 = r7;
    L140:
        if (r40.zzp(r29, r41, r23) == true) goto L154;
        zzR(false);     // Catch: Throwable -> L182
        goto L154
    L118:
        r23 = r42.zze();     // Catch: Throwable -> L142
        if (r42.zzd == false) goto L117;
        r110 = r7;
        long r43 = r23;
        int r44 = 0;
    L221:
        zzmn[] r45 = this.zza;     // Catch: Throwable -> L136
        int r112 = r45.length;     // Catch: Throwable -> L136
        if (r44 >= r28) goto L135;
        if (zzaf(r45[r44]) == false) goto L134;
        if (this.zza[r44].zzo() != r42.zzc[r44]) goto L134;
        long r46 = this.zza[r44].zzcW();     // Catch: Throwable -> L136
        if (r46 == Long.MIN_VALUE) goto L130;
        r43 = Math.max(r46, r43);     // Catch: Throwable -> L136
        goto L134
    L130:
        r23 = Long.MIN_VALUE;
    L134:
        r44 = r44 + 1;
        r28 = 2;
        goto L221
    L135:
        r23 = r43;
    L136:
        th = th;
        r1 = r110;
    L142:
        th = th;
        r1 = r7;
    L184:
        r12 = false;
    L182:
        th = th;
        r1 = r19;
        goto L184
    L97:
        if (r13 != this.zzv.zzr) goto L100;
        r15 = false;
        goto L101
    L5:
        zzcz r47 = this.zzl;
        zzvo r48 = r0.zzb;
        Object r49 = r48.zza;
        boolean r113 = zzah(r0, r47);
        if (r0.zzb.zzb() == true) goto L10;
        if (r113 == true) goto L10;
        long r50 = r0.zzr;
    L11:
        long r211 = r50;
        zzdb r51 = this.zzk;
        if (r8 == null) goto L26;
        zzvo r114 = r48;
        zzcz r115 = r47;
        Pair r52 = zzy(r29, r8, true, r4, r9, r51, r115);
        if (r52 != null) goto L17;
        int r53 = r29.zzg(r9);
        r211 = r211;
        Object r54 = r49;
        boolean r55 = false;
        boolean r56 = false;
        boolean r57 = true;
    L25:
        boolean r58 = r56;
        boolean r59 = r57;
        int r60 = r53;
        zzdb r116 = r51;
        int r117 = -1;
        r23 = 0;
        boolean r118 = r55;
    L47:
        if (r60 == r117) goto L49;
        Pair r61 = r29.zzl(r116, r115, r60, -9223372036854775807L);
        Object r62 = r61.first;
        long r63 = ((Long) r61.second).longValue();
        r54 = r62;
        long r64 = r63;
        r211 = -9223372036854775807L;
    L50:
        zzvo r65 = this.zzq.zzi(r29, r54, r64);
        int r66 = r65.zze;
        if (r66 == r117) goto L57;
        int r119 = r114.zze;
        if (r119 == r117) goto L56;
        if (r66 >= r119) goto L57;
    L56:
        boolean r67 = false;
    L59:
        if (r114.zza.equals(r54) == true) goto L61;
    L66:
        boolean r68 = false;
    L67:
        zzcz r69 = r29.zzn(r54, r115);
        if (r113 == false) goto L70;
    L80:
        r11 = true;
        if (true != r68) goto L85;
        r65 = r114;
    L85:
        if (r65.zzb() == true) goto L87;
    L93:
        r13 = r64;
        r5 = r58;
        r6 = r59;
        r7 = r118;
        r10 = r65;
        r17 = r211;
        goto L95
    L87:
        if (r65.equals(r114) == false) goto L89;
        r64 = r0.zzr;
        goto L93
    L89:
        r29.zzn(r65.zza, r115);
        if (r65.zzc != r115.zze(r65.zzb)) goto L92;
        r115.zzj();
    L92:
        r64 = r23;
        goto L93
    L70:
        if (r211 != r211) goto L80;
        if (r114.zza.equals(r65.zza) == false) goto L80;
        if (r114.zzb() == false) goto L78;
        r69.zzn(r114.zzb);
    L78:
        if (r65.zzb() == false) goto L80;
        r69.zzn(r65.zzb);
        goto L80
    L61:
        if (r114.zzb() == true) goto L66;
        if (r65.zzb() == true) goto L66;
        if (r67 == false) goto L66;
        r68 = true;
    L57:
        r67 = true;
        goto L59
    L49:
        r64 = r211;
        goto L50
    L17:
        if (r8.zzc != (-9223372036854775807L)) goto L19;
        r53 = r29.zzn(r52.first, r115).zzd;
        r211 = r211;
        r54 = r49;
        boolean r70 = false;
    L21:
        if (r0.zze != 4) goto L23;
        boolean r71 = true;
    L24:
        r56 = r71;
        r55 = r70;
        r57 = false;
        goto L25
    L23:
        r71 = false;
        goto L24
    L19:
        Object r72 = r52.first;
        r211 = ((Long) r52.second).longValue();
        r54 = r72;
        r70 = true;
        r53 = -1;
        goto L21
    L26:
        r114 = r48;
        r115 = r47;
        r116 = r51;
        if (r0.zza.zzo() == false) goto L31;
        r60 = r29.zzg(r9);
        r54 = r49;
        r58 = false;
        r59 = false;
        r117 = -1;
    L29:
        r118 = false;
        r23 = 0;
        goto L47
    L31:
        if (r29.zza(r49) != (-1)) goto L37;
        r117 = -1;
        Object r73 = zzf(r116, r115, r4, r9, r49, r0.zza, r29);
        if (r73 != null) goto L35;
        int r74 = r29.zzg(r9);
        boolean r75 = true;
    L36:
        r60 = r74;
        r59 = r75;
        r54 = r49;
        r58 = false;
        goto L29
    L35:
        r74 = r29.zzn(r73, r115).zzd;
        r75 = false;
        goto L36
    L37:
        r117 = -1;
        if (r211 != (-9223372036854775807L)) goto L40;
        r60 = r29.zzn(r49, r115).zzd;
        r54 = r49;
        r58 = false;
        r59 = false;
        goto L29
    L40:
        if (r113 == false) goto L46;
        r0.zza.zzn(r114.zza, r115);
        r116 = r116;
        r23 = 0;
        if (r0.zza.zze(r115.zzd, r116, 0).zzp != r0.zza.zza(r114.zza)) goto L44;
        Pair r76 = r29.zzl(r116, r115, r29.zzn(r49, r115).zzd, r211);
        Object r77 = r76.first;
        r211 = ((Long) r76.second).longValue();
        r54 = r77;
    L45:
        r60 = -1;
        r58 = false;
        r59 = false;
        r118 = true;
        goto L47
    L44:
        r54 = r49;
        r211 = r211;
        goto L45
    L46:
        r116 = r116;
        r23 = 0;
        r54 = r49;
        r211 = r211;
        r60 = -1;
        r58 = false;
        r59 = false;
        r118 = false;
    L10:
        r50 = r0.zzc;
        goto L11
    }

    private final void zzG(zzcl r3, boolean r4) throws zzjh {
        zzH(r3, r3.zzc, true, r4);
    }

    private final void zzH(zzcl r29, float r30, boolean r31, boolean r32) throws zzjh {
        zzlh r0 = this;
        if (r31 == false) goto L7;
        if (r32 == false) goto L6;
        r0.zzw.zza(1);
    L6:
        zzmg r15 = r0.zzv;
        zzmg r1 = new zzmg(r15.zza, r15.zzb, r15.zzc, r15.zzd, r15.zze, r15.zzf, r15.zzg, r15.zzh, r15.zzi, r15.zzj, r15.zzk, r15.zzl, r15.zzm, r29, r15.zzp, r15.zzq, r15.zzr, r15.zzs, false);
        r0 = this;
        r0.zzv = r1;
    L7:
        float r2 = r29.zzc;
        zzlq r3 = r0.zzq.zze();
    L8:
        int r4 = 0;
        if (r3 == null) goto L14;
        zzzg[] r5 = r3.zzi().zzc;
        int r6 = r5.length;
    L11:
        if (r4 >= r6) goto L13;
        zzzg r7 = r5[r4];
        r4 = r4 + 1;
        goto L11
    L13:
        r3 = r3.zzg();
        goto L8
    L14:
        zzmn[] r8 = r0.zza;
        int r9 = r8.length;
    L16:
        if (r4 >= 2) goto L22;
        zzmn r10 = r8[r4];
        if (r10 == null) goto L21;
        r10.zzM(r30, r29.zzc);
    L21:
        r4 = r4 + 1;
        goto L16
    }

    private final void zzI() {
        boolean r1 = false;
        if (zzae() == false) goto L18;
        zzlq r0 = this.zzq.zzd();
        long r2 = zzu(r0.zzd());
        if (r0 != this.zzq.zze()) goto L8;
        long r4 = this.zzI;
        long r6 = r0.zze();
    L9:
        long r5 = r4 - r6;
        boolean r7 = this.zzf.zzh(this.zzt, this.zzv.zza, r0.zzf.zza, r5, r2, this.zzn.zzc().zzc);
        if (r7 == false) goto L12;
    L17:
        r1 = r7;
        goto L18
    L12:
        if (r2 >= 500000) goto L17;
        if (this.zzm <= 0) goto L17;
        this.zzq.zze().zza.zzj(this.zzv.zzr, false);
        r1 = this.zzf.zzh(this.zzt, this.zzv.zza, r0.zzf.zza, r5, r2, this.zzn.zzc().zzc);
        goto L18
    L8:
        r4 = this.zzI - r0.zze();
        r6 = r0.zzf.zzb;
    L18:
        this.zzC = r1;
        if (r1 == false) goto L21;
        this.zzq.zzd().zzk(this.zzI, this.zzn.zzc().zzc, this.zzB);
    L21:
        zzY();
    }

    private final void zzJ() {
        this.zzw.zzc(this.zzv);
        if (zzlf.zze(this.zzw) == false) goto L6;
        zzjs r0 = this.zzN;
        zzlf r1 = this.zzw;
        r0.zza.zzT(r1);
        this.zzw = new zzlf(this.zzv);
        return;
    }

    private final void zzK() throws zzjh {
        float r0 = this.zzn.zzc().zzc;
        zzlt r1 = this.zzq;
        zzlq r2 = r1.zze();
        zzlq r3 = r1.zzf();
        zzzn r4 = null;
        boolean r5 = true;
    L3:
        if (r2 == null) goto L71;
        if (r2.zzd == false) goto L72;
        zzzn r6 = r2.zzj(r0, this.zzv.zza);
        if (r2 != this.zzq.zze()) goto L10;
        zzzn r13 = r6;
    L11:
        zzzn r7 = r2.zzi();
        boolean r9 = false;
        if (r7 == null) goto L27;
        zzzg[] r8 = r6.zzc;
        if (r7.zzc.length != r8.length) goto L27;
        int r10 = 0;
    L18:
        if (r10 >= r6.zzc.length) goto L22;
        if (r6.zza(r7, r10) == false) goto L27;
        r10 = r10 + 1;
        goto L18
    L22:
        if (r2 == r3) goto L25;
        r9 = true;
    L25:
        r5 = r5 & r9;
        r2 = r2.zzg();
        r4 = r13;
    L27:
        if (r5 == false) goto L50;
        zzlt r11 = this.zzq;
        zzlq r12 = r11.zze();
        boolean r16 = r11.zzn(r12);
        int r14 = this.zza.length;
        boolean[] r15 = new boolean[2];
        r13.getClass();
        long r17 = r12.zzb(r13, this.zzv.zzr, r16, r15);
        zzmg r18 = this.zzv;
        if (r18.zze != 4) goto L31;
    L33:
        boolean r19 = false;
    L34:
        zzmg r20 = this.zzv;
        int r110 = 2;
        this.zzv = zzz(r20.zzb, r17, r20.zzc, r20.zzd, r19, 5);
        if (r19 == false) goto L37;
        zzO(r17);
    L37:
        int r21 = this.zza.length;
        boolean[] r22 = new boolean[2];
        int r23 = 0;
    L38:
        zzmn[] r24 = this.zza;
        int r25 = r24.length;
        if (r23 >= 2) goto L49;
        zzmn r26 = r24[r23];
        boolean r27 = zzaf(r26);
        r22[r23] = r27;
        zzxf r28 = r12.zzc[r23];
        if (r27 == false) goto L48;
        if (r28 == r26.zzo()) goto L46;
        zzA(r26);
        goto L48
    L46:
        if (r15[r23] == false) goto L48;
        r26.zzJ(this.zzI);
    L48:
        r23 = r23 + 1;
        goto L38
    L49:
        zzC(r22, this.zzI);
    L53:
        zzE(true);
        if (this.zzv.zze == 4) goto L70;
        zzI();
        zzaa();
        this.zzh.zzi(r110);
        return;
    L70:
        return;
    L31:
        if (r17 == r18.zzr) goto L33;
        r19 = true;
        goto L34
    L50:
        r110 = 2;
        this.zzq.zzn(r2);
        if (r2.zzd == false) goto L53;
        r2.zza(r6, Math.max(r2.zzf.zzb, this.zzI - r2.zze()), false);
        goto L53
    L10:
        r13 = r4;
        goto L11
    L72:
        return;
    }

    private final void zzL() throws zzjh {
        zzK();
        zzR(true);
    }

    private final void zzM(boolean r33, boolean r34, boolean r35, boolean r36) {
        this.zzh.zzf(2);
        zzjh r3 = null;
        this.zzL = null;
        boolean r5 = true;
        zzac(false, true);
        this.zzn.zzi();
        this.zzI = 1000000000000L;
        zzmn[] r6 = this.zza;
        int r0 = r6.length;
        int r7 = 0;
    L4:
        if (r7 >= 2) goto L13;
        zzA(r6[r7]);     // Catch: RuntimeException -> L8 Throwable -> L10
    L12:
        r7 = r7 + 1;
    L10:
        e = move-exception;
        zzfk.zzd("ExoPlayerImplInternal", "Disable failed.", e);
        goto L12
    L13:
        if (r33 == false) goto L23;
        zzmn[] r8 = this.zza;
        int r1 = r8.length;
        int r9 = 0;
    L15:
        if (r9 >= 2) goto L23;
        zzmn r2 = r8[r9];
        if (this.zzb.remove(r2) == false) goto L22;
        r2.zzI();     // Catch: RuntimeException -> L20
    L20:
        e = move-exception;
        zzfk.zzd("ExoPlayerImplInternal", "Reset failed.", e);
    L22:
        r9 = r9 + 1;
    L23:
        this.zzG = 0;
        zzmg r4 = this.zzv;
        zzvo r10 = r4.zzb;
        long r11 = r4.zzr;
        if (this.zzv.zzb.zzb() == false) goto L26;
    L29:
        long r12 = this.zzv.zzc;
    L31:
        if (r34 == false) goto L35;
        this.zzH = null;
        Pair r13 = zzx(this.zzv.zza);
        r10 = (zzvo) r13.first;
        long r27 = ((Long) r13.second).longValue();
        long r14 = -9223372036854775807L;
        if (r10.equals(this.zzv.zzb) == false) goto L37;
    L36:
        r5 = false;
    L37:
        this.zzq.zzj();
        this.zzC = false;
        zzdc r15 = this.zzv.zza;
        if (r35 == true) goto L40;
    L46:
        zzdc r16 = r15;
        zzvo r19 = r10;
    L47:
        zzmg r17 = this.zzv;
        int r18 = r17.zze;
        if (r36 == true) goto L51;
        r3 = r17.zzf;
    L51:
        zzjh r110 = r3;
        if (r5 == false) goto L54;
        zzxr r20 = zzxr.zza;
    L55:
        zzxr r111 = r20;
        if (r5 == false) goto L58;
        zzzn r21 = this.zze;
    L59:
        zzzn r112 = r21;
        if (r5 == false) goto L62;
        List r22 = zzgbc.zzm();
    L63:
        List r113 = r22;
        zzmg r23 = this.zzv;
        this.zzv = new zzmg(r16, r19, r14, r27, r18, r110, false, r111, r112, r113, r19, r23.zzl, r23.zzm, r23.zzn, r27, 0, r27, 0, false);
        if (r35 == false) goto L78;
        this.zzr.zzh();
        return;
    L78:
        return;
    L62:
        r22 = r17.zzj;
        goto L63
    L58:
        r21 = r17.zzi;
        goto L59
    L54:
        r20 = r17.zzh;
        goto L55
    L40:
        if ((r15 instanceof zzml) == false) goto L46;
        r15 = ((zzml) r15).zzx(this.zzr.zzq());
        if (r10.zzb == (-1)) goto L46;
        r15.zzn(r10.zza, this.zzl);
        zzcz r24 = this.zzl;
        zzdb r25 = this.zzk;
        r15.zze(r24.zzd, r25, 0);
        if (r25.zzb() == false) goto L46;
        r16 = r15;
        r19 = new zzvo(r10.zza, r10.zzd);
        goto L47
    L35:
        r27 = r11;
        r14 = r12;
        goto L36
    L26:
        if (zzah(this.zzv, this.zzl) == true) goto L29;
        r12 = this.zzv.zzr;
        goto L31
    }

    private final void zzN() {
        zzlq r0 = this.zzq.zze();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L9:
        this.zzz = r1;
        return;
    L5:
        if (r0.zzf.zzh == false) goto L9;
        if (this.zzy == false) goto L9;
        r1 = true;
        goto L9
    }

    private final void zzO(long r5) throws zzjh {
        zzlq r0 = this.zzq.zze();
        if (r0 != null) goto L5;
        long r1 = 1000000000000L;
    L6:
        long r6 = r5 + r1;
        this.zzI = r6;
        this.zzn.zzf(r6);
        zzmn[] r7 = this.zza;
        int r8 = r7.length;
        int r2 = 0;
    L8:
        if (r2 >= 2) goto L13;
        zzmn r3 = r7[r2];
        if (zzaf(r3) == false) goto L12;
        r3.zzJ(this.zzI);
    L12:
        r2 = r2 + 1;
        goto L8
    L13:
        zzlq r9 = this.zzq.zze();
    L14:
        if (r9 == null) goto L19;
        zzzg[] r4 = r9.zzi().zzc;
        int r10 = r4.length;
        int r11 = 0;
    L16:
        if (r11 >= r10) goto L18;
        zzzg r12 = r4[r11];
        r11 = r11 + 1;
        goto L16
    L18:
        r9 = r9.zzg();
        goto L14
    L19:
        return;
    L5:
        r1 = r0.zze();
        goto L6
    }

    private final void zzP(zzdc r1, zzdc r2) {
        if (r1.zzo() == true) goto L5;
    L8:
        int r3 = this.zzo.size() - 1;
        if (r3 >= 0) goto L12;
        Collections.sort(this.zzo);
        return;
    L12:
        Object r4 = ((zzle) this.zzo.get(r3)).zzb;
        int r5 = zzgd.zza;
        throw null;
    L5:
        if (r2.zzo() == false) goto L8;
    }

    private final void zzQ(long r1, long r3) {
        long r2 = r1 + r3;
        this.zzh.zzj(2, r2);
    }

    private final void zzR(boolean r12) throws zzjh {
        zzvo r0 = this.zzq.zze().zzf.zza;
        long r3 = zzw(r0, this.zzv.zzr, true, false);
        if (r3 == this.zzv.zzr) goto L6;
        zzmg r1 = this.zzv;
        this.zzv = zzz(r0, r3, r1.zzc, r1.zzd, r12, 5);
        return;
    }

    private final void zzS(zzcl r3) {
        this.zzh.zzf(16);
        this.zzn.zzg(r3);
    }

    private final void zzT(boolean r3, int r4, boolean r5, int r6) throws zzjh {
        this.zzw.zza(r5 ? 1 : 0);
        this.zzw.zzb(r6);
        this.zzv = this.zzv.zzc(r3, r4);
        zzac(false, false);
        zzlq r7 = this.zzq.zze();
    L3:
        if (r7 == null) goto L9;
        zzzg[] r8 = r7.zzi().zzc;
        int r9 = r8.length;
        int r0 = 0;
    L5:
        if (r0 >= r9) goto L7;
        zzzg r1 = r8[r0];
        r0 = r0 + 1;
        goto L5
    L7:
        r7 = r7.zzg();
        goto L3
    L9:
        if (zzai() == true) goto L12;
        zzX();
        zzaa();
        return;
    L12:
        int r10 = this.zzv.zze;
        if (r10 != 3) goto L16;
        zzac(false, false);
        this.zzn.zzh();
        zzV();
        this.zzh.zzi(2);
        return;
    L16:
        if (r10 != 2) goto L21;
        this.zzh.zzi(2);
        return;
    }

    private final void zzU(int r4) {
        zzmg r0 = this.zzv;
        if (r0.zze != r4) goto L5;
        return;
    L5:
        if (r4 == 2) goto L7;
        this.zzM = -9223372036854775807L;
    L7:
        this.zzv = r0.zze(r4);
    }

    private final void zzV() throws zzjh {
        zzlq r0 = this.zzq.zze();
        if (r0 == null) goto L14;
        zzzn r1 = r0.zzi();
        int r2 = 0;
    L6:
        int r3 = this.zza.length;
        if (r2 >= 2) goto L19;
        if (r1.zzb(r2) == false) goto L13;
        if (this.zza[r2].zzcU() != 1) goto L13;
        this.zza[r2].zzO();
    L13:
        r2 = r2 + 1;
        goto L6
    L19:
        return;
    }

    private final void zzW(boolean r3, boolean r4) {
        if (r3 == false) goto L5;
    L8:
        boolean r5 = true;
    L9:
        zzM(r5, false, true, false);
        this.zzw.zza(r4 ? 1 : 0);
        this.zzf.zze(this.zzt);
        zzU(1);
        return;
    L5:
        if (this.zzF == false) goto L8;
        r5 = false;
        goto L9
    }

    private final void zzX() throws zzjh {
        this.zzn.zzi();
        zzmn[] r0 = this.zza;
        int r1 = r0.length;
        int r2 = 0;
    L4:
        if (r2 >= 2) goto L9;
        zzmn r3 = r0[r2];
        if (zzaf(r3) == false) goto L8;
        zzam(r3);
    L8:
        r2 = r2 + 1;
        goto L4
    }

    private final void zzY() {
        zzlq r1 = this.zzq.zzd();
        if (this.zzC == true) goto L9;
        if (r1 != null) goto L6;
    L8:
        boolean r14 = false;
    L10:
        zzmg r2 = this.zzv;
        if (r14 == r2.zzg) goto L14;
        this.zzv = new zzmg(r2.zza, r2.zzb, r2.zzc, r2.zzd, r2.zze, r2.zzf, r14, r2.zzh, r2.zzi, r2.zzj, r2.zzk, r2.zzl, r2.zzm, r2.zzn, r2.zzp, r2.zzq, r2.zzr, r2.zzs, false);
        return;
    L14:
        return;
    L6:
        if (r1.zza.zzp() == false) goto L8;
    L9:
        r14 = true;
        goto L10
    }

    private final void zzZ(zzvo r9, zzxr r10, zzzn r11) {
        zzdc r3 = this.zzv.zza;
        zzzg[] r7 = r11.zzc;
        zzmn[] r5 = this.zza;
        this.zzf.zzf(this.zzt, r3, r9, r5, r10, r7);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00b2 -> B:41:0x00bf). Please report as a decompilation issue!!! */
    private final void zzaa() throws zzjh {
        zzlq r0 = this.zzq.zze();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.zzd == false) goto L8;
        long r6 = r0.zza.zzd();
    L10:
        if (r6 != (-9223372036854775807L)) goto L12;
        zzjf r1 = this.zzn;
        if (r0 == this.zzq.zzf()) goto L21;
        boolean r2 = true;
    L22:
        long r3 = r1.zzb(r2);
        this.zzI = r3;
        r6 = r3 - r0.zze();
        long r4 = this.zzv.zzr;
        if (this.zzo.isEmpty() == true) goto L47;
        if (this.zzv.zzb.zzb() == true) goto L47;
        if (this.zzK == false) goto L30;
        r4 = r4 - 1;
        this.zzK = false;
    L30:
        zzmg r5 = this.zzv;
        int r7 = r5.zza.zza(r5.zzb.zza);
        int r8 = Math.min(this.zzJ, this.zzo.size());
        if (r8 > 0) goto L40;
    L41:
        zzle r9 = null;
    L33:
        if (r9 == null) goto L43;
        if (r7 < 0) goto L38;
        if (r7 != 0) goto L43;
        if (r4 >= 0) goto L43;
    L38:
        r8 = r8 - 1;
        if (r8 <= 0) goto L41;
    L40:
        r9 = (zzle) this.zzo.get(r8 - 1);
    L43:
        if (r8 >= this.zzo.size()) goto L45;
        zzle r10 = (zzle) this.zzo.get(r8);
    L45:
        this.zzJ = r8;
        goto L47
    L62:
        r9 = (zzle) this.zzo.get(r8 - 1);
    L47:
        if (this.zzn.zzj() == false) goto L49;
        zzmg r11 = this.zzv;
        zzvo r12 = r11.zzb;
        long r13 = r11.zzc;
        boolean r14 = true;
        int r15 = 6;
    L17:
        this.zzv = zzz(r12, r6, r13, r6, r14, r15);
    L50:
        zzlq r16 = this.zzq.zzd();
        this.zzv.zzp = r16.zzc();
        this.zzv.zzq = zzt();
        zzmg r17 = this.zzv;
        if (r17.zzl == true) goto L53;
        return;
    L53:
        if (r17.zze == 3) goto L55;
        return;
    L55:
        if (zzaj(r17.zza, r17.zzb) == false) goto L70;
        zzmg r18 = this.zzv;
        if (r18.zzn.zzc != 1.0f) goto L71;
        float r19 = this.zzO.zza(zzs(r18.zza, r18.zzb.zza, r18.zzr), zzt());
        if (this.zzn.zzc().zzc == r19) goto L72;
        zzS(new zzcl(r19, this.zzv.zzn.zzd));
        zzH(this.zzv.zzn, this.zzn.zzc().zzc, false, false);
        return;
    L72:
        return;
    L71:
        return;
    L70:
        return;
    L49:
        zzmg r20 = this.zzv;
        r20.zzr = r6;
        r20.zzs = SystemClock.elapsedRealtime();
        goto L50
    L21:
        r2 = false;
        goto L22
    L12:
        if (r0.zzr() == true) goto L14;
        this.zzq.zzn(r0);
        zzE(false);
        zzI();
    L14:
        zzO(r6);
        if (r6 == this.zzv.zzr) goto L50;
        zzmg r21 = this.zzv;
        r12 = r21.zzb;
        r13 = r21.zzc;
        r14 = true;
        r15 = 5;
        goto L17
    L8:
        r6 = -9223372036854775807L;
        goto L10
    }

    private final void zzab(zzdc r6, zzvo r7, zzdc r8, zzvo r9, long r10, boolean r12) throws zzjh {
        if (zzaj(r6, r7) == false) goto L5;
        r6.zze(r6.zzn(r7.zza, this.zzl).zzd, this.zzk, 0);
        zzja r0 = this.zzO;
        zzbk r1 = this.zzk.zzl;
        int r4 = zzgd.zza;
        r0.zzd(r1);
        if (r10 == (-9223372036854775807L)) goto L16;
        this.zzO.zze(zzs(r6, r7.zza, r10));
        return;
    L16:
        Object r11 = this.zzk.zzc;
        if (r8.zzo() == true) goto L19;
        Object r13 = r8.zze(r8.zzn(r9.zza, this.zzl).zzd, this.zzk, 0).zzc;
    L21:
        if (zzgd.zzG(r13, r11) == false) goto L25;
        if (r12 == true) goto L25;
        return;
    L25:
        this.zzO.zze(-9223372036854775807L);
        return;
    L19:
        r13 = null;
        goto L21
    L5:
        if (r7.zzb() == false) goto L7;
        zzcl r14 = zzcl.zza;
    L9:
        if (this.zzn.zzc().equals(r14) == true) goto L24;
        zzS(r14);
        zzH(this.zzv.zzn, r14.zzc, false, false);
        return;
    L24:
        return;
    L7:
        r14 = this.zzv.zzn;
        goto L9
    }

    private final void zzac(boolean r1, boolean r2) {
        this.zzA = r1;
        if (r2 == false) goto L5;
        long r3 = -9223372036854775807L;
    L6:
        this.zzB = r3;
        return;
    L5:
        r3 = SystemClock.elapsedRealtime();
        goto L6
    }

    private final synchronized void zzad(zzfyw r7, long r8) {
        monitor-enter(this);
        long r0 = SystemClock.elapsedRealtime() + r8;     // Catch: Throwable -> L18
        boolean r2 = false;
    L5:
        if (Boolean.valueOf(((zzkx) r7).zza.zzx).booleanValue() == true) goto L12;
        if (r8 <= 0) goto L12;
        wait(r8);     // Catch: InterruptedException -> L10 Throwable -> L18
    L11:
        r8 = r0 - SystemClock.elapsedRealtime();     // Catch: Throwable -> L18
    L10:
        r2 = true;
    L12:
        if (r2 == false) goto L16;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    private final boolean zzae() {
        zzlq r0 = this.zzq.zzd();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.zzd() != Long.MIN_VALUE) goto L8;
        return false;
    L8:
        return true;
    }

    private static boolean zzaf(zzmn r0) {
        if (r0.zzcU() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzag() {
        zzlq r0 = this.zzq.zze();
        long r1 = r0.zzf.zze;
        if (r0.zzd == true) goto L5;
        return false;
    L5:
        if (r1 != (-9223372036854775807L)) goto L7;
    L12:
        return true;
    L7:
        if (this.zzv.zzr < r1) goto L12;
        if (zzai() == true) goto L15;
        return true;
    L15:
        return false;
    }

    private static boolean zzah(zzmg r2, zzcz r3) {
        zzvo r0 = r2.zzb;
        zzdc r4 = r2.zza;
        if (r4.zzo() == false) goto L5;
        return true;
    L5:
        if (r4.zzn(r0.zza, r3).zzg == true) goto L11;
        return false;
    L11:
        return true;
    }

    private final boolean zzai() {
        zzmg r0 = this.zzv;
        if (r0.zzl == true) goto L5;
        return false;
    L5:
        if (r0.zzm != 0) goto L10;
        return true;
    L10:
        return false;
    }

    private final boolean zzaj(zzdc r5, zzvo r6) {
        if (r6.zzb() == false) goto L5;
    L15:
        return false;
    L5:
        if (r5.zzo() == true) goto L15;
        r5.zze(r5.zzn(r6.zza, this.zzl).zzd, this.zzk, 0);
        if (this.zzk.zzb() == false) goto L15;
        zzdb r7 = this.zzk;
        if (r7.zzj == false) goto L15;
        if (r7.zzg == (-9223372036854775807L)) goto L15;
        return true;
    }

    private static zzan[] zzak(zzzg r4) {
        int r0 = 0;
        if (r4 == null) goto L5;
        int r1 = r4.zzc();
    L6:
        zzan[] r2 = new zzan[r1];
    L7:
        if (r0 >= r1) goto L9;
        r2[r0] = r4.zzd(r0);
        r0 = r0 + 1;
        goto L7
    L9:
        return r2;
    L5:
        r1 = 0;
        goto L6
    }

    private static final void zzal(zzmj r4) throws zzjh {
        r4.zzj();
        r4.zzc().zzt(r4.zza(), r4.zzg());     // Catch: Throwable -> L6
        r4.zzh(true);
        return;
    L6:
        th = move-exception;
        r4.zzh(true);
        throw th;
    }

    private static final void zzam(zzmn r2) {
        if (r2.zzcU() != 2) goto L6;
        r2.zzP();
        return;
    }

    private static final void zzan(zzmn r0, long r1) {
        r0.zzK();
        if ((r0 instanceof zzxv) == true) goto L5;
        return;
    L5:
        zzxv r2 = (zzxv) r0;
        throw null;
    }

    static /* bridge */ /* synthetic */ zzfb zzc(zzlh r0) {
        return r0.zzh;
    }

    public static /* synthetic */ zzlq zzd(zzlh r11, zzlr r12, long r13) {
        zzlk r0 = r11.zzf;
        zzzm r5 = r11.zzd;
        zzzv r6 = r0.zzj();
        zzzn r9 = r11.zze;
        zzmf r7 = r11.zzr;
        return new zzlq(r11.zzc, r13, r5, r6, r7, r12, r9);
    }

    @Nullable
    static Object zzf(zzdb r9, zzcz r10, int r11, boolean r12, Object r13, zzdc r14, zzdc r15) {
        int r16 = r14.zza(r13);
        int r0 = r14.zzb();
        int r2 = 0;
        int r4 = r16;
        int r17 = -1;
    L3:
        if (r2 >= r0) goto L9;
        if (r17 != (-1)) goto L9;
        r4 = r14.zzi(r4, r10, r9, r11, r12);
        if (r4 == (-1)) goto L7;
        r17 = r15.zza(r14.zzf(r4));
        r2 = r2 + 1;
        goto L3
    L7:
        r17 = -1;
    L9:
        if (r17 != (-1)) goto L13;
        return null;
    L13:
        return r15.zzf(r17);
    }

    static final /* synthetic */ void zzr(zzmj r2) {
        zzal(r2);     // Catch: zzjh -> L4
        return;
    L4:
        e = move-exception;
        zzfk.zzd("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
        throw new RuntimeException(e);
    }

    private final long zzs(zzdc r5, Object r6, long r7) {
        r5.zze(r5.zzn(r6, this.zzl).zzd, this.zzk, 0);
        zzdb r8 = this.zzk;
        if (r8.zzg != (-9223372036854775807L)) goto L5;
    L15:
        return -9223372036854775807L;
    L5:
        if (r8.zzb() == false) goto L15;
        zzdb r9 = this.zzk;
        if (r9.zzj == false) goto L15;
        long r10 = r9.zzh;
        if (r10 != (-9223372036854775807L)) goto L12;
        long r11 = System.currentTimeMillis();
    L14:
        return zzgd.zzr(r11 - this.zzk.zzg) - r7;
    L12:
        r11 = r10 + SystemClock.elapsedRealtime();
        goto L14
    }

    private final long zzt() {
        return zzu(this.zzv.zzp);
    }

    private final long zzu(long r8) {
        zzlq r0 = this.zzq.zzd();
        if (r0 != null) goto L6;
        return 0;
    L6:
        return Math.max(0, r8 - (this.zzI - r0.zze()));
    }

    private final long zzv(zzvo r8, long r9, boolean r11) throws zzjh {
        zzlt r0 = this.zzq;
        if (r0.zze() == r0.zzf()) goto L5;
        boolean r5 = true;
    L7:
        return zzw(r8, r9, r5, r11);
    L5:
        r5 = false;
        goto L7
    }

    private final long zzw(zzvo r6, long r7, boolean r9, boolean r10) throws zzjh {
        zzX();
        zzac(false, true);
        if (r10 == false) goto L5;
    L6:
        zzU(2);
    L7:
        zzlq r11 = this.zzq.zze();
        zzlq r2 = r11;
    L8:
        if (r2 == null) goto L13;
        if (r6.equals(r2.zzf.zza) == true) goto L13;
        r2 = r2.zzg();
    L13:
        if (r9 == true) goto L18;
        if (r11 != r2) goto L18;
        if (r2 != null) goto L17;
    L26:
        zzlt r8 = this.zzq;
        if (r2 == null) goto L35;
        r8.zzn(r2);
        if (r2.zzd == true) goto L32;
        r2.zzf = r2.zzf.zzb(r7);
    L34:
        zzO(r7);
        zzI();
    L36:
        zzE(false);
        this.zzh.zzi(2);
        return r7;
    L32:
        if (r2.zze == false) goto L34;
        r7 = r2.zza.zze(r7);
        r2.zza.zzj(r7 - this.zzm, false);
        goto L34
    L35:
        r8.zzj();
        zzO(r7);
        goto L36
    L17:
        if ((r2.zze() + r7) >= 0) goto L26;
    L18:
        zzmn[] r12 = this.zza;
        int r13 = r12.length;
        int r14 = 0;
    L19:
        if (r14 >= 2) goto L21;
        zzA(r12[r14]);
        r14 = r14 + 1;
        goto L19
    L21:
        if (r2 == null) goto L26;
    L23:
        if (this.zzq.zze() == r2) goto L25;
        this.zzq.zza();
        goto L23
    L25:
        this.zzq.zzn(r2);
        r2.zzp(1000000000000L);
        zzB();
        goto L26
    L5:
        if (this.zzv.zze != 3) goto L7;
        goto L6
    }

    private final Pair zzx(zzdc r10) {
        long r1 = 0;
        if (r10.zzo() == true) goto L5;
        int r6 = r10.zzg(this.zzE);
        Pair r0 = r10.zzl(this.zzk, this.zzl, r6, -9223372036854775807L);
        zzvo r3 = this.zzq.zzi(r10, r0.first, 0);
        long r4 = ((Long) r0.second).longValue();
        if (r3.zzb() == false) goto L11;
        r10.zzn(r3.zza, this.zzl);
        if (r3.zzc != this.zzl.zze(r3.zzb)) goto L13;
        this.zzl.zzj();
    L13:
        return Pair.create(r3, Long.valueOf(r1));
    L11:
        r1 = r4;
        goto L13
    L5:
        return Pair.create(zzmg.zzh(), 0L);
    }

    @Nullable
    private static Pair zzy(zzdc r12, zzlg r13, boolean r14, int r15, boolean r16, zzdb r17, zzcz r18) {
        zzdc r1 = r13.zza;
        if (r12.zzo() == false) goto L6;
        return null;
    L6:
        if (true != r1.zzo()) goto L8;
        zzdc r10 = r12;
    L28:
        zzdc r2 = r10;
        Pair r3 = r2.zzl(r17, r18, r13.zzb, r13.zzc);     // Catch: IndexOutOfBoundsException -> L27
        if (r12.equals(r10) == false) goto L14;
        return r3;
    L14:
        if (r12.zza(r3.first) != (-1)) goto L16;
        Object r0 = zzf(r17, r18, r15, r16, r3.first, r10, r12);
        if (r0 == null) goto L26;
        int r4 = r12.zzn(r0, r18).zzd;
        long r5 = -9223372036854775807L;
    L21:
        return r12.zzl(r17, r18, r4, r5);
    L16:
        if (r10.zzn(r3.first, r18).zzg == true) goto L18;
    L22:
        return r3;
    L18:
        if (r10.zze(r18.zzd, r17, 0).zzp != r10.zza(r3.first)) goto L22;
        r4 = r12.zzn(r3.first, r18).zzd;
        r5 = r13.zzc;
    L26:
        return null;
    L8:
        r10 = r1;
        goto L28
    }

    @CheckResult
    private final zzmg zzz(zzvo r17, long r18, long r20, long r22, boolean r24, int r25) {
        int r3 = 0;
        if (this.zzK == false) goto L5;
    L10:
        boolean r1 = true;
    L11:
        this.zzK = r1;
        zzN();
        zzmg r2 = this.zzv;
        zzxr r7 = r2.zzh;
        zzzn r8 = r2.zzi;
        List r4 = r2.zzj;
        if (this.zzr.zzj() == false) goto L51;
        zzlq r5 = this.zzq.zze();
        if (r5 != null) goto L16;
        r7 = zzxr.zza;
    L17:
        if (r5 != null) goto L19;
        r8 = this.zze;
    L20:
        zzzg[] r9 = r8.zzc;
        zzgaz r10 = new zzgaz();
        int r11 = r9.length;
        int r12 = 0;
        boolean r13 = false;
    L21:
        if (r12 >= r11) goto L29;
        zzzg r14 = r9[r12];
        if (r14 == null) goto L28;
        zzcd r15 = r14.zzd(0).zzl;
        if (r15 != null) goto L27;
        r10.zzf(new zzcd(-9223372036854775807L, new zzcc[0]));
        goto L28
    L27:
        r10.zzf(r15);
        r13 = true;
    L28:
        r12 = r12 + 1;
        goto L21
    L29:
        if (r13 == false) goto L31;
        zzgbc r6 = r10.zzi();
    L32:
        if (r5 == null) goto L37;
        zzlr r16 = r5.zzf;
        if (r16.zzc == r20) goto L37;
        r5.zzf = r16.zza(r20);
    L37:
        zzlq r19 = this.zzq.zze();
        if (r19 == null) goto L49;
        zzzn r21 = r19.zzi();
    L40:
        int r23 = this.zza.length;
        if (r3 >= 2) goto L49;
        if (r21.zzb(r3) == false) goto L48;
        if (this.zza[r3].zzb() != 1) goto L49;
        int r26 = r21.zzb[r3].zzb;
    L48:
        r3 = r3 + 1;
    L49:
        List r110 = r6;
    L54:
        zzxr r111 = r7;
        zzzn r112 = r8;
    L55:
        if (r24 == false) goto L58;
        this.zzw.zzd(r25);
    L58:
        return this.zzv.zzb(r17, r18, r20, r22, zzt(), r111, r112, r110);
    L31:
        r6 = zzgbc.zzm();
        goto L32
    L19:
        r8 = r5.zzi();
        goto L20
    L16:
        r7 = r5.zzh();
        goto L17
    L51:
        if (r17.equals(this.zzv.zzb) == true) goto L53;
        zzzn r27 = this.zze;
        zzxr r28 = zzxr.zza;
        r112 = r27;
        r111 = r28;
        r110 = zzgbc.zzm();
        goto L55
    L53:
        r110 = r4;
        goto L54
    L5:
        if (r18 != this.zzv.zzr) goto L10;
        if (r17.equals(this.zzv.zzb) == false) goto L10;
        r1 = false;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v45, types: [com.google.android.gms.internal.ads.zzie, com.google.android.gms.internal.ads.zzzu] */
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
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r36) {
    L539:
        e = move-exception;
        if (e.zzb == 1) goto L543;
        int r12 = 1000;
    L547:
        zzD(e, r12);
    L551:
        boolean r2 = true;
    L585:
        zzJ();
        return r2;
    L543:
        if (true == e.zza) goto L545;
        r12 = 3003;
        goto L547
    L545:
        r12 = AdError.MEDIATION_ERROR_CODE;
    L537:
        e = move-exception;
        zzhc r1 = e;
        int r3 = r1.zza;
        IOException r4 = r1;
    L550:
        zzD(r4, r3);
    L552:
        e = move-exception;
        zzjh r5 = e;
        if (r5.zze != 1) goto L559;
        zzlq r6 = this.zzq.zzf();
        if (r6 == null) goto L559;
        r5 = r5.zza(r6.zzf.zza);
    L559:
        if (r5.zzk == true) goto L561;
    L571:
        zzjh r7 = this.zzL;
        if (r7 == null) goto L574;
        r7.addSuppressed(r5);
        r5 = this.zzL;
    L574:
        zzjh r13 = r5;
        zzfk.zzd("ExoPlayerImplInternal", "Playback error", r13);
        r2 = true;
        if (r13.zze != 1) goto L583;
        zzlt r8 = this.zzq;
        if (r8.zze() == r8.zzf()) goto L582;
    L578:
        zzlt r9 = this.zzq;
        if (r9.zze() == r9.zzf()) goto L581;
        this.zzq.zza();
        goto L578
    L581:
        zzlq r10 = this.zzq.zze();
        r10.getClass();
        zzlr r11 = r10.zzf;
        zzvo r14 = r11.zza;
        long r15 = r11.zzb;
        this.zzv = zzz(r14, r15, r11.zzc, r15, true, 0);
    L582:
        boolean r16 = false;
        r2 = true;
    L584:
        zzW(r2, r16);
        this.zzv = this.zzv.zzd(r13);
        goto L585
    L583:
        r16 = false;
        goto L584
    L561:
        if (this.zzL == null) goto L566;
        int r17 = r5.zzb;
        if (r17 == 5004) goto L566;
        if (r17 != 5003) goto L571;
    L566:
        zzfk.zzg("ExoPlayerImplInternal", "Recoverable renderer error", r5);
        zzjh r18 = this.zzL;
        if (r18 == null) goto L569;
        r18.addSuppressed(r5);
        r5 = this.zzL;
    L570:
        zzfb r19 = this.zzh;
        r19.zzk(r19.zzc(25, r5));
        goto L551
    L569:
        this.zzL = r5;
    L548:
        e = move-exception;
        zzsm r20 = e;
        r3 = r20.zza;
        r4 = r20;
    L535:
        e = move-exception;
        r4 = e;
        r3 = 1002;
    L533:
        e = move-exception;
        r4 = e;
        r3 = AdError.SERVER_ERROR_CODE;
    L524:
        e = move-exception;
        if ((e instanceof IllegalStateException) == false) goto L528;
    L531:
        int r110 = 1004;
    L532:
        zzjh r21 = zzjh.zzd(e, r110);
        zzfk.zzd("ExoPlayerImplInternal", "Playback error", r21);
        zzW(true, false);
        this.zzv = this.zzv.zzd(r21);
        goto L551
    L528:
        if ((e instanceof IllegalArgumentException) == true) goto L531;
        r110 = 1000;
        goto L532
    L4:
        switch(r36.what) {
            case 0: goto L518;
            case 1: goto L514;
            case 2: goto L200;
            case 3: goto L121;
            case 4: goto L120;
            case 5: goto L119;
            case 6: goto L118;
            case 7: goto L597;
            case 8: goto L85;
            case 9: goto L81;
            case 10: goto L79;
            case 11: goto L76;
            case 12: goto L70;
            case 13: goto L45;
            case 14: goto L37;
            case 15: goto L33;
            case 16: goto L32;
            case 17: goto L28;
            case 18: goto L24;
            case 19: goto L23;
            case 20: goto L22;
            case 21: goto L21;
            case 22: goto L20;
            case 23: goto L11;
            case 24: goto L5;
            case 25: goto L9;
            case 26: goto L9;
            case 27: goto L7;
            default: goto L5;
        };     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L5:
        return false;
    L7:
        int r22 = r36.arg1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r23 = r36.arg2;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        List r24 = (List) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzw.zza(1);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzdc r25 = this.zzr.zzc(r22, r23, r24);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L8:
        zzF(r25, false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L9:
        zzL();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L20:
        zzF(this.zzr.zzb(), true);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L21:
        zzxi r26 = (zzxi) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzw.zza(1);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r25 = this.zzr.zzo(r26);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L8
    L22:
        int r27 = r36.arg1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r28 = r36.arg2;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzxi r29 = (zzxi) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzw.zza(1);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r25 = this.zzr.zzm(r27, r28, r29);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L8
    L23:
        zzld r30 = (zzld) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzw.zza(1);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzmf r31 = this.zzr;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r32 = r30.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r25 = r31.zzl(0, 0, 0, null);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L8
    L24:
        zzlc r33 = (zzlc) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r34 = r36.arg1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzw.zza(1);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzmf r35 = this.zzr;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r34 != (-1)) goto L27;
        r34 = r35.zza();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L27:
        r25 = r35.zzk(r34, zzlc.zzc(r33), zzlc.zzd(r33));     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L8
    L28:
        zzlc r37 = (zzlc) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzw.zza(1);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (zzlc.zza(r37) == (-1)) goto L31;
        this.zzH = new zzlg(new zzml(zzlc.zzc(r37), zzlc.zzd(r37)), zzlc.zza(r37), zzlc.zzb(r37));     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L31:
        r25 = this.zzr.zzn(zzlc.zzc(r37), zzlc.zzd(r37));     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L8
    L32:
        zzG((zzcl) r36.obj, false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L33:
        final zzmj r38 = (zzmj) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        Looper r39 = r38.zzb();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r39.getThread().isAlive() == true) goto L36;
        zzfk.zzf("TAG", "Trying to send message on a dead thread.");     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r38.zzh(false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L36:
        this.zzp.zzb(r39, null).zzh(new zzky(this, r38));     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L37:
        zzmj r40 = (zzmj) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r40.zzb() != this.zzj) goto L43;
        zzal(r40);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r41 = this.zzv.zze;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r41 == 3) goto L42;
        if (r41 != 2) goto L551;
    L42:
        this.zzh.zzi(2);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L43:
        this.zzh.zzc(15, r40).zza();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L76:
        int r42 = r36.arg1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzD = r42;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzq.zzq(this.zzv.zza, r42) == false) goto L78;
    L19:
        zzE(false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L78:
        zzR(true);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L19
    L79:
        zzK();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L118:
        zzW(false, true);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L119:
        this.zzu = (zzmr) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L120:
        zzS((zzcl) r36.obj);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzG(this.zzn.zzc(), true);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L121:
        zzlg r43 = (zzlg) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzw.zza(1);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        Pair r44 = zzy(this.zzv.zza, r43, true, this.zzD, this.zzE, this.zzk, this.zzl);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r44 != null) goto L124;
        Pair r111 = zzx(this.zzv.zza);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzvo r112 = (zzvo) r111.first;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        long r113 = ((Long) r111.second).longValue();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        long r114 = -9223372036854775807L;
        boolean r45 = !this.zzv.zza.zzo();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        long r46 = r113;
    L595:
    L194:
        th = th;
        zzvo r115 = r112;
    L196:
        Throwable r47 = th;
    L197:
        Throwable r116 = r47;
        long r48 = r46;
    L198:
        this.zzv = zzz(r115, r48, r114, r48, r45, 2);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        throw r116;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L591:
        if (this.zzv.zza.zzo() == false) goto L145;
        this.zzH = r43;     // Catch: Throwable -> L143
    L150:
        long r49 = r46;
        r115 = r112;
    L189:
        zzmg r50 = zzz(r115, r49, r114, r49, r45, 2);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L173:
        this.zzv = r50;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L145:
        if (r44 != null) goto L152;
        if (this.zzv.zze == 1) goto L149;
        zzU(4);     // Catch: Throwable -> L143
    L149:
        zzM(false, true, false, true);     // Catch: Throwable -> L143
        goto L150
    L152:
        if (r112.equals(this.zzv.zzb) == false) goto L175;
        zzlq r51 = this.zzq.zze();     // Catch: Throwable -> L194
        if (r51 != null) goto L156;
    L161:
        long r52 = r46;
    L162:
        r115 = r112;
    L192:
        th = th;
        goto L196
    L165:
        if (zzgd.zzu(r52) != zzgd.zzu(this.zzv.zzr)) goto L177;
        zzmg r53 = this.zzv;     // Catch: Throwable -> L192
        int r54 = r53.zze;     // Catch: Throwable -> L192
        if (r54 != 2) goto L169;
    L170:
        long r55 = r53.zzr;     // Catch: Throwable -> L192
        r50 = zzz(r115, r55, r114, r55, r45, 2);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L173
    L169:
        if (r54 == 3) goto L170;
    L177:
        if (this.zzv.zze != 4) goto L179;
        boolean r56 = true;
    L180:
        long r117 = zzv(r115, r52, r56);     // Catch: Throwable -> L192
        if (r46 == r117) goto L184;
        boolean r57 = true;
    L185:
        r45 = r45 | r57;
        zzmg r58 = this.zzv;     // Catch: Throwable -> L190
        zzdc r59 = r58.zza;     // Catch: Throwable -> L190
        zzab(r59, r115, r59, r58.zzb, r114, true);     // Catch: Throwable -> L190
        r49 = r117;
    L190:
        th = move-exception;
        r48 = r117;
        r116 = th;
        goto L198
    L184:
        r57 = false;
        goto L185
    L179:
        r56 = false;
        goto L180
    L156:
        if (r51.zzd == false) goto L161;
        if (r46 == 0) goto L161;
        r52 = r51.zza.zza(r46, this.zzu);     // Catch: Throwable -> L143
        goto L162
    L175:
        r115 = r112;
        r52 = r46;
    L143:
        th = move-exception;
        r47 = th;
        r115 = r112;
        goto L197
    L124:
        Object r118 = r44.first;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r46 = ((Long) r44.second).longValue();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r43.zzc != (-9223372036854775807L)) goto L127;
        r114 = -9223372036854775807L;
    L128:
        zzvo r60 = this.zzq.zzi(this.zzv.zza, r118, r46);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r60.zzb() == false) goto L136;
        this.zzv.zza.zzn(r60.zza, this.zzl);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzl.zze(r60.zzb) != r60.zzc) goto L133;
        this.zzl.zzj();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L133:
        r112 = r60;
        r46 = 0;
        r45 = true;
        goto L595
    L136:
        if (r43.zzc != (-9223372036854775807L)) goto L138;
        boolean r61 = true;
    L139:
        r45 = r61;
        r112 = r60;
        goto L595
    L138:
        r61 = false;
        goto L139
    L127:
        r114 = r46;
        goto L128
    L200:
        int r119 = 4;
        long r120 = SystemClock.uptimeMillis();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzh.zzf(2);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzv.zza.zzo() == false) goto L203;
    L354:
        int r62 = 3;
    L355:
        int r63 = this.zzv.zze;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r63 == 1) goto L551;
        if (r63 == r119) goto L551;
        zzlq r64 = this.zzq.zze();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r64 != null) goto L362;
        zzQ(r120, 10);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L362:
        Trace.beginSection("doSomeWork");     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzaa();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r64.zzd == false) goto L400;
        long r65 = zzgd.zzr(SystemClock.elapsedRealtime());     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r64.zza.zzj(this.zzv.zzr - this.zzm, false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        boolean r66 = true;
        boolean r67 = true;
        int r68 = 0;
    L365:
        zzmn[] r69 = this.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r70 = r69.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r68 >= 2) goto L401;
        zzmn r71 = r69[r68];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (zzaf(r71) == false) goto L399;
        r71.zzV(this.zzI, r65);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r66 == true) goto L372;
    L374:
        r66 = false;
    L376:
        if (r64.zzc[r68] == r71.zzo()) goto L378;
        boolean r72 = true;
    L379:
        if (r72 == false) goto L381;
    L383:
        boolean r121 = false;
    L384:
        if (r72 == true) goto L392;
        if (r121 == true) goto L392;
        if (r71.zzX() == true) goto L392;
        if (r71.zzW() == true) goto L392;
        boolean r73 = false;
    L393:
        if (r67 == false) goto L396;
        if (r73 == false) goto L396;
        r67 = true;
    L397:
        if (r73 == true) goto L399;
        r71.zzv();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L396:
        r67 = false;
    L392:
        r73 = true;
        goto L393
    L381:
        if (r71.zzQ() == false) goto L383;
        r121 = true;
        goto L384
    L378:
        r72 = false;
        goto L379
    L372:
        if (r71.zzW() == false) goto L374;
        r66 = true;
    L399:
        r68 = r68 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L401:
        long r74 = r64.zzf.zze;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r66 == true) goto L404;
    L416:
        zzmg r75 = this.zzv;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r75.zze != 2) goto L451;
        if (this.zzG == 0) goto L421;
        if (r67 == false) goto L451;
        if (r75.zzg == false) goto L447;
        zzlq r76 = this.zzq.zze();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (zzaj(this.zzv.zza, r76.zzf.zza) == false) goto L430;
        long r310 = this.zzO.zzb();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L431:
        zzlq r77 = this.zzq.zzd();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r77.zzr() == true) goto L434;
    L436:
        boolean r78 = false;
    L438:
        if (r77.zzf.zza.zzb() == true) goto L440;
    L442:
        boolean r79 = false;
    L443:
        if (r78 == true) goto L447;
        if (r79 == true) goto L447;
        if (this.zzf.zzi(this.zzt, this.zzv.zza, r76.zzf.zza, zzt(), this.zzn.zzc().zzc, this.zzA, r310) == false) goto L451;
    L440:
        if (r77.zzd == true) goto L442;
        r79 = true;
        goto L443
    L434:
        if (r77.zzf.zzi == false) goto L436;
        r78 = true;
        goto L438
    L430:
        r310 = -9223372036854775807L;
    L447:
        zzU(r62);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzL = null;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (zzai() == false) goto L467;
        zzac(false, false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzn.zzh();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzV();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L467:
        int r80 = 2;
        if (this.zzv.zze != 2) goto L493;
        int r81 = 0;
    L470:
        zzmn[] r82 = this.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r83 = r82.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r81 >= r80) goto L478;
        if (zzaf(r82[r81]) == false) goto L477;
        if (this.zza[r81].zzo() != r64.zzc[r81]) goto L477;
        this.zza[r81].zzv();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L477:
        r81 = r81 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r80 = 2;
        goto L470
    L478:
        zzmg r84 = this.zzv;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r84.zzg == true) goto L493;
        if (r84.zzq >= 500000) goto L493;
        if (zzae() == false) goto L493;
        if (this.zzM != (-9223372036854775807L)) goto L489;
        long r85 = SystemClock.elapsedRealtime();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L487:
        this.zzM = r85;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L495:
        if (zzai() == true) goto L497;
    L499:
        boolean r86 = false;
    L500:
        zzmg r87 = this.zzv;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        boolean r88 = r87.zzo;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r89 = r87.zze;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r89 == r119) goto L512;
        if (r86 == false) goto L505;
    L511:
        zzQ(r120, 10);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L512
    L505:
        if (r89 == 2) goto L511;
        if (r89 != r62) goto L512;
        if (this.zzG == 0) goto L512;
        zzQ(r120, 1000);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L512:
        Trace.endSection();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L497:
        if (this.zzv.zze != r62) goto L499;
        r86 = true;
        goto L500
    L489:
        if ((SystemClock.elapsedRealtime() - this.zzM) < 4000) goto L495;
        throw new IllegalStateException("Playback stuck buffering and not loading");     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L493:
        r85 = -9223372036854775807L;
        goto L487
    L421:
        if (zzag() == true) goto L447;
    L451:
        if (this.zzv.zze != r62) goto L467;
        if (this.zzG == 0) goto L455;
        if (r67 == true) goto L467;
    L458:
        zzac(zzai(), false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzU(2);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzA == true) goto L460;
    L415:
        zzX();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L467
    L460:
        zzlq r90 = this.zzq.zze();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L461:
        if (r90 == null) goto L466;
        zzzg[] r91 = r90.zzi().zzc;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r92 = r91.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r93 = 0;
    L463:
        if (r93 >= r92) goto L465;
        zzzg r94 = r91[r93];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r93 = r93 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L463
    L465:
        r90 = r90.zzg();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L461
    L466:
        this.zzO.zzc();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L415
    L455:
        if (zzag() == true) goto L467;
    L404:
        if (r64.zzd == false) goto L416;
        if (r74 == (-9223372036854775807L)) goto L410;
        if (r74 > this.zzv.zzr) goto L416;
    L410:
        if (this.zzz == false) goto L413;
        this.zzz = false;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzT(false, this.zzv.zzm, false, 5);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L413:
        if (r64.zzf.zzi == false) goto L416;
        zzU(r119);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L415
    L400:
        r64.zza.zzk();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r66 = true;
        r67 = true;
        goto L401
    L203:
        if (this.zzr.zzj() == false) goto L354;
        this.zzq.zzl(this.zzI);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzq.zzo() == false) goto L214;
        zzlr r95 = this.zzq.zzg(this.zzI, this.zzv);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r95 == null) goto L214;
        zzlq r96 = this.zzq.zzc(r95);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r96.zza.zzl(this, r95.zzb);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzq.zze() != r96) goto L212;
        zzO(r95.zzb);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L212:
        zzE(false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L214:
        if (this.zzC == false) goto L216;
        this.zzC = zzae();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzY();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L217:
        zzlq r97 = this.zzq.zzf();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r97 != null) goto L221;
    L289:
        zzlq r98 = this.zzq.zzf();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r98 != null) goto L292;
    L314:
        boolean r99 = false;
    L316:
        if (zzai() == false) goto L353;
        if (this.zzz == true) goto L353;
        zzlq r100 = this.zzq.zze();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r100 == null) goto L353;
        zzlq r101 = r100.zzg();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r101 == null) goto L353;
        if (this.zzI < r101.zzf()) goto L353;
        if (r101.zzg == false) goto L353;
        if (r99 == false) goto L329;
        zzJ();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L329:
        zzlq r102 = this.zzq.zza();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r102.getClass();
        if (this.zzv.zzb.zza.equals(r102.zzf.zza.zza) == false) goto L341;
        zzvo r103 = this.zzv.zzb;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r103.zzb != (-1)) goto L341;
        zzvo r104 = r102.zzf.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r104.zzb != (-1)) goto L341;
        if (r103.zze == r104.zze) goto L341;
        boolean r105 = true;
    L342:
        zzlr r106 = r102.zzf;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzvo r107 = r106.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        long r108 = r106.zzb;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzv = zzz(r107, r108, r106.zzc, r108, !r105, 0);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzN();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzaa();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzv.zze != 3) goto L345;
        zzV();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L345:
        zzzn r109 = this.zzq.zze().zzi();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r122 = 0;
    L346:
        int r123 = this.zza.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r122 >= 2) goto L352;
        if (r109.zzb(r122) == false) goto L351;
        this.zza[r122].zzs();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L351:
        r122 = r122 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L346
    L352:
        r99 = true;
    L341:
        r105 = false;
    L353:
        r62 = 3;
        r119 = 4;
        goto L355
    L292:
        if (this.zzq.zze() == r98) goto L314;
        if (r98.zzg == true) goto L314;
        zzlq r124 = this.zzq.zzf();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzzn r125 = r124.zzi();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r126 = 0;
        boolean r127 = false;
    L297:
        zzmn[] r128 = this.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r129 = r128.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r126 >= 2) goto L312;
        zzmn r130 = r128[r126];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (zzaf(r130) == false) goto L311;
        zzxf r131 = r130.zzo();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzxf r132 = r124.zzc[r126];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r125.zzb(r126) == false) goto L305;
        if (r131 == r132) goto L311;
    L305:
        if (r130.zzR() == true) goto L308;
        r130.zzH(zzak(r125.zzc[r126]), r124.zzc[r126], r124.zzf(), r124.zze(), r124.zzf.zza);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L311
    L308:
        if (r130.zzW() == false) goto L310;
        zzA(r130);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L311
    L310:
        r127 = true;
    L311:
        r126 = r126 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L297
    L312:
        if (r127 == true) goto L314;
        zzB();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L314
    L221:
        if (r97.zzg() == null) goto L269;
        if (this.zzz == true) goto L269;
        zzlq r133 = this.zzq.zzf();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r133.zzd == false) goto L289;
        int r134 = 0;
    L228:
        zzmn[] r135 = this.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r136 = r135.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r134 >= 2) goto L238;
        zzmn r137 = r135[r134];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzxf r138 = r133.zzc[r134];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r137.zzo() != r138) goto L289;
        if (r138 == null) goto L236;
        if (r137.zzQ() == true) goto L236;
        r133.zzg();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        boolean r139 = r133.zzf.zzf;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L236:
        r134 = r134 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L228
    L238:
        if (r97.zzg().zzd == false) goto L240;
    L241:
        zzzn r140 = r97.zzi();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzlq r141 = this.zzq.zzb();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzzn r142 = r141.zzi();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzdc r143 = this.zzv.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzzn r210 = r142;
        zzab(r143, r141.zzf.zza, r143, r97.zzf.zza, -9223372036854775807L, false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r141.zzd == true) goto L244;
    L255:
        int r144 = 0;
    L256:
        int r145 = this.zza.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r144 >= 2) goto L289;
        boolean r146 = r140.zzb(r144);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzzn r147 = r210;
        boolean r148 = r147.zzb(r144);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r146 == false) goto L267;
        if (this.zza[r144].zzR() == true) goto L267;
        this.zzc[r144].zzb();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzmq r149 = r140.zzb[r144];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzmq r150 = r147.zzb[r144];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r148 == true) goto L265;
    L266:
        zzan(this.zza[r144], r141.zzf());     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L267
    L265:
        if (r150.equals(r149) == false) goto L266;
    L267:
        r144 = r144 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r210 = r147;
        goto L256
    L244:
        if (r141.zza.zzd() == (-9223372036854775807L)) goto L255;
        long r151 = r141.zzf();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzmn[] r152 = this.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r153 = r152.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r154 = 0;
    L247:
        if (r154 >= 2) goto L253;
        zzmn r155 = r152[r154];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r155.zzo() == null) goto L251;
        zzan(r155, r151);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L251:
        r154 = r154 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L247
    L253:
        if (r141.zzr() == true) goto L289;
        this.zzq.zzn(r141);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzE(false);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzI();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L289
    L240:
        if (this.zzI < r97.zzg().zzf()) goto L289;
    L269:
        if (r97.zzf.zzi == false) goto L271;
    L272:
        int r156 = 0;
    L273:
        zzmn[] r157 = this.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r158 = r157.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r156 >= 2) goto L289;
        zzmn r159 = r157[r156];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzxf r160 = r97.zzc[r156];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r160 == null) goto L288;
        if (r159.zzo() != r160) goto L288;
        if (r159.zzQ() == false) goto L288;
        long r161 = r97.zzf.zze;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r161 != (-9223372036854775807L)) goto L284;
    L286:
        long r162 = -9223372036854775807L;
    L287:
        zzan(r159, r162);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L288
    L284:
        if (r161 == Long.MIN_VALUE) goto L286;
        r162 = r97.zze() + r161;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L288:
        r156 = r156 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L273
    L271:
        if (this.zzz == false) goto L289;
    L216:
        zzI();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L217
    L518:
        this.zzw.zza(1);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzM(false, false, false, true);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzf.zzc(this.zzt);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (true == this.zzv.zza.zzo()) goto L521;
        int r163 = 2;
    L522:
        zzU(r163);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzr.zzg(this.zzg);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzh.zzi(2);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L521:
        r163 = 4;
        goto L522
    L597:
        zzM(true, false, true, false);     // Catch: Throwable -> L106
        int r164 = 0;
    L91:
        int r165 = this.zza.length;     // Catch: Throwable -> L106
        if (r164 >= 2) goto L94;
        this.zzc[r164].zzp();     // Catch: Throwable -> L106
        this.zza[r164].zzG();     // Catch: Throwable -> L106
        r164 = r164 + 1;     // Catch: Throwable -> L106
        goto L91
    L94:
        this.zzf.zzd(this.zzt);     // Catch: Throwable -> L106
        zzU(1);     // Catch: Throwable -> L106
        HandlerThread r166 = this.zzi;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r166 == null) goto L98;
        r166.quit();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L98:
        monitor-enter(this);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzx = true;     // Catch: Throwable -> L102
        notifyAll();     // Catch: Throwable -> L102
        monitor-exit(this);     // Catch: Throwable -> L102
        return true;
    L102:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L106:
        th = move-exception;
        HandlerThread r167 = this.zzi;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r167 == null) goto L110;
        r167.quit();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L110:
        monitor-enter(this);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzx = true;     // Catch: Throwable -> L114
        notifyAll();     // Catch: Throwable -> L114
        throw th;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L114:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L11:
        if (r36.arg1 == 0) goto L13;
        boolean r168 = true;
    L14:
        this.zzy = r168;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzN();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzz == false) goto L551;
        if (this.zzq.zzf() == this.zzq.zze()) goto L551;
        zzR(true);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L19
    L13:
        r168 = false;
        goto L14
    L45:
        if (r36.arg1 == 0) goto L47;
        boolean r169 = true;
    L48:
        AtomicBoolean r170 = (AtomicBoolean) r36.obj;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzF == r169) goto L60;
        this.zzF = r169;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r169 == true) goto L60;
        zzmn[] r171 = this.zza;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r172 = r171.length;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        int r173 = 0;
    L53:
        if (r173 >= 2) goto L60;
        zzmn r174 = r171[r173];     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (zzaf(r174) == true) goto L59;
        if (this.zzb.remove(r174) == false) goto L59;
        r174.zzI();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L59:
        r173 = r173 + 1;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L60:
        if (r170 == null) goto L551;
        monitor-enter(this);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r170.set(true);     // Catch: Throwable -> L65
        notifyAll();     // Catch: Throwable -> L65
        monitor-exit(this);     // Catch: Throwable -> L65
    L65:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L47:
        r169 = false;
        goto L48
    L70:
        if (r36.arg1 == 0) goto L72;
        boolean r175 = true;
    L73:
        this.zzE = r175;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (this.zzq.zzr(this.zzv.zza, r175) == true) goto L19;
        zzR(true);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L19
    L72:
        r175 = false;
        goto L73
    L81:
        if (this.zzq.zzm((zzvm) r36.obj) == false) goto L551;
        this.zzq.zzl(this.zzI);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
    L83:
        zzI();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L85:
        if (this.zzq.zzm((zzvm) r36.obj) == false) goto L551;
        zzlq r176 = this.zzq.zzd();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        r176.zzl(this.zzn.zzc().zzc, this.zzv.zza);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzZ(r176.zzf.zza, r176.zzh(), r176.zzi());     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        if (r176 != this.zzq.zze()) goto L83;
        zzO(r176.zzf.zzb);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzB();     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzmg r177 = this.zzv;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        zzvo r178 = r177.zzb;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        long r179 = r176.zzf.zzb;     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        this.zzv = zzz(r178, r179, r177.zzc, r179, false, 5);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L83
    L514:
        if (r36.arg1 == 0) goto L516;
        boolean r180 = true;
    L517:
        zzT(r180, r36.arg2, true, 1);     // Catch: RuntimeException -> L524 IOException -> L533 zzup -> L535 zzhc -> L537 zzch -> L539 zzsm -> L548 zzjh -> L552
        goto L551
    L516:
        r180 = false;
        goto L517
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zza(zzcl r3) {
        this.zzh.zzc(16, r3).zza();
    }

    public final Looper zzb() {
        return this.zzj;
    }

    final /* synthetic */ Boolean zze() {
        return Boolean.valueOf(this.zzx);
    }

    @Override // com.google.android.gms.internal.ads.zzxg
    public final /* bridge */ /* synthetic */ void zzg(zzxh r3) {
        this.zzh.zzc(9, (zzvm) r3).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzme
    public final void zzh() {
        this.zzh.zzi(22);
    }

    @Override // com.google.android.gms.internal.ads.zzvl
    public final void zzi(zzvm r3) {
        this.zzh.zzc(8, r3).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzzl
    public final void zzj() {
        this.zzh.zzi(10);
    }

    public final void zzk() {
        this.zzh.zzb(0).zza();
    }

    public final void zzl(zzdc r2, int r3, long r4) {
        zzlg r0 = new zzlg(r2, r3, r4);
        this.zzh.zzc(3, r0).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzmh
    public final synchronized void zzm(zzmj r3) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.zzx == false) goto L6;
    L11:
        zzfk.zzf("ExoPlayerImplInternal", "Ignoring messages sent after release.");     // Catch: Throwable -> L14
        r3.zzh(false);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L6:
        if (this.zzj.getThread().isAlive() == false) goto L11;
        this.zzh.zzc(14, r3).zza();     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    public final void zzn(boolean r3, int r4) {
        this.zzh.zzd(1, r3 ? 1 : 0, r4).zza();
    }

    public final void zzo() {
        this.zzh.zzb(6).zza();
    }

    public final synchronized boolean zzp() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.zzx == true) goto L12;
        if (this.zzj.getThread().isAlive() == false) goto L12;
        this.zzh.zzi(7);     // Catch: Throwable -> L14
        zzad(new zzkx(this), this.zzs);     // Catch: Throwable -> L14
        boolean r0 = this.zzx;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r0;
    L12:
        monitor-exit(this);
        return true;
    }

    public final void zzq(List r9, int r10, long r11, zzxi r13) {
        zzlc r7 = new zzlc(r9, r13, r10, r11, null);
        this.zzh.zzc(17, r7).zza();
    }
}
