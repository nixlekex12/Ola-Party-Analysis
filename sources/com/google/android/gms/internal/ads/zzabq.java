package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabq {
    private final zzabp zza;
    private final zzabu zzb;
    private boolean zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private boolean zzi;
    private float zzj;
    private zzer zzk;

    public zzabq(Context r1, zzabp r2, long r3) {
        this.zza = r2;
        this.zzb = new zzabu(r1);
        this.zzd = 0;
        this.zze = -9223372036854775807L;
        this.zzg = -9223372036854775807L;
        this.zzh = -9223372036854775807L;
        this.zzj = 1.0f;
        this.zzk = zzer.zza;
    }

    private final void zzq(int r2) {
        this.zzd = Math.min(this.zzd, r2);
    }

    public final int zza(long r19, long r21, long r23, long r25, boolean r27, zzabo r28) throws zzjh {
        zzabo.zzg(r28);
        if (this.zze != (-9223372036854775807L)) goto L6;
        this.zze = r21;
    L6:
        if (this.zzg == r19) goto L8;
        this.zzb.zzd(r19);
        this.zzg = r19;
    L8:
        long r1 = (long) ((r19 - r21) / this.zzj);
        if (this.zzc == false) goto L11;
        r1 = r1 - (zzgd.zzr(SystemClock.elapsedRealtime()) - r23);
    L11:
        zzabo.zze(r28, r1);
        long r2 = zzabo.zza(r28);
        boolean r14 = false;
        if (this.zzh != (-9223372036854775807L)) goto L14;
    L16:
        int r6 = this.zzd;
        if (r6 == 0) goto L34;
        if (r6 == 1) goto L35;
        if (r6 == 2) goto L31;
        if (r6 != 3) goto L29;
        long r7 = zzgd.zzr(SystemClock.elapsedRealtime()) - this.zzf;
        if (this.zzc == true) goto L24;
    L37:
        if (this.zzc == true) goto L39;
    L66:
        return 5;
    L39:
        if (r21 == this.zze) goto L66;
        zzabu r3 = this.zzb;
        long r8 = System.nanoTime();
        zzabo.zzf(r28, r3.zza((zzabo.zza(r28) * 1000) + r8));
        zzabo.zze(r28, (zzabo.zzb(r28) - r8) / 1000);
        if (this.zzh != (-9223372036854775807L)) goto L44;
    L46:
        zzabp r4 = this.zza;
        if (zzabo.zza(r28) >= (-500000)) goto L55;
        if (r27 == true) goto L55;
        if (((zzabj) r4).zzaP(r21, r14) == false) goto L55;
        return 4;
    L55:
        if (zzabo.zza(r28) >= (-30000)) goto L63;
        if (r27 == true) goto L63;
        if (r14 == false) goto L60;
        return 3;
    L60:
        return 2;
    L63:
        if (zzabo.zza(r28) <= 50000) goto L65;
        return 5;
    L65:
        return 1;
    L44:
        if (this.zzi == true) goto L46;
        r14 = true;
        goto L46
    L24:
        if (r2 >= (-30000)) goto L37;
        if (r7 <= 100000) goto L37;
    L29:
        throw new IllegalStateException();
    L31:
        if (r21 < r25) goto L37;
    L35:
        return 0;
    L34:
        if (this.zzc == false) goto L37;
    L14:
        if (this.zzi == true) goto L16;
        goto L16
    }

    public final void zzb() {
        if (this.zzd != 0) goto L6;
        this.zzd = 1;
        return;
    }

    public final void zzc(boolean r3) {
        this.zzi = r3;
        this.zzh = -9223372036854775807L;
    }

    public final void zzd() {
        zzq(0);
    }

    public final void zze(boolean r1) {
        this.zzd = r1 ? 1 : 0;
    }

    public final void zzf() {
        zzq(2);
    }

    public final void zzg() {
        this.zzc = true;
        this.zzf = zzgd.zzr(SystemClock.elapsedRealtime());
        this.zzb.zzg();
    }

    public final void zzh() {
        this.zzc = false;
        this.zzh = -9223372036854775807L;
        this.zzb.zzh();
    }

    public final void zzi() {
        this.zzb.zzf();
        this.zzg = -9223372036854775807L;
        this.zze = -9223372036854775807L;
        zzq(1);
        this.zzh = -9223372036854775807L;
    }

    public final void zzj(int r2) {
        this.zzb.zzj(r2);
    }

    public final void zzk(zzer r1) {
        this.zzk = r1;
    }

    public final void zzl(float r2) {
        this.zzb.zzc(r2);
    }

    public final void zzm(@Nullable Surface r2) {
        this.zzb.zzi(r2);
        zzq(1);
    }

    public final void zzn(float r2) {
        this.zzj = r2;
        this.zzb.zze(r2);
    }

    public final boolean zzo(boolean r9) {
        boolean r0 = true;
        if (r9 == false) goto L8;
        if (this.zzd != 3) goto L8;
    L12:
        this.zzh = -9223372036854775807L;
    L13:
        return r0;
    L8:
        if (this.zzh != (-9223372036854775807L)) goto L10;
        return false;
    L10:
        if (SystemClock.elapsedRealtime() < this.zzh) goto L13;
        r0 = false;
        goto L12
    }

    public final boolean zzp() {
        int r0 = this.zzd;
        this.zzd = 3;
        this.zzf = zzgd.zzr(SystemClock.elapsedRealtime());
        if (r0 == 3) goto L6;
        return true;
    L6:
        return false;
    }
}
