package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.MainThread;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfp implements ServiceConnection {
    final /* synthetic */ zzfq zza;
    private final String zzb;

    zzfp(zzfq r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ String zza(zzfp r0) {
        return r0.zzb;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName r2, IBinder r3) {
        if (r3 != null) goto L14;
        this.zza.zza.zzaz().zzk().zza("Install Referrer connection returned with null binder");
        return;
    L14:
        com.google.android.gms.internal.measurement.zzbr r4 = com.google.android.gms.internal.measurement.zzbq.zzb(r3);     // Catch: RuntimeException -> L9
        if (r4 != null) goto L7;
        this.zza.zza.zzaz().zzk().zza("Install Referrer Service implementation was not found");     // Catch: RuntimeException -> L9
        return;
    L7:
        this.zza.zza.zzaz().zzj().zza("Install Referrer Service connected");     // Catch: RuntimeException -> L9
        this.zza.zza.zzaA().zzp(new zzfo(this, r4, this));     // Catch: RuntimeException -> L9
        return;
    L9:
        e = move-exception;
        this.zza.zza.zzaz().zzk().zzb("Exception occurred while calling Install Referrer API", e);
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName r2) {
        this.zza.zza.zzaz().zzj().zza("Install Referrer Service disconnected");
    }
}
