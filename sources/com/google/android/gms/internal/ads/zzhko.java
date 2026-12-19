package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhko implements zzhky, zzhkj {
    private static final Object zza = null;
    private volatile zzhky zzb;
    private volatile Object zzc;

    static {
        zza = new Object();
    }

    private zzhko(zzhky r2) {
        this.zzc = zza;
        this.zzb = r2;
    }

    public static zzhkj zza(zzhky r1) {
        if ((r1 instanceof zzhkj) == false) goto L7;
        return (zzhkj) r1;
    L7:
        return new zzhko(r1);
    }

    public static zzhky zzc(zzhky r1) {
        if ((r1 instanceof zzhko) == false) goto L6;
        return r1;
    L6:
        return new zzhko(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final Object zzb() {
        Object r0 = this.zzc;
        Object r1 = zza;
        if (r0 != r1) goto L19;
        monitor-enter(this);
        r0 = this.zzc;     // Catch: Throwable -> L16
        if (r0 != r1) goto L14;
        r0 = this.zzb.zzb();     // Catch: Throwable -> L16
        Object r2 = this.zzc;     // Catch: Throwable -> L16
        if (r2 == r1) goto L13;
        if (r2 == r0) goto L13;
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r2 + " & " + r0 + ". This is likely due to a circular dependency.");     // Catch: Throwable -> L16
    L13:
        this.zzc = r0;     // Catch: Throwable -> L16
        this.zzb = null;     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    L19:
        return r0;
    }
}
