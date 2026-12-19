package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzmg {
    private static final zzvo zzt = null;
    public final zzdc zza;
    public final zzvo zzb;
    public final long zzc;
    public final long zzd;
    public final int zze;

    @Nullable
    public final zzjh zzf;
    public final boolean zzg;
    public final zzxr zzh;
    public final zzzn zzi;
    public final List zzj;
    public final zzvo zzk;
    public final boolean zzl;
    public final int zzm;
    public final zzcl zzn;
    public final boolean zzo;
    public volatile long zzp;
    public volatile long zzq;
    public volatile long zzr;
    public volatile long zzs;

    static {
        zzt = new zzvo(new Object(), -1);
    }

    public zzmg(zzdc r4, zzvo r5, long r6, long r8, int r10, @Nullable zzjh r11, boolean r12, zzxr r13, zzzn r14, List r15, zzvo r16, boolean r17, int r18, zzcl r19, long r20, long r22, long r24, long r26, boolean r28) {
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        this.zzd = r8;
        this.zze = r10;
        this.zzf = r11;
        this.zzg = r12;
        this.zzh = r13;
        this.zzi = r14;
        this.zzj = r15;
        this.zzk = r16;
        this.zzl = r17;
        this.zzm = r18;
        this.zzn = r19;
        this.zzp = r20;
        this.zzq = r22;
        this.zzr = r24;
        this.zzs = r26;
    }

    public static zzmg zzg(zzzn r27) {
        zzdc r1 = zzdc.zza;
        zzvo r13 = zzt;
        return new zzmg(r1, r13, -9223372036854775807L, 0, 1, null, false, zzxr.zza, r27, zzgbc.zzm(), r13, false, 0, zzcl.zza, 0, 0, 0, 0, false);
    }

    public static zzvo zzh() {
        return zzt;
    }

    @CheckResult
    public final zzmg zza(zzvo r29) {
        boolean r15 = this.zzl;
        int r2 = this.zzm;
        zzcl r3 = this.zzn;
        long r4 = this.zzp;
        long r5 = this.zzq;
        long r6 = this.zzr;
        long r7 = this.zzs;
        return new zzmg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, r29, r15, r2, r3, r4, r5, r6, r7, false);
    }

    @CheckResult
    public final zzmg zzb(zzvo r29, long r30, long r32, long r34, long r36, zzxr r38, zzzn r39, List r40) {
        zzvo r14 = this.zzk;
        boolean r15 = this.zzl;
        int r2 = this.zzm;
        zzcl r3 = this.zzn;
        long r8 = this.zzp;
        long r24 = SystemClock.elapsedRealtime();
        int r9 = this.zze;
        zzjh r10 = this.zzf;
        boolean r11 = this.zzg;
        return new zzmg(this.zza, r29, r32, r34, r9, r10, r11, r38, r39, r40, r14, r15, r2, r3, r8, r36, r30, r24, false);
    }

    @CheckResult
    public final zzmg zzc(boolean r29, int r30) {
        zzcl r2 = this.zzn;
        long r3 = this.zzp;
        long r4 = this.zzq;
        long r5 = this.zzr;
        long r6 = this.zzs;
        return new zzmg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, r29, r30, r2, r3, r4, r5, r6, false);
    }

    @CheckResult
    public final zzmg zzd(@Nullable zzjh r29) {
        boolean r10 = this.zzg;
        zzxr r11 = this.zzh;
        zzzn r12 = this.zzi;
        List r13 = this.zzj;
        zzvo r14 = this.zzk;
        boolean r15 = this.zzl;
        int r2 = this.zzm;
        zzcl r3 = this.zzn;
        long r4 = this.zzp;
        long r5 = this.zzq;
        long r6 = this.zzr;
        long r7 = this.zzs;
        return new zzmg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, r29, r10, r11, r12, r13, r14, r15, r2, r3, r4, r5, r6, r7, false);
    }

    @CheckResult
    public final zzmg zze(int r29) {
        zzjh r9 = this.zzf;
        boolean r10 = this.zzg;
        zzxr r11 = this.zzh;
        zzzn r12 = this.zzi;
        List r13 = this.zzj;
        zzvo r14 = this.zzk;
        boolean r15 = this.zzl;
        int r2 = this.zzm;
        zzcl r3 = this.zzn;
        long r4 = this.zzp;
        long r5 = this.zzq;
        long r6 = this.zzr;
        long r7 = this.zzs;
        return new zzmg(this.zza, this.zzb, this.zzc, this.zzd, r29, r9, r10, r11, r12, r13, r14, r15, r2, r3, r4, r5, r6, r7, false);
    }

    @CheckResult
    public final zzmg zzf(zzdc r30) {
        return new zzmg(r30, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, this.zzr, this.zzs, false);
    }

    public final boolean zzi() {
        if (this.zze == 3) goto L5;
        return false;
    L5:
        if (this.zzl == true) goto L7;
        return false;
    L7:
        if (this.zzm != 0) goto L13;
        return true;
    L13:
        return false;
    }
}
