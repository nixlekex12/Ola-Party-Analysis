package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadg implements zzaet {
    public final int zza;
    public final int[] zzb;
    public final long[] zzc;
    public final long[] zzd;
    public final long[] zze;
    private final long zzf;

    public zzadg(int[] r3, long[] r4, long[] r5, long[] r6) {
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        int r7 = r3.length;
        this.zza = r7;
        if (r7 <= 0) goto L6;
        int r8 = r7 - 1;
        this.zzf = r5[r8] + r6[r8];
        return;
    L6:
        this.zzf = 0;
    }

    public final String toString() {
        long[] r0 = this.zzd;
        long[] r1 = this.zze;
        long[] r2 = this.zzc;
        return "ChunkIndex(length=" + this.zza + ", sizes=" + Arrays.toString(this.zzb) + ", offsets=" + Arrays.toString(r2) + ", timeUs=" + Arrays.toString(r1) + ", durationsUs=" + Arrays.toString(r0) + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r9) {
        long[] r0 = this.zze;
        int r2 = zzgd.zzc(r0, r9, true, true);
        zzaeu r3 = new zzaeu(r0[r2], this.zzc[r2]);
        if (r3.zzb >= r9) goto L10;
        if (r2 == (this.zza - 1)) goto L10;
        int r4 = r2 + 1;
        return new zzaer(r3, new zzaeu(this.zze[r4], this.zzc[r4]));
    L10:
        return new zzaer(r3, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
