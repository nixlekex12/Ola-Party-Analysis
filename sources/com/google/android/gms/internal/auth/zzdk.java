package com.google.android.gms.internal.auth;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzdk implements Serializable, zzdj {
    final zzdj zza;
    volatile transient boolean zzb;

    @CheckForNull
    transient Object zzc;

    zzdk(zzdj r1) {
        r1.getClass();
        this.zza = r1;
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Suppliers.memoize(");
        if (this.zzb == false) goto L5;
        Object r1 = "<supplier that returned " + this.zzc + ">";
    L6:
        r0.append(r1);
        r0.append(")");
        return r0.toString();
    L5:
        r1 = this.zza;
        goto L6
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
        Object r0 = this.zza.zza();     // Catch: Throwable -> L12
        this.zzc = r0;     // Catch: Throwable -> L12
        this.zzb = true;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r0;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
    L16:
        return this.zzc;
    }
}
