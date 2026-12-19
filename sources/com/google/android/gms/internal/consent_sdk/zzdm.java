package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdm implements zzdq {
    private static final Object zza = null;
    private volatile zzdq zzb;
    private volatile Object zzc;

    static {
        zza = new Object();
    }

    private zzdm(zzdq r2) {
        this.zzc = zza;
        this.zzb = r2;
    }

    public static zzdq zzb(zzdq r1) {
        if ((r1 instanceof zzdm) == false) goto L6;
        return r1;
    L6:
        return new zzdm(r1);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final Object zza() {
        Object r0 = this.zzc;
        Object r1 = zza;
        if (r0 != r1) goto L19;
        monitor-enter(this);
        r0 = this.zzc;     // Catch: Throwable -> L16
        if (r0 != r1) goto L14;
        r0 = this.zzb.zza();     // Catch: Throwable -> L16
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
