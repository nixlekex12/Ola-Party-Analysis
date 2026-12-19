package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzeda implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    protected final zzccn zza;

    @GuardedBy
    protected boolean zzb;

    @GuardedBy
    protected boolean zzc;

    @GuardedBy
    protected zzbwu zzd;
    protected Context zze;
    protected Looper zzf;
    protected ScheduledExecutorService zzg;

    public zzeda() {
        this.zza = new zzccn();
        this.zzb = false;
        this.zzc = false;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult r5) {
        String r6 = String.format(Locale.US, "Remote ad service connection failed, cause: %d.", new Object[]{Integer.valueOf(r5.getErrorCode())});
        com.google.android.gms.ads.internal.util.client.zzm.zze(r6);
        this.zza.zzd(new zzebh(1, r6));
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public void onConnectionSuspended(int r5) {
        String r6 = String.format(Locale.US, "Remote ad service connection suspended, cause: %d.", new Object[]{Integer.valueOf(r5)});
        com.google.android.gms.ads.internal.util.client.zzm.zze(r6);
        this.zza.zzd(new zzebh(1, r6));
    }

    protected final synchronized void zzb() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd != null) goto L6;
        this.zzd = new zzbwu(this.zze, this.zzf, this, this);     // Catch: Throwable -> L9
    L6:
        this.zzd.checkAvailabilityAndConnect();     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    protected final synchronized void zzc() {
        monitor-enter(this);
        this.zzc = true;     // Catch: Throwable -> L16
        zzbwu r0 = this.zzd;     // Catch: Throwable -> L16
        if (r0 != null) goto L9;
        monitor-exit(this);
        return;
    L9:
        if (r0.isConnected() == false) goto L11;
    L12:
        this.zzd.disconnect();     // Catch: Throwable -> L16
    L13:
        Binder.flushPendingCommands();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L11:
        if (this.zzd.isConnecting() == false) goto L13;
    L16:
        th = move-exception;
        throw th;
    }
}
