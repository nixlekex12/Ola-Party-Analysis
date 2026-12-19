package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzaks {
    public final zzakp zza;
    public final int zzb;
    public final long[] zzc;
    public final int[] zzd;
    public final int zze;
    public final long[] zzf;
    public final int[] zzg;
    public final long zzh;

    public zzaks(zzakp r6, long[] r7, int[] r8, int r9, long[] r10, int[] r11, long r12) {
        int r0 = r8.length;
        int r1 = r10.length;
        boolean r2 = true;
        if (r0 != r1) goto L5;
        boolean r3 = true;
    L6:
        zzeq.zzd(r3);
        int r4 = r7.length;
        if (r4 != r1) goto L9;
        boolean r5 = true;
    L10:
        zzeq.zzd(r5);
        int r13 = r11.length;
        if (r13 == r1) goto L14;
        r2 = false;
    L14:
        zzeq.zzd(r2);
        this.zza = r6;
        this.zzc = r7;
        this.zzd = r8;
        this.zze = r9;
        this.zzf = r10;
        this.zzg = r11;
        this.zzh = r12;
        this.zzb = r4;
        if (r13 <= 0) goto L18;
        int r14 = r13 - 1;
        r11[r14] = r11[r14] | 536870912;
        return;
    L18:
        return;
    L9:
        r5 = false;
        goto L10
    L5:
        r3 = false;
        goto L6
    }

    public final int zza(long r4) {
        int r5 = zzgd.zzc(this.zzf, r4, true, false);
    L3:
        if (r5 < 0) goto L8;
        if ((this.zzg[r5] & 1) != 0) goto L6;
        r5 = r5 - 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }

    public final int zzb(long r4) {
        int r5 = zzgd.zza(this.zzf, r4, true, false);
    L4:
        if (r5 >= this.zzf.length) goto L9;
        if ((this.zzg[r5] & 1) != 0) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return -1;
    }
}
