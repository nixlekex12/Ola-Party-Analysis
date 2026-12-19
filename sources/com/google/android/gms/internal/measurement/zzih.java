package com.google.android.gms.internal.measurement;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzih implements zzif {

    @CheckForNull
    volatile zzif zza;
    volatile boolean zzb;

    @CheckForNull
    Object zzc;

    zzih(zzif r1) {
        r1.getClass();
        this.zza = r1;
    }

    public final String toString() {
        Object r0 = this.zza;
        if (r0 != null) goto L5;
        String r1 = String.valueOf(this.zzc);
        StringBuilder r2 = new StringBuilder(r1.length() + 25);
        r2.append("<supplier that returned ");
        r2.append(r1);
        r2.append(">");
        r0 = r2.toString();
    L5:
        String r3 = r0.toString();
        StringBuilder r4 = new StringBuilder(r3.length() + 19);
        r4.append("Suppliers.memoize(");
        r4.append(r3);
        r4.append(")");
        return r4.toString();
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
        zzif r0 = this.zza;     // Catch: Throwable -> L12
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
