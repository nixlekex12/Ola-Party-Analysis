package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzlq {
    public final zzvm zza;
    public final Object zzb;
    public final zzxf[] zzc;
    public boolean zzd;
    public boolean zze;
    public zzlr zzf;
    public boolean zzg;
    private final boolean[] zzh;
    private final zzmp[] zzi;
    private final zzzm zzj;
    private final zzmf zzk;

    @Nullable
    private zzlq zzl;
    private zzxr zzm;
    private zzzn zzn;
    private long zzo;

    public zzlq(zzmp[] r8, long r9, zzzm r11, zzzv r12, zzmf r13, zzlr r14, zzzn r15) {
        this.zzi = r8;
        this.zzo = r9;
        this.zzj = r11;
        this.zzk = r13;
        zzvo r10 = r14.zza;
        this.zzb = r10.zza;
        this.zzf = r14;
        this.zzm = zzxr.zza;
        this.zzn = r15;
        this.zzc = new zzxf[2];
        this.zzh = new boolean[2];
        long r16 = r14.zzb;
        long r5 = r14.zzd;
        zzvm r1 = r13.zzp(r10, r12, r16);
        if (r5 == (-9223372036854775807L)) goto L5;
        r1 = new zzus(r1, true, 0, r5);
    L5:
        this.zza = r1;
    }

    private final void zzs() {
        if (zzu() == false) goto L8;
        int r0 = 0;
    L5:
        zzzn r1 = this.zzn;
        if (r0 >= r1.zza) goto L10;
        r1.zzb(r0);
        zzzg r2 = this.zzn.zzc[r0];
        r0 = r0 + 1;
        goto L5
    L10:
        return;
    }

    private final void zzt() {
        if (zzu() == false) goto L8;
        int r0 = 0;
    L5:
        zzzn r1 = this.zzn;
        if (r0 >= r1.zza) goto L10;
        r1.zzb(r0);
        zzzg r2 = this.zzn.zzc[r0];
        r0 = r0 + 1;
        goto L5
    L10:
        return;
    }

    private final boolean zzu() {
        if (this.zzl != null) goto L6;
        return true;
    L6:
        return false;
    }

    public final long zza(zzzn r7, long r8, boolean r10) {
        return zzb(r7, r8, false, new boolean[2]);
    }

    public final long zzb(zzzn r15, long r16, boolean r18, boolean[] r19) {
        int r3 = 0;
    L3:
        boolean r5 = true;
        if (r3 >= r15.zza) goto L12;
        boolean[] r4 = this.zzh;
        if (r18 == false) goto L8;
    L10:
        r5 = false;
    L11:
        r4[r3] = r5;
        r3 = r3 + 1;
        goto L3
    L8:
        if (r15.zza(this.zzn, r3) == false) goto L10;
    L12:
        int r6 = 0;
    L13:
        zzmp[] r7 = this.zzi;
        if (r6 >= 2) goto L16;
        r7[r6].zzb();
        r6 = r6 + 1;
        goto L13
    L16:
        zzs();
        this.zzn = r15;
        zzt();
        long r8 = this.zza.zzf(r15.zzc, this.zzh, this.zzc, r19, r16);
        int r9 = 0;
    L17:
        zzmp[] r10 = this.zzi;
        if (r9 >= 2) goto L20;
        r10[r9].zzb();
        r9 = r9 + 1;
        goto L17
    L20:
        this.zze = false;
        int r11 = 0;
    L21:
        zzxf[] r12 = this.zzc;
        if (r11 >= 2) goto L32;
        if (r12[r11] == null) goto L27;
        zzeq.zzf(r15.zzb(r11));
        this.zzi[r11].zzb();
        this.zze = true;
    L31:
        r11 = r11 + 1;
        goto L21
    L27:
        if (r15.zzc[r11] != null) goto L29;
        boolean r13 = true;
    L30:
        zzeq.zzf(r13);
        goto L31
    L29:
        r13 = false;
        goto L30
    L32:
        return r8;
    }

    public final long zzc() {
        if (this.zzd == true) goto L7;
        return this.zzf.zzb;
    L7:
        if (this.zze == false) goto L9;
        long r3 = this.zza.zzb();
    L11:
        if (r3 == Long.MIN_VALUE) goto L13;
        return r3;
    L13:
        return this.zzf.zze;
    L9:
        r3 = Long.MIN_VALUE;
        goto L11
    }

    public final long zzd() {
        if (this.zzd == true) goto L7;
        return 0;
    L7:
        return this.zza.zzc();
    }

    public final long zze() {
        return this.zzo;
    }

    public final long zzf() {
        return this.zzf.zzb + this.zzo;
    }

    @Nullable
    public final zzlq zzg() {
        return this.zzl;
    }

    public final zzxr zzh() {
        return this.zzm;
    }

    public final zzzn zzi() {
        return this.zzn;
    }

    public final zzzn zzj(float r4, zzdc r5) throws zzjh {
        zzxr r6 = this.zzm;
        zzvo r0 = this.zzf.zza;
        zzzn r7 = this.zzj.zzp(this.zzi, r6, r0, r5);
        zzzg[] r8 = r7.zzc;
        int r1 = r8.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        zzzg r3 = r8[r2];
        r2 = r2 + 1;
        goto L3
    L5:
        return r7;
    }

    public final void zzk(long r3, float r5, long r6) {
        zzeq.zzf(zzu());
        long r4 = r3 - this.zzo;
        zzlm r0 = new zzlm();
        r0.zze(r4);
        r0.zzf(r5);
        r0.zzd(r6);
        zzlo r7 = new zzlo(r0, null);
        this.zza.zzo(r7);
    }

    public final void zzl(float r7, zzdc r8) throws zzjh {
        this.zzd = true;
        this.zzm = this.zza.zzh();
        zzzn r9 = zzj(r7, r8);
        zzlr r10 = this.zzf;
        long r0 = r10.zzb;
        long r2 = r10.zze;
        if (r2 != (-9223372036854775807L)) goto L5;
    L7:
        long r11 = zza(r9, r0, false);
        long r1 = this.zzo;
        zzlr r3 = this.zzf;
        this.zzo = r1 + (r3.zzb - r11);
        this.zzf = r3.zzb(r11);
        return;
    L5:
        if (r0 < r2) goto L7;
        r0 = Math.max(0, r2 - 1);
        goto L7
    }

    public final void zzm(long r4) {
        zzeq.zzf(zzu());
        if (this.zzd == false) goto L6;
        this.zza.zzm(r4 - this.zzo);
        return;
    }

    public final void zzn() {
        zzs();
        zzvm r0 = this.zza;
        boolean r1 = r0 instanceof zzus;     // Catch: RuntimeException -> L10
        zzmf r2 = this.zzk;
        if (r1 == false) goto L8;
        r2.zzi(((zzus) r0).zza);     // Catch: RuntimeException -> L10
        return;
    L8:
        r2.zzi(r0);     // Catch: RuntimeException -> L10
        return;
    L10:
        e = move-exception;
        zzfk.zzd("MediaPeriodHolder", "Period release failed.", e);
    }

    public final void zzo(@Nullable zzlq r2) {
        if (r2 != this.zzl) goto L5;
        return;
    L5:
        zzs();
        this.zzl = r2;
        zzt();
    }

    public final void zzp(long r1) {
        this.zzo = 1000000000000L;
    }

    public final void zzq() {
        zzvm r0 = this.zza;
        if ((r0 instanceof zzus) == false) goto L9;
        long r1 = this.zzf.zzd;
        if (r1 != (-9223372036854775807L)) goto L7;
        r1 = Long.MIN_VALUE;
    L7:
        ((zzus) r0).zzn(0, r1);
        return;
    }

    public final boolean zzr() {
        if (this.zzd == true) goto L5;
    L10:
        return false;
    L5:
        if (this.zze == true) goto L7;
        return true;
    L7:
        if (this.zza.zzb() != Long.MIN_VALUE) goto L10;
        return true;
    }
}
