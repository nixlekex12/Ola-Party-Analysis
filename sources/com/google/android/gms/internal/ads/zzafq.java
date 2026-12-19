package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzafq {
    protected final zzafa zza;
    private final int zzb;
    private final int zzc;
    private final long zzd;
    private final int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private long[] zzk;
    private int[] zzl;

    public zzafq(int r3, int r4, long r5, int r7, zzafa r8) {
        if (r4 == 1) goto L5;
        r4 = 2;
    L5:
        this.zzd = r5;
        this.zze = r7;
        this.zza = r8;
        if (r4 != 2) goto L8;
        int r6 = 1667497984;
    L9:
        this.zzb = zzi(r3, r6);
        if (r4 != 2) goto L12;
        int r9 = zzi(r3, 1650720768);
    L13:
        this.zzc = r9;
        this.zzk = new long[512];
        this.zzl = new int[512];
        return;
    L12:
        r9 = -1;
        goto L13
    L8:
        r6 = 1651965952;
        goto L9
    }

    private static int zzi(int r1, int r2) {
        int r0 = r1 / 10;
        return ((((r1 % 10) + 48) << 8) | (r0 + 48)) | r2;
    }

    private final long zzj(int r6) {
        int r0 = this.zze;
        return (this.zzd * ((long) r6)) / ((long) r0);
    }

    private final zzaeu zzk(int r7) {
        return new zzaeu(((long) this.zzl[r7]) * zzj(1), this.zzk[r7]);
    }

    public final zzaer zza(long r4) {
        int r5 = (int) (r4 / zzj(1));
        int r6 = zzgd.zzb(this.zzl, r5, true, true);
        if (this.zzl[r6] != r5) goto L6;
        zzaeu r7 = zzk(r6);
        return new zzaer(r7, r7);
    L6:
        zzaeu r8 = zzk(r6);
        int r9 = r6 + 1;
        if (r9 >= this.zzk.length) goto L11;
        return new zzaer(r8, zzk(r9));
    L11:
        return new zzaer(r8, r8);
    }

    public final void zzb(long r3) {
        if (this.zzj != this.zzl.length) goto L5;
        long[] r0 = this.zzk;
        this.zzk = Arrays.copyOf(r0, (r0.length * 3) / 2);
        int[] r1 = this.zzl;
        this.zzl = Arrays.copyOf(r1, (r1.length * 3) / 2);
    L5:
        long[] r2 = this.zzk;
        int r4 = this.zzj;
        r2[r4] = r3;
        this.zzl[r4] = this.zzi;
        this.zzj = r4 + 1;
    }

    public final void zzc() {
        this.zzk = Arrays.copyOf(this.zzk, this.zzj);
        this.zzl = Arrays.copyOf(this.zzl, this.zzj);
    }

    public final void zzd() {
        this.zzi++;
    }

    public final void zze(int r1) {
        this.zzf = r1;
        this.zzg = r1;
    }

    public final void zzf(long r3) {
        if (this.zzj != 0) goto L7;
        int r4 = 0;
    L5:
        this.zzh = r4;
        return;
    L7:
        int r5 = zzgd.zzc(this.zzk, r3, true, true);
        r4 = this.zzl[r5];
        goto L5
    }

    public final boolean zzg(int r2) {
        if (this.zzb != r2) goto L5;
        return true;
    L5:
        if (this.zzc == r2) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean zzh(zzadv r11) throws IOException {
        int r0 = this.zzg;
        int r1 = r0 - this.zza.zzf(r11, r0, false);
        this.zzg = r1;
        if (r1 != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L8;
    L15:
        return r2;
    L8:
        if (this.zzf <= 0) goto L14;
        zzafa r3 = this.zza;
        long r4 = zzj(this.zzh);
        if (Arrays.binarySearch(this.zzl, this.zzh) < 0) goto L12;
        int r6 = 1;
    L13:
        r3.zzs(r4, r6, this.zzf, 0, null);
        goto L14
    L12:
        r6 = 0;
    L14:
        this.zzh++;
        goto L15
    L5:
        r2 = false;
        goto L6
    }
}
