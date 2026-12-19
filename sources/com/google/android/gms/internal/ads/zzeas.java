package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzeas implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    protected final zzccn zza;
    protected final Object zzb;
    protected boolean zzc;
    protected boolean zzd;
    protected zzbxu zze;

    @GuardedBy
    @VisibleForTesting
    protected zzbwr zzf;

    public zzeas() {
        this.zza = new zzccn();
        this.zzb = new Object();
        this.zzc = false;
        this.zzd = false;
    }

    static void zzc(Context r1, com.google.common.util.concurrent.m r2, Executor r3) {
        if (((Boolean) zzbgc.zzj.zze()).booleanValue() == false) goto L5;
    L8:
        zzgft.zzr(r2, new zzeaq(r1), r3);
        return;
    L5:
        if (((Boolean) zzbgc.zzh.zze()).booleanValue() == true) goto L8;
    }

    public void onConnectionFailed(@NonNull ConnectionResult r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zze("Disconnected from remote ad request service.");
        zzebh r3 = new zzebh(1);
        this.zza.zzd(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int r1) {
        com.google.android.gms.ads.internal.util.client.zzm.zze("Cannot connect to remote service, fallback to local instance.");
    }

    protected final void zzb() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        this.zzd = true;     // Catch: Throwable -> L13
        if (this.zzf.isConnected() == false) goto L8;
    L9:
        this.zzf.disconnect();     // Catch: Throwable -> L13
    L10:
        Binder.flushPendingCommands();     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L8:
        if (this.zzf.isConnecting() == false) goto L10;
    L13:
        th = move-exception;
        throw th;
    }
}
