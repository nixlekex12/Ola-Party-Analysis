package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzig implements Serializable, zzif {
    final zzif zza;
    volatile transient boolean zzb;

    @CheckForNull
    transient Object zzc;

    zzig(zzif r1) {
        r1.getClass();
        this.zza = r1;
    }

    public final String toString() {
        if (this.zzb == false) goto L5;
        String r0 = String.valueOf(this.zzc);
        StringBuilder r2 = new StringBuilder(r0.length() + 25);
        r2.append("<supplier that returned ");
        r2.append(r0);
        r2.append(">");
        Object r1 = r2.toString();
    L6:
        String r3 = String.valueOf(r1);
        StringBuilder r4 = new StringBuilder(r3.length() + 19);
        r4.append("Suppliers.memoize(");
        r4.append(r3);
        r4.append(")");
        return r4.toString();
    L5:
        r1 = this.zza;
        goto L6
    }

    @Override // com.google.android.gms.internal.measurement.zzif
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
