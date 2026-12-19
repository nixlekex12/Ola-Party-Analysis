package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfyy implements zzfyw {
    private static final zzfyw zza = null;
    private volatile zzfyw zzb;

    @CheckForNull
    private Object zzc;

    static {
        zza = new zzfyx();
    }

    zzfyy(zzfyw r1) {
        this.zzb = r1;
    }

    public final String toString() {
        Object r0 = this.zzb;
        if (r0 != zza) goto L6;
        r0 = "<supplier that returned " + String.valueOf(this.zzc) + ">";
    L6:
        return "Suppliers.memoize(" + String.valueOf(r0) + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzfyw
    public final Object zza() {
        zzfyw r0 = this.zzb;
        zzfyw r1 = zza;
        if (r0 == r1) goto L16;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L6:
        if (this.zzb == r1) goto L10;
        Object r2 = this.zzb.zza();     // Catch: Throwable -> L12
        this.zzc = r2;     // Catch: Throwable -> L12
        this.zzb = r1;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r2;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
    L16:
        return this.zzc;
    }
}
