package com.google.android.gms.measurement.internal;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzek {
    private static final Object zza = null;
    private final String zzb;
    private final zzeh zzc;
    private final Object zzd;
    private final Object zze;
    private final Object zzf;

    @GuardedBy
    private volatile Object zzg;

    @GuardedBy
    private volatile Object zzh;

    static {
        zza = new Object();
    }

    /* synthetic */ zzek(String r1, Object r2, Object r3, zzeh r4, zzej r5) {
        this.zzf = new Object();
        this.zzg = null;
        this.zzh = null;
        this.zzb = r1;
        this.zzd = r2;
        this.zze = r3;
        this.zzc = r4;
    }

    public final Object zza(Object r4) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        monitor-exit(r0);     // Catch: Throwable -> L55
        if (r4 == null) goto L8;
        return r4;
    L8:
        if (zzei.zza == null) goto L10;
        Object r5 = zza;
        monitor-enter(r5);
    L52:
        th = move-exception;
        throw th;
    L14:
        if (zzaa.zza() == true) goto L16;
        monitor-exit(r5);     // Catch: Throwable -> L52
        Iterator r6 = zzel.zzb().iterator();     // Catch: SecurityException -> L41
    L24:
        if (r6.hasNext() == false) goto L42;
        zzek r1 = (zzek) r6.next();     // Catch: SecurityException -> L41
        if (zzaa.zza() == true) goto L40;
        Object r2 = null;
        zzeh r3 = r1.zzc;     // Catch: IllegalStateException -> L58 SecurityException -> L41
        if (r3 == null) goto L31;
        r2 = r3.zza();     // Catch: IllegalStateException -> L58 SecurityException -> L41
    L31:
        Object r7 = zza;     // Catch: SecurityException -> L41
        monitor-enter(r7);     // Catch: SecurityException -> L41
        r1.zzh = r2;     // Catch: Throwable -> L36
        monitor-exit(r7);     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;     // Catch: SecurityException -> L41
    L40:
        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");     // Catch: SecurityException -> L41
    L42:
        zzeh r8 = this.zzc;
        if (r8 == null) goto L45;
        return r8.zza();
    L49:
        return this.zzd;
    L51:
        return this.zzd;
    L45:
        return this.zzd;
    L16:
        if (this.zzh != null) goto L18;
        Object r9 = this.zzd;     // Catch: Throwable -> L52
    L19:
        monitor-exit(r5);     // Catch: Throwable -> L52
        return r9;
    L18:
        r9 = this.zzh;     // Catch: Throwable -> L52
        goto L19
    L10:
        return this.zzd;
    L55:
        th = move-exception;
        throw th;
    }

    public final String zzb() {
        return this.zzb;
    }
}
