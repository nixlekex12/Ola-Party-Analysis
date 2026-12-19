package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzwu implements zzwa {
    private final zzha zzc;
    private int zzd;
    private final zzwt zze;
    private final zzzz zzf;
    private final zzsl zzg;

    public zzwu(zzha r4, zzwt r5) {
        zzsl r0 = new zzsl();
        zzzz r1 = new zzzz(-1);
        this.zzc = r4;
        this.zze = r5;
        this.zzg = r0;
        this.zzf = r1;
        this.zzd = 1048576;
    }

    public final zzwu zza(int r1) {
        this.zzd = r1;
        return this;
    }

    public final zzww zzb(zzbu r10) {
        r10.zzd.getClass();
        zzha r3 = this.zzc;
        zzwt r4 = this.zze;
        zzzz r6 = this.zzf;
        return new zzww(r10, r3, r4, zzst.zza, r6, this.zzd, null);
    }
}
