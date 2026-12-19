package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadc {
    public static final zzadc zza = null;
    private final int zzb;
    private final long zzc;
    private final long zzd;

    static {
        zza = new zzadc(-3, -9223372036854775807L, -1);
    }

    private zzadc(int r1, long r2, long r4) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r4;
    }

    static /* bridge */ /* synthetic */ int zza(zzadc r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ long zzb(zzadc r2) {
        return r2.zzd;
    }

    static /* bridge */ /* synthetic */ long zzc(zzadc r2) {
        return r2.zzc;
    }

    public static zzadc zzd(long r7, long r9) {
        return new zzadc(-1, r7, r9);
    }

    public static zzadc zze(long r7) {
        return new zzadc(0, -9223372036854775807L, r7);
    }

    public static zzadc zzf(long r7, long r9) {
        return new zzadc(-2, r7, r9);
    }
}
