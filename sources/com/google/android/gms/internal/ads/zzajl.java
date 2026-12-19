package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzajl implements zzaji {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final int zzd;
    private final long zze;
    private final long zzf;

    @Nullable
    private final long[] zzg;

    private zzajl(long r1, int r3, long r4, int r6, long r7, @Nullable long[] r9) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r6;
        this.zze = r7;
        this.zzg = r9;
        long r5 = -1;
        if (r7 == (-1)) goto L6;
        r5 = r1 + r7;
    L6:
        this.zzf = r5;
    }

    @Nullable
    public static zzajl zzb(long r18, zzajk r20, long r21) {
        long r3 = r20.zzb;
        if (r3 != (-1)) goto L5;
        r3 = -1;
    L5:
        zzaen r7 = r20.zza;
        long r12 = zzgd.zzs((r3 * ((long) r7.zzg)) - 1, r7.zzd);
        long r4 = r20.zzc;
        if (r4 != (-1)) goto L8;
    L17:
        zzaen r0 = r20.zza;
        return new zzajl(r21, r0.zzc, r12, r0.zzf, -1, null);
    L8:
        if (r20.zzf == null) goto L17;
        if (r18 == (-1)) goto L15;
        long r5 = r21 + r4;
        if (r18 == r5) goto L15;
        zzfk.zzf("XingSeeker", "XING data size mismatch: " + r18 + ", " + r5);
    L15:
        zzaen r1 = r20.zza;
        return new zzajl(r21, r1.zzc, r12, r1.zzf, r20.zzc, r20.zzf);
    }

    private final long zzf(int r5) {
        return (this.zzc * ((long) r5)) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final long zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final long zze(long r12) {
        if (zzh() == false) goto L17;
        long r13 = r12 - this.zza;
        if (r13 <= this.zzb) goto L19;
        long[] r0 = this.zzg;
        zzeq.zzb(r0);
        double r14 = (r13 * 256.0d) / this.zze;
        int r1 = zzgd.zzc(r0, (long) r14, true, true);
        long r2 = zzf(r1);
        long r4 = r0[r1];
        int r6 = r1 + 1;
        long r7 = zzf(r6);
        if (r1 != 99) goto L10;
        long r3 = 256;
    L12:
        if (r4 != r3) goto L14;
        double r15 = 0.0d;
    L16:
        return r2 + Math.round(r15 * (r7 - r2));
    L14:
        r15 = (r14 - r4) / (r3 - r4);
        goto L16
    L10:
        r3 = r0[r6];
        goto L12
    L19:
        return 0;
    L17:
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r11) {
        if (zzh() == true) goto L6;
        zzaeu r4 = new zzaeu(0, this.zza + ((long) this.zzb));
        return new zzaer(r4, r4);
    L6:
        long r12 = Math.max(0, Math.min(r11, this.zzc));
        double r0 = (r12 * 100.0d) / this.zzc;
        double r2 = 0.0d;
        if (r0 > 0.0d) goto L10;
    L17:
        long r1 = this.zze;
        zzaeu r3 = new zzaeu(r12, this.zza + Math.max(this.zzb, Math.min(Math.round((r2 / 256.0d) * r1), r1 - 1)));
        return new zzaer(r3, r3);
    L10:
        if (r0 < 100.0d) goto L12;
        r2 = 256.0d;
        goto L17
    L12:
        int r5 = (int) r0;
        long[] r6 = this.zzg;
        zzeq.zzb(r6);
        double r7 = r6[r5];
        if (r5 != 99) goto L15;
        double r8 = 256.0d;
    L16:
        r2 = r7 + ((r0 - ((double) r5)) * (r8 - r7));
        goto L17
    L15:
        r8 = r6[r5 + 1];
        goto L16
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        if (this.zzg == null) goto L6;
        return true;
    L6:
        return false;
    }
}
