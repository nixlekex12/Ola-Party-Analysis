package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes3.dex */
final class zzajd implements zzaji {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;

    private zzajd(long[] r3, long[] r4, long r5) {
        this.zza = r3;
        this.zzb = r4;
        if (r5 != (-9223372036854775807L)) goto L6;
        r5 = zzgd.zzr(r4[r4.length - 1]);
    L6:
        this.zzc = r5;
    }

    public static zzajd zzb(long r9, zzahv r11, long r12) {
        int r0 = r11.zzd.length;
        int r1 = r0 + 1;
        long[] r2 = new long[r1];
        long[] r3 = new long[r1];
        r2[0] = r9;
        long r4 = 0;
        r3[0] = 0;
        int r5 = 1;
    L3:
        if (r5 > r0) goto L6;
        int r8 = r5 - 1;
        r9 = r9 + ((long) (r11.zzb + r11.zzd[r8]));
        r4 = r4 + ((long) (r11.zzc + r11.zze[r8]));
        r2[r5] = r9;
        r3[r5] = r4;
        r5 = r5 + 1;
        goto L3
    L6:
        return new zzajd(r2, r3, r12);
    }

    private static Pair zzf(long r10, long[] r12, long[] r13) {
        int r1 = zzgd.zzc(r12, r10, true, true);
        long r2 = r12[r1];
        long r4 = r13[r1];
        int r3 = r1 + 1;
        if (r3 != r12.length) goto L7;
        Long r11 = Long.valueOf(r2);
        Long r14 = Long.valueOf(r4);
    L6:
        return Pair.create(r11, r14);
    L7:
        long r6 = r12[r3];
        long r15 = r13[r3];
        if (r6 != r2) goto L10;
        double r0 = 0.0d;
    L11:
        r11 = Long.valueOf(r10);
        r14 = Long.valueOf(((long) (r0 * (r15 - r4))) + r4);
        goto L6
    L10:
        r0 = (r10 - r2) / (r6 - r2);
        goto L11
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final int zzc() {
        return -2147483647;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final long zzd() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final long zze(long r3) {
        return zzgd.zzr(((Long) zzf(r3, this.zza, this.zzb).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r5) {
        Pair r6 = zzf(zzgd.zzu(Math.max(0, Math.min(r5, this.zzc))), this.zzb, this.zza);
        zzaeu r3 = new zzaeu(zzgd.zzr(((Long) r6.first).longValue()), ((Long) r6.second).longValue());
        return new zzaer(r3, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
