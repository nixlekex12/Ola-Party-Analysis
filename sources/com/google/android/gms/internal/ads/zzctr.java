package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzctr implements zzban {

    @Nullable
    private final zzchd zza;
    private final Executor zzb;
    private final AtomicReference zzc;

    zzctr(@Nullable zzchd r2, Executor r3) {
        this.zzc = new AtomicReference();
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final synchronized void zzdp(zzbam r3) {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == null) goto L23;
        zzbeg r0 = zzbep.zzmA;     // Catch: Throwable -> L25
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L23;
        if (r3.zzj == false) goto L17;
        AtomicReference r1 = this.zzc;     // Catch: Throwable -> L25
        Boolean r2 = Boolean.TRUE;     // Catch: Throwable -> L25
        if (r2.equals(r1.getAndSet(r2)) == true) goto L17;
        Executor r4 = this.zzb;     // Catch: Throwable -> L25
        final zzchd r5 = this.zza;     // Catch: Throwable -> L25
        Objects.requireNonNull(r5);     // Catch: Throwable -> L25
        r4.execute(new zzctp(r5));     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L17:
        if (r3.zzj == true) goto L23;
        AtomicReference r6 = this.zzc;     // Catch: Throwable -> L25
        Boolean r7 = Boolean.FALSE;     // Catch: Throwable -> L25
        if (r7.equals(r6.getAndSet(r7)) == true) goto L23;
        Executor r8 = this.zzb;     // Catch: Throwable -> L25
        final zzchd r9 = this.zza;     // Catch: Throwable -> L25
        Objects.requireNonNull(r9);     // Catch: Throwable -> L25
        r8.execute(new zzctq(r9));     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L23:
        monitor-exit(this);
    }
}
