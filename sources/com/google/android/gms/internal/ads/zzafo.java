package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzafo implements zzafj {
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzafo(int r1, int r2, int r3, int r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public static zzafo zzb(zzfu r5) {
        int r0 = r5.zzi();
        r5.zzL(8);
        int r1 = r5.zzi();
        int r2 = r5.zzi();
        r5.zzL(4);
        int r3 = r5.zzi();
        r5.zzL(12);
        return new zzafo(r0, r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final int zza() {
        return 1751742049;
    }
}
