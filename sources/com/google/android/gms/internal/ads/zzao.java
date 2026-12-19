package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzao {
    private final zzt zza;
    private final int zzb;
    private final int zzc;
    private float zzd;

    public zzao(zzt r1, int r2, int r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = 1.0f;
    }

    public final zzao zza(float r1) {
        this.zzd = r1;
        return this;
    }

    public final zzaq zzb() {
        return new zzaq(this.zza, this.zzb, this.zzc, this.zzd, 0, null);
    }
}
