package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbz implements zzcb, zzby {
    private static final Object zza = null;
    private volatile zzcb zzb;
    private volatile Object zzc;

    static {
        zza = new Object();
    }

    private zzbz(zzcb r2) {
        this.zzc = zza;
        this.zzb = r2;
    }

    public static zzby zzb(zzcb r1) {
        if ((r1 instanceof zzby) == false) goto L7;
        return (zzby) r1;
    L7:
        return new zzbz(r1);
    }

    public static zzcb zzc(zzcb r1) {
        r1.getClass();
        if ((r1 instanceof zzbz) == false) goto L6;
        return r1;
    L6:
        return new zzbz(r1);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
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
