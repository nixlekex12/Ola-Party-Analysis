package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzaju implements zzajr {
    private final zzfu zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private int zze;

    public zzaju(zzajn r2) {
        zzfu r3 = r2.zza;
        this.zza = r3;
        r3.zzK(12);
        this.zzc = r3.zzp() & 255;
        this.zzb = r3.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzajr
    public final int zza() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzajr
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzajr
    public final int zzc() {
        int r0 = this.zzc;
        if (r0 != 8) goto L7;
        return this.zza.zzm();
    L7:
        if (r0 == 16) goto L9;
        int r1 = this.zzd;
        this.zzd = r1 + 1;
        if ((r1 % 2) != 0) goto L15;
        int r2 = this.zza.zzm();
        this.zze = r2;
        return (r2 & 240) >> 4;
    L15:
        return this.zze & 15;
    L9:
        return this.zza.zzq();
    }
}
