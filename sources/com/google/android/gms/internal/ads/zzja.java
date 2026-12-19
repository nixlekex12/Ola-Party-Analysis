package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzja {
    private final long zza;
    private final long zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private long zzl;
    private long zzm;
    private long zzn;

    /* synthetic */ zzja(float r1, float r2, long r3, float r5, long r6, long r8, float r10, zziz r11) {
        this.zza = r6;
        this.zzb = r8;
        this.zzc = -9223372036854775807L;
        this.zzd = -9223372036854775807L;
        this.zzf = -9223372036854775807L;
        this.zzg = -9223372036854775807L;
        this.zzj = 0.97f;
        this.zzi = 1.03f;
        this.zzk = 1.0f;
        this.zzl = -9223372036854775807L;
        this.zze = -9223372036854775807L;
        this.zzh = -9223372036854775807L;
        this.zzm = -9223372036854775807L;
        this.zzn = -9223372036854775807L;
    }

    private static long zzf(long r0, long r2, float r4) {
        return (long) ((r0 * 0.999f) + (r2 * 9.999871E-4f));
    }

    private final void zzg() {
        long r0 = this.zzc;
        if (r0 == (-9223372036854775807L)) goto L17;
        long r4 = this.zzd;
        if (r4 != (-9223372036854775807L)) goto L19;
        long r5 = this.zzf;
        if (r5 != (-9223372036854775807L)) goto L9;
    L11:
        r4 = this.zzg;
        if (r4 != (-9223372036854775807L)) goto L14;
    L16:
        r4 = r0;
        goto L19
    L14:
        if (r0 <= r4) goto L16;
    L9:
        if (r0 >= r5) goto L11;
        r0 = r5;
    L19:
        if (this.zze != r4) goto L21;
        return;
    L21:
        this.zze = r4;
        this.zzh = r4;
        this.zzm = -9223372036854775807L;
        this.zzn = -9223372036854775807L;
        this.zzl = -9223372036854775807L;
        return;
    L17:
        r4 = -9223372036854775807L;
        goto L19
    }

    public final float zza(long r17, long r19) {
        float r3 = 1.0f;
        if (this.zzc == (-9223372036854775807L)) goto L35;
        long r1 = r17 - r19;
        long r6 = this.zzm;
        if (r6 != (-9223372036854775807L)) goto L7;
        this.zzm = r1;
        long r2 = 0;
    L8:
        this.zzn = r2;
        if (this.zzl != (-9223372036854775807L)) goto L11;
    L15:
        this.zzl = SystemClock.elapsedRealtime();
        long r4 = this.zzm + (this.zzn * 3);
        if (this.zzh <= r4) goto L25;
        int r13 = 1;
        float r5 = zzgd.zzr(1000);
        long[] r9 = {r4, this.zze, this.zzh - (((long) ((this.zzk - 1.0f) * r5)) + ((long) ((this.zzi - 1.0f) * r5)))};
    L18:
        if (r13 >= 3) goto L24;
        long r7 = r9[r13];
        if (r7 <= r4) goto L23;
        r4 = r7;
    L23:
        r13 = r13 + 1;
        goto L18
    L24:
        this.zzh = r4;
    L30:
        long r8 = r17 - r4;
        if (Math.abs(r8) < this.zza) goto L34;
        r3 = Math.max(this.zzj, Math.min((r8 * 1.0E-7f) + 1.0f, this.zzi));
    L34:
        this.zzk = r3;
        goto L35
    L25:
        r4 = Math.max(this.zzh, Math.min(r17 - ((long) (Math.max(0.0f, this.zzk - 1.0f) / 1.0E-7f)), r4));
        this.zzh = r4;
        long r10 = this.zzg;
        if (r10 == (-9223372036854775807L)) goto L30;
        if (r4 <= r10) goto L30;
        this.zzh = r10;
        r4 = r10;
        goto L30
    L11:
        if ((SystemClock.elapsedRealtime() - this.zzl) >= 1000) goto L15;
        return this.zzk;
    L7:
        long r11 = Math.max(r1, zzf(r6, r1, 0.999f));
        this.zzm = r11;
        r2 = zzf(this.zzn, Math.abs(r1 - r11), 0.999f);
    L35:
        return r3;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final void zzc() {
        long r0 = this.zzh;
        if (r0 != (-9223372036854775807L)) goto L5;
        return;
    L5:
        long r1 = r0 + this.zzb;
        this.zzh = r1;
        long r4 = this.zzg;
        if (r4 != (-9223372036854775807L)) goto L8;
    L10:
        this.zzl = -9223372036854775807L;
        return;
    L8:
        if (r1 <= r4) goto L10;
        this.zzh = r4;
        goto L10
    }

    public final void zzd(zzbk r5) {
        long r0 = r5.zzc;
        this.zzc = zzgd.zzr(-9223372036854775807L);
        this.zzf = zzgd.zzr(-9223372036854775807L);
        this.zzg = zzgd.zzr(-9223372036854775807L);
        this.zzj = 0.97f;
        this.zzi = 1.03f;
        zzg();
    }

    public final void zze(long r1) {
        this.zzd = r1;
        zzg();
    }
}
