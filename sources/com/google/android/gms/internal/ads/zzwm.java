package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzwm implements zzaae, zzvd {
    final /* synthetic */ zzwr zza;
    private final long zzb;
    private final Uri zzc;
    private final zzid zzd;
    private final zzwg zze;
    private final zzadx zzf;
    private final zzeu zzg;
    private final zzaeq zzh;
    private volatile boolean zzi;
    private boolean zzj;
    private long zzk;
    private zzhh zzl;

    @Nullable
    private zzafa zzm;
    private boolean zzn;

    public zzwm(zzwr r1, Uri r2, zzhb r3, zzwg r4, zzadx r5, zzeu r6) {
        this.zza = r1;
        this.zzc = r2;
        this.zzd = new zzid(r3);
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = new zzaeq();
        this.zzj = true;
        this.zzb = zzvf.zza();
        this.zzl = zzi(0);
    }

    static /* bridge */ /* synthetic */ long zzb(zzwm r2) {
        return r2.zzb;
    }

    static /* bridge */ /* synthetic */ long zzc(zzwm r2) {
        return r2.zzk;
    }

    static /* bridge */ /* synthetic */ zzhh zzd(zzwm r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ zzid zze(zzwm r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ void zzf(zzwm r1, long r2, long r4) {
        r1.zzh.zza = r2;
        r1.zzk = r4;
        r1.zzj = true;
        r1.zzn = false;
    }

    private final zzhh zzi(long r3) {
        zzhf r0 = new zzhf();
        r0.zzd(this.zzc);
        r0.zzc(r3);
        r0.zza(6);
        r0.zzb(zzwr.zzz());
        return r0.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzvd
    public final void zza(zzfu r12) {
        if (this.zzn == true) goto L5;
        long r2 = this.zzk;
    L6:
        int r8 = r12.zzb();
        zzafa r4 = this.zzm;
        r4.getClass();
        zzaey.zzb(r4, r12, r8);
        r4.zzs(r2, 1, r8, 0, null);
        this.zzn = true;
        return;
    L5:
        r2 = Math.max(zzwr.zzr(this.zza, true), this.zzk);
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzaae
    public final void zzg() {
        this.zzi = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaae
    public final void zzh() throws IOException {
    L4:
        if (this.zzi == true) goto L109;
        long r13 = this.zzh.zza;     // Catch: Throwable -> L100
        zzhh r6 = zzi(r13);     // Catch: Throwable -> L100
        this.zzl = r6;     // Catch: Throwable -> L100
        long r7 = this.zzd.zzb(r6);     // Catch: Throwable -> L100
        if (this.zzi == true) goto L8;
        if (r7 == (-1)) goto L17;
        r7 = r7 + r13;
        zzwr.zzC(this.zza);     // Catch: Throwable -> L100
    L17:
        long r15 = r7;
        zzwr r8 = this.zza;     // Catch: Throwable -> L100
        Map r9 = this.zzd.zze();     // Catch: Throwable -> L100
        List r10 = (List) r9.get("icy-br");     // Catch: Throwable -> L100
        if (r10 == null) goto L29;
        String r11 = (String) r10.get(0);     // Catch: Throwable -> L100
        int r12 = Integer.parseInt(r11) * 1000;
        if (r12 <= 0) goto L118;
        int r18 = r12;
        boolean r2 = true;
    L30:
        List r3 = (List) r9.get("icy-genre");     // Catch: Throwable -> L100
        zzaha r14 = null;
        if (r3 == null) goto L33;
        String r19 = (String) r3.get(0);     // Catch: Throwable -> L100
        r2 = true;
    L34:
        List r4 = (List) r9.get("icy-name");     // Catch: Throwable -> L100
        if (r4 == null) goto L37;
        String r20 = (String) r4.get(0);     // Catch: Throwable -> L100
        r2 = true;
    L38:
        List r5 = (List) r9.get("icy-url");     // Catch: Throwable -> L100
        if (r5 == null) goto L41;
        String r21 = (String) r5.get(0);     // Catch: Throwable -> L100
        r2 = true;
    L42:
        List r16 = (List) r9.get("icy-pub");     // Catch: Throwable -> L100
        if (r16 == null) goto L45;
        boolean r22 = ((String) r16.get(0)).equals("1");     // Catch: Throwable -> L100
        r2 = true;
    L46:
        List r17 = (List) r9.get("icy-metaint");     // Catch: Throwable -> L100
        if (r17 == null) goto L56;
        String r23 = (String) r17.get(0);     // Catch: Throwable -> L100
        int r24 = Integer.parseInt(r23);     // Catch: NumberFormatException -> L54 Throwable -> L100
        if (r24 <= 0) goto L124;
        int r25 = r24;
        r2 = true;
    L57:
        if (r2 == false) goto L59;
        r14 = new zzaha(r18, r19, r20, r21, r22, r25);     // Catch: Throwable -> L100
    L59:
        zzwr.zzB(r8, r14);     // Catch: Throwable -> L100
        zzid r26 = this.zzd;     // Catch: Throwable -> L100
        zzwr r27 = this.zza;     // Catch: Throwable -> L100
        if (zzwr.zzx(r27) != null) goto L62;
    L64:
        zzu r28 = r26;
    L65:
        this.zze.zzd(r28, this.zzc, this.zzd.zze(), r13, r15, this.zzf);     // Catch: Throwable -> L100
        if (zzwr.zzx(this.zza) == null) goto L69;
        this.zze.zzc();     // Catch: Throwable -> L100
    L69:
        if (this.zzj == false) goto L77;
        this.zze.zzf(r13, this.zzk);     // Catch: Throwable -> L100
        this.zzj = false;     // Catch: Throwable -> L74
    L74:
        th = th;
    L102:
        int r29 = 1;
        int r30 = 0;
    L103:
        if (r30 == r29) goto L107;
        zzwg r31 = this.zze;
        if (r31.zzb() == (-1)) goto L107;
        this.zzh.zza = r31.zzb();
    L107:
        zzhd.zza(this.zzd);
        throw th;
    L77:
        long r110 = r13;
        int r32 = 0;
    L78:
        if (r32 != 0) goto L90;
    L88:
        th = th;
        r30 = r32;
        r29 = 1;
        goto L103
    L80:
        if (this.zzi == true) goto L87;
        this.zzg.zza();     // Catch: InterruptedException -> L85 Throwable -> L88
        r32 = this.zze.zza(this.zzh);     // Catch: Throwable -> L88
        long r33 = this.zze.zzb();     // Catch: Throwable -> L88
        if (r33 <= (zzwr.zzn(this.zza) + r110)) goto L78;
        this.zzg.zzc();     // Catch: Throwable -> L88
        zzwr r34 = this.zza;     // Catch: Throwable -> L88
        zzwr.zzs(r34).post(zzwr.zzy(r34));     // Catch: Throwable -> L88
        r110 = r33;
        goto L78
    L86:
        throw new InterruptedIOException();     // Catch: Throwable -> L88
    L87:
        int r35 = 1;
        r32 = 0;
    L91:
        if (r32 != r35) goto L93;
        int r36 = 0;
    L97:
        zzhd.zza(this.zzd);
        if (r36 == 0) goto L4;
        return;
    L93:
        zzwg r37 = this.zze;
        if (r37.zzb() == (-1)) goto L96;
        this.zzh.zza = r37.zzb();
    L96:
        r36 = r32;
        goto L97
    L90:
        r35 = 1;
        goto L91
    L62:
        if (zzwr.zzx(r27).zzf == (-1)) goto L64;
        zzve r38 = new zzve(r26, zzwr.zzx(r27).zzf, this);     // Catch: Throwable -> L100
        zzafa r39 = this.zza.zzv();     // Catch: Throwable -> L100
        this.zzm = r39;     // Catch: Throwable -> L100
        r39.zzl(zzwr.zzt());     // Catch: Throwable -> L100
        r28 = r38;
        goto L65
    L124:
        zzfk.zzf("IcyHeaders", "Invalid metadata interval: " + r23);     // Catch: NumberFormatException -> L110 Throwable -> L100
    L55:
        zzfk.zzf("IcyHeaders", "Invalid metadata interval: ".concat(String.valueOf(r23)));     // Catch: Throwable -> L100
        r25 = r24;
    L54:
        r24 = -1;
    L56:
        r25 = -1;
        goto L57
    L45:
        r22 = false;
        goto L46
    L41:
        r21 = null;
        goto L42
    L37:
        r20 = null;
        goto L38
    L33:
        r19 = null;
        goto L34
    L118:
        zzfk.zzf("IcyHeaders", "Invalid bitrate: " + r11);     // Catch: NumberFormatException -> L111 Throwable -> L100
    L28:
        zzfk.zzf("IcyHeaders", "Invalid bitrate header: ".concat(String.valueOf(r11)));     // Catch: Throwable -> L100
        r18 = r12;
        r2 = false;
    L27:
        r12 = -1;
    L29:
        r2 = false;
        r18 = -1;
        goto L30
    L8:
        zzwg r0 = this.zze;
        if (r0.zzb() == (-1)) goto L11;
        this.zzh.zza = r0.zzb();
    L11:
        zzhd.zza(this.zzd);
        return;
    L100:
        th = th;
        goto L102
    }
}
