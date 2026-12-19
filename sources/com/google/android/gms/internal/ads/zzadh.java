package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public class zzadh implements zzaet {
    private final long zza;
    private final long zzb;
    private final int zzc;
    private final long zzd;
    private final int zze;
    private final long zzf;

    public zzadh(long r2, long r4, int r6, int r7, boolean r8) {
        this.zza = r2;
        this.zzb = r4;
        if (r7 != (-1)) goto L5;
        r7 = 1;
    L5:
        this.zzc = r7;
        this.zze = r6;
        if (r2 != (-1)) goto L10;
        this.zzd = -1;
        long r3 = -9223372036854775807L;
    L8:
        this.zzf = r3;
        return;
    L10:
        this.zzd = r2 - r4;
        r3 = zzc(r2, r4, r6);
        goto L8
    }

    private static long zzc(long r0, long r2, int r4) {
        return (Math.max(0, r0 - r2) * 8000000) / ((long) r4);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzf;
    }

    public final long zzb(long r4) {
        return zzc(r4, this.zzb, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r13) {
        long r0 = this.zzd;
        if (r0 == (-1)) goto L18;
        long r7 = ((long) this.zze) * r13;
        long r9 = this.zzc;
        long r8 = ((r7 / 8000000) / r9) * r9;
        if (r0 == (-1)) goto L7;
        r8 = Math.min(r8, r0 - r9);
    L7:
        long r2 = this.zzb + Math.max(r8, 0);
        long r1 = zzb(r2);
        zzaeu r6 = new zzaeu(r1, r2);
        if (this.zzd == (-1)) goto L17;
        if (r1 >= r13) goto L17;
        long r3 = r2 + ((long) this.zzc);
        if (r3 >= this.zza) goto L17;
        return new zzaer(r6, new zzaeu(zzb(r3), r3));
    L17:
        return new zzaer(r6, r6);
    L18:
        zzaeu r4 = new zzaeu(0, this.zzb);
        return new zzaer(r4, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        if (this.zzd != (-1)) goto L6;
        return false;
    L6:
        return true;
    }
}
