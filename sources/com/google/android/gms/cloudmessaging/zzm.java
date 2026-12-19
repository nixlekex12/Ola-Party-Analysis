package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
final class zzm implements ServiceConnection {

    @GuardedBy
    int zza;
    final Messenger zzb;
    zzn zzc;

    @GuardedBy
    final Queue<zzp<?>> zzd;

    @GuardedBy
    final SparseArray<zzp<?>> zze;
    final /* synthetic */ zzs zzf;

    /* synthetic */ zzm(zzs r3, zzl r4) {
        this.zzf = r3;
        this.zzb = new Messenger(new com.google.android.gms.internal.cloudmessaging.zzf(Looper.getMainLooper(), new zzf(this)));
        this.zzd = new ArrayDeque();
        this.zze = new SparseArray();
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName r2, final IBinder r3) {
        Log.isLoggable("MessengerIpcClient", 2);
        zzs.zze(this.zzf).execute(new zzj(this, r3));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName r2) {
        Log.isLoggable("MessengerIpcClient", 2);
        zzs.zze(this.zzf).execute(new zzg(this));
    }

    final synchronized void zza(int r2, @Nullable String r3) {
        monitor-enter(this);
        zzb(r2, r3, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    final synchronized void zzb(int r6, @Nullable String r7, @Nullable Throwable r8) {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (Log.isLoggable("MessengerIpcClient", 3) == false) goto L8;
        String r0 = String.valueOf(r7);     // Catch: Throwable -> L32
        if (r0.length() == 0) goto L8;
        "Disconnected: ".concat(r0);     // Catch: Throwable -> L32
    L8:
        int r1 = this.zza;     // Catch: Throwable -> L32
        if (r1 == 0) goto L31;
        if (r1 == 1) goto L19;
        if (r1 == 2) goto L19;
        if (r1 == 3) goto L16;
        monitor-exit(this);
        return;
    L16:
        this.zza = 4;     // Catch: Throwable -> L32
        monitor-exit(this);
        return;
    L19:
        Log.isLoggable("MessengerIpcClient", 2);     // Catch: Throwable -> L32
        this.zza = 4;     // Catch: Throwable -> L32
        ConnectionTracker.getInstance().unbindService(zzs.zza(this.zzf), this);     // Catch: Throwable -> L32
        zzq r2 = new zzq(r6, r7, r8);     // Catch: Throwable -> L32
        Iterator<zzp<?>> r9 = this.zzd.iterator();     // Catch: Throwable -> L32
    L21:
        if (r9.hasNext() == false) goto L23;
        r9.next().zzc(r2);     // Catch: Throwable -> L32
        goto L21
    L23:
        this.zzd.clear();     // Catch: Throwable -> L32
        int r10 = 0;
    L25:
        if (r10 >= this.zze.size()) goto L27;
        this.zze.valueAt(r10).zzc(r2);     // Catch: Throwable -> L32
        r10 = r10 + 1;     // Catch: Throwable -> L32
        goto L25
    L27:
        this.zze.clear();     // Catch: Throwable -> L32
        monitor-exit(this);
        return;
    L31:
        throw new IllegalStateException();     // Catch: Throwable -> L32
    }

    final void zzc() {
        zzs.zze(this.zzf).execute(new zzh(this));
    }

    final synchronized void zzd() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zza != 1) goto L8;
        zza(1, "Timed out while binding");     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
    }

    final synchronized void zze(int r5) {
        monitor-enter(this);
        zzp<?> r0 = this.zze.get(r5);     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        StringBuilder r1 = new StringBuilder(31);     // Catch: Throwable -> L10
        r1.append("Timing out request: ");     // Catch: Throwable -> L10
        r1.append(r5);     // Catch: Throwable -> L10
        Log.w("MessengerIpcClient", r1.toString());     // Catch: Throwable -> L10
        this.zze.remove(r5);     // Catch: Throwable -> L10
        r0.zzc(new zzq(3, "Timed out waiting for response", null));     // Catch: Throwable -> L10
        zzf();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    final synchronized void zzf() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == 2) goto L6;
    L12:
        monitor-exit(this);
        return;
    L6:
        if (this.zzd.isEmpty() == false) goto L12;
        if (this.zze.size() != 0) goto L12;
        Log.isLoggable("MessengerIpcClient", 2);     // Catch: Throwable -> L14
        this.zza = 3;     // Catch: Throwable -> L14
        ConnectionTracker.getInstance().unbindService(zzs.zza(this.zzf), this);     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    final synchronized boolean zzg(zzp<?> r6) {
        monitor-enter(this);
        int r0 = this.zza;     // Catch: Throwable -> L30
        if (r0 == 0) goto L16;
        if (r0 == 1) goto L13;
        if (r0 == 2) goto L10;
        monitor-exit(this);
        return false;
    L10:
        this.zzd.add(r6);     // Catch: Throwable -> L30
        zzc();     // Catch: Throwable -> L30
        monitor-exit(this);
        return true;
    L13:
        this.zzd.add(r6);     // Catch: Throwable -> L30
        monitor-exit(this);
        return true;
    L16:
        this.zzd.add(r6);     // Catch: Throwable -> L30
        if (this.zza != 0) goto L19;
        boolean r7 = true;
    L20:
        Preconditions.checkState(r7);     // Catch: Throwable -> L30
        Log.isLoggable("MessengerIpcClient", 2);     // Catch: Throwable -> L30
        this.zza = 1;     // Catch: Throwable -> L30
        Intent r8 = new Intent("com.google.android.c2dm.intent.REGISTER");     // Catch: Throwable -> L30
        r8.setPackage("com.google.android.gms");     // Catch: Throwable -> L30
    L26:
        e = move-exception;
        zzb(0, "Unable to bind to service", e);     // Catch: Throwable -> L30
    L28:
        monitor-exit(this);
        return true;
    L22:
        if (ConnectionTracker.getInstance().bindService(zzs.zza(this.zzf), r8, this, 1) == true) goto L25;
        zza(0, "Unable to bind to service");     // Catch: SecurityException -> L26 Throwable -> L30
    L25:
        zzs.zze(this.zzf).schedule(new zzi(this), 30, TimeUnit.SECONDS);     // Catch: Throwable -> L30
        goto L28
    L19:
        r7 = false;
    L30:
        th = move-exception;
        throw th;
    }
}
