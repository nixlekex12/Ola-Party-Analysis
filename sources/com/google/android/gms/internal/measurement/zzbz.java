package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbz extends zzce {
    private final AtomicReference zza;
    private boolean zzb;

    public zzbz() {
        this.zza = new AtomicReference();
    }

    public static final Object zze(Bundle r3, Class r4) {
        if (r3 == null) goto L11;
        Object r5 = r3.get("r");
        if (r5 == null) goto L14;
        return r4.cast(r5);
    L8:
        e = move-exception;
        Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", new Object[]{r4.getCanonicalName(), r5.getClass().getCanonicalName()}), e);
        throw e;
    L14:
        return null;
    L11:
        return null;
    }

    public final Bundle zzb(long r3) {
        AtomicReference r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb == false) goto L17;
    L11:
        Bundle r4 = (Bundle) this.zza.get();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r4;
    L17:
        this.zza.wait(r3);     // Catch: InterruptedException -> L8 Throwable -> L14
    L9:
        return null;
    }

    public final String zzc(long r1) {
        return (String) zze(zzb(r1), String.class);
    }

    @Override // com.google.android.gms.internal.measurement.zzcf
    public final void zzd(Bundle r3) {
        AtomicReference r0 = this.zza;
        monitor-enter(r0);
        this.zza.set(r3);     // Catch: Throwable -> L8
        this.zzb = true;     // Catch: Throwable -> L8
        this.zza.notify();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        th = move-exception;
        this.zza.notify();     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
