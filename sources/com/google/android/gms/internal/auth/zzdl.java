package com.google.android.gms.internal.auth;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzdl implements zzdj {

    @CheckForNull
    volatile zzdj zza;
    volatile boolean zzb;

    @CheckForNull
    Object zzc;

    zzdl(zzdj r1) {
        r1.getClass();
        this.zza = r1;
    }

    public final String toString() {
        Object r0 = this.zza;
        StringBuilder r1 = new StringBuilder();
        r1.append("Suppliers.memoize(");
        if (r0 != null) goto L5;
        r0 = "<supplier that returned " + this.zzc + ">";
    L5:
        r1.append(r0);
        r1.append(")");
        return r1.toString();
    }

    @Override // com.google.android.gms.internal.auth.zzdj
    public final Object zza() {
        if (this.zzb == true) goto L16;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L6:
        if (this.zzb == true) goto L10;
        zzdj r0 = this.zza;     // Catch: Throwable -> L12
        r0.getClass();     // Catch: Throwable -> L12
        Object r1 = r0.zza();     // Catch: Throwable -> L12
        this.zzc = r1;     // Catch: Throwable -> L12
        this.zzb = true;     // Catch: Throwable -> L12
        this.zza = null;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r1;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
    L16:
        return this.zzc;
    }
}
