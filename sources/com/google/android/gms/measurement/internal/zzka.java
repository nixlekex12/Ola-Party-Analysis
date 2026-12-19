package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzka implements ServiceConnection, BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzkb zza;
    private volatile boolean zzb;
    private volatile zzeu zzc;

    protected zzka(zzkb r1) {
        this.zza = r1;
    }

    static /* bridge */ /* synthetic */ void zza(zzka r0, boolean r1) {
        r0.zzb = false;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    @MainThread
    public final void onConnected(Bundle r3) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onConnected");
        monitor-enter(this);
        Preconditions.checkNotNull(this.zzc);     // Catch: Throwable -> L6 Throwable -> L8
        zzeo r4 = (zzeo) this.zzc.getService();     // Catch: Throwable -> L6 Throwable -> L8
        this.zza.zzs.zzaA().zzp(new zzjx(this, r4));     // Catch: Throwable -> L6 Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    L9:
        this.zzc = null;     // Catch: Throwable -> L6
        this.zzb = false;     // Catch: Throwable -> L6
        goto L10
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    @MainThread
    public final void onConnectionFailed(@NonNull ConnectionResult r3) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onConnectionFailed");
        zzey r0 = this.zza.zzs.zzl();
        if (r0 == null) goto L5;
        r0.zzk().zzb("Service connection failed", r3);
    L5:
        monitor-enter(this);
        this.zzb = false;     // Catch: Throwable -> L11
        this.zzc = null;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        this.zza.zzs.zzaA().zzp(new zzjz(this));
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    @MainThread
    public final void onConnectionSuspended(int r2) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onConnectionSuspended");
        this.zza.zzs.zzaz().zzc().zza("Service connection suspended");
        this.zza.zzs.zzaA().zzp(new zzjy(this));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName r4, IBinder r5) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onServiceConnected");
        monitor-enter(this);
        if (r5 != null) goto L9;
        this.zzb = false;     // Catch: Throwable -> L20
        this.zza.zzs.zzaz().zzd().zza("Service connected with null binder");     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return;
    L9:
        zzeo r0 = null;
        String r1 = r5.getInterfaceDescriptor();     // Catch: Throwable -> L20 RemoteException -> L22
        if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(r1) == false) goto L18;
        IInterface r2 = r5.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");     // Catch: Throwable -> L20 RemoteException -> L22
        if ((r2 instanceof zzeo) == false) goto L16;
        zzeo r3 = (zzeo) r2;     // Catch: Throwable -> L20 RemoteException -> L22
    L15:
        r0 = r3;
        this.zza.zzs.zzaz().zzj().zza("Bound to IMeasurementService interface");     // Catch: Throwable -> L20 RemoteException -> L22
    L23:
        if (r0 != null) goto L27;
        this.zzb = false;     // Catch: Throwable -> L20
        ConnectionTracker.getInstance().unbindService(this.zza.zzs.zzav(), zzkb.zzi(this.zza));     // Catch: Throwable -> L20 IllegalArgumentException -> L32
    L28:
        monitor-exit(this);     // Catch: Throwable -> L20
        return;
    L27:
        this.zza.zzs.zzaA().zzp(new zzjv(this, r0));     // Catch: Throwable -> L20
        goto L28
    L16:
        r3 = new zzem(r5);     // Catch: Throwable -> L20 RemoteException -> L22
        goto L15
    L18:
        this.zza.zzs.zzaz().zzd().zzb("Got binder with a wrong descriptor", r1);     // Catch: Throwable -> L20 RemoteException -> L22
    L22:
        this.zza.zzs.zzaz().zzd().zza("Service connect failed to get IMeasurementService");     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName r3) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onServiceDisconnected");
        this.zza.zzs.zzaz().zzc().zza("Service disconnected");
        this.zza.zzs.zzaA().zzp(new zzjw(this, r3));
    }

    @WorkerThread
    public final void zzb(Intent r5) {
        this.zza.zzg();
        Context r0 = this.zza.zzs.zzav();
        ConnectionTracker r1 = ConnectionTracker.getInstance();
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb == false) goto L9;
        this.zza.zzs.zzaz().zzj().zza("Connection attempt already in progress");     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L9:
        this.zza.zzs.zzaz().zzj().zza("Using local app measurement service");     // Catch: Throwable -> L12
        this.zzb = true;     // Catch: Throwable -> L12
        r1.bindService(r0, r5, zzkb.zzi(this.zza), 129);     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
    }

    @WorkerThread
    public final void zzc() {
        this.zza.zzg();
        Context r0 = this.zza.zzs.zzav();
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb == false) goto L10;
        this.zza.zzs.zzaz().zzj().zza("Connection attempt already in progress");     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        return;
    L10:
        if (this.zzc != null) goto L12;
    L18:
        this.zzc = new zzeu(r0, Looper.getMainLooper(), this, this);     // Catch: Throwable -> L21
        this.zza.zzs.zzaz().zzj().zza("Connecting to remote service");     // Catch: Throwable -> L21
        this.zzb = true;     // Catch: Throwable -> L21
        Preconditions.checkNotNull(this.zzc);     // Catch: Throwable -> L21
        this.zzc.checkAvailabilityAndConnect();     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        return;
    L12:
        if (this.zzc.isConnecting() == false) goto L14;
    L15:
        this.zza.zzs.zzaz().zzj().zza("Already awaiting connection attempt");     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        return;
    L14:
        if (this.zzc.isConnected() == false) goto L18;
        goto L15
    }

    @WorkerThread
    public final void zzd() {
        if (this.zzc != null) goto L5;
    L9:
        this.zzc = null;
        return;
    L5:
        if (this.zzc.isConnected() == false) goto L7;
    L8:
        this.zzc.disconnect();
        goto L9
    L7:
        if (this.zzc.isConnecting() == false) goto L9;
        goto L8
    }
}
