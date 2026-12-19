package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzabd {
    private long zza;
    private long zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private final boolean[] zzg;
    private int zzh;

    public zzabd() {
        this.zzg = new boolean[15];
    }

    public final long zza() {
        long r0 = this.zze;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        return this.zzf / r0;
    }

    public final long zzb() {
        return this.zzf;
    }

    public final void zzc(long r12) {
        long r0 = this.zzd;
        if (r0 != 0) goto L6;
        this.zza = r12;
    L17:
        this.zzd++;
        this.zzc = r12;
        return;
    L6:
        if (r0 != 1) goto L8;
        long r1 = r12 - this.zza;
        this.zzb = r1;
        this.zzf = r1;
        this.zze = 1;
        goto L17
    L8:
        long r4 = r12 - this.zzc;
        int r2 = (int) (r0 % 15);
        if (Math.abs(r4 - this.zzb) > 1000000) goto L13;
        this.zze++;
        this.zzf += r4;
        boolean[] r3 = this.zzg;
        if (r3[r2] == false) goto L17;
        r3[r2] = false;
        int r5 = this.zzh - 1;
    L16:
        this.zzh = r5;
        goto L17
    L13:
        boolean[] r6 = this.zzg;
        if (r6[r2] == true) goto L17;
        r6[r2] = true;
        r5 = this.zzh + 1;
        goto L16
    }

    public final void zzd() {
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        this.zzh = 0;
        Arrays.fill(this.zzg, false);
    }

    public final boolean zze() {
        long r0 = this.zzd;
        if (r0 != 0) goto L7;
        return false;
    L7:
        return this.zzg[(int) ((r0 - 1) % 15)];
    }

    public final boolean zzf() {
        if (this.zzd > 15) goto L5;
        return false;
    L5:
        if (this.zzh != 0) goto L10;
        return true;
    L10:
        return false;
    }
}
