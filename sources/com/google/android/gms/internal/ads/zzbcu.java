package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbcu {
    private ScheduledFuture zza;
    private final Runnable zzb;
    private final Object zzc;

    @Nullable
    private zzbcx zzd;

    @Nullable
    private Context zze;

    @Nullable
    private zzbda zzf;

    public zzbcu() {
        this.zzb = new zzbcq(this);
        this.zzc = new Object();
    }

    static /* bridge */ /* synthetic */ zzbcx zzc(zzbcu r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ Object zze(zzbcu r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ void zzf(zzbcu r0, zzbcx r1) {
        r0.zzd = null;
    }

    static /* bridge */ /* synthetic */ void zzg(zzbcu r0) {
        r0.zzl();
    }

    static /* bridge */ /* synthetic */ void zzh(zzbcu r2) {
        Object r0 = r2.zzc;
        monitor-enter(r0);
        zzbcx r1 = r2.zzd;     // Catch: Throwable -> L16
        if (r1 != null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L9:
        if (r1.isConnected() == false) goto L11;
    L12:
        r2.zzd.disconnect();     // Catch: Throwable -> L16
    L13:
        r2.zzd = null;     // Catch: Throwable -> L16
        r2.zzf = null;     // Catch: Throwable -> L16
        Binder.flushPendingCommands();     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L11:
        if (r2.zzd.isConnecting() == false) goto L13;
    L16:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ void zzk(zzbcu r0, zzbda r1) {
        r0.zzf = r1;
    }

    private final void zzl() {
        Object r0 = this.zzc;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zze != null) goto L7;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L7:
        if (this.zzd != null) goto L12;
        zzbcx r1 = zzd(new zzbcs(this), new zzbct(this));     // Catch: Throwable -> L14
        this.zzd = r1;     // Catch: Throwable -> L14
        r1.checkAvailabilityAndConnect();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    public final long zza(zzbcy r5) {
        Object r0 = this.zzc;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.zzf != null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return -2;
    L9:
        if (this.zzd.zzp() == true) goto L21;
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return -2;
    L21:
        long r1 = this.zzf.zze(r5);     // Catch: RemoteException -> L13 Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r1;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to call into cache service.", e);     // Catch: Throwable -> L17
        goto L15
    }

    public final zzbcv zzb(zzbcy r3) {
        Object r0 = this.zzc;
        monitor-enter(r0);
    L21:
        th = move-exception;
        throw th;
    L5:
        if (this.zzf != null) goto L25;
        zzbcv r4 = new zzbcv();     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        return r4;
    L25:
    L17:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to call into cache service.", e);     // Catch: Throwable -> L21
        return new zzbcv();
    L10:
        if (this.zzd.zzp() == false) goto L14;
        zzbcv r5 = this.zzf.zzg(r3);     // Catch: RemoteException -> L17 Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        return r5;
    L14:
        zzbcv r6 = this.zzf.zzf(r3);     // Catch: RemoteException -> L17 Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        return r6;
    }

    @VisibleForTesting
    protected final synchronized zzbcx zzd(BaseGmsClient.BaseConnectionCallbacks r4, BaseGmsClient.BaseOnConnectionFailedListener r5) {
        monitor-enter(this);
        zzbcx r0 = new zzbcx(this.zze, com.google.android.gms.ads.internal.zzu.zzt().zzb(), r4, r5);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final void zzi(Context r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Object r0 = this.zzc;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L7:
        if (this.zze == null) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L10:
        this.zze = r3.getApplicationContext();     // Catch: Throwable -> L18
        zzbeg r4 = zzbep.zzek;     // Catch: Throwable -> L18
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L13;
        zzl();     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L13:
        zzbeg r5 = zzbep.zzej;     // Catch: Throwable -> L18
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L16;
        zzbcr r6 = new zzbcr(this);     // Catch: Throwable -> L18
        com.google.android.gms.ads.internal.zzu.zzb().zzc(r6);     // Catch: Throwable -> L18
        goto L16
    }

    public final void zzj() {
        zzbeg r0 = zzbep.zzel;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L15;
        Object r1 = this.zzc;
        monitor-enter(r1);
        zzl();     // Catch: Throwable -> L12
        ScheduledFuture r2 = this.zza;     // Catch: Throwable -> L12
        if (r2 == null) goto L9;
        r2.cancel(false);     // Catch: Throwable -> L12
    L9:
        ScheduledExecutorService r3 = zzcci.zzd;     // Catch: Throwable -> L12
        Runnable r4 = this.zzb;     // Catch: Throwable -> L12
        zzbeg r5 = zzbep.zzem;     // Catch: Throwable -> L12
        this.zza = r3.schedule(r4, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).longValue(), TimeUnit.MILLISECONDS);     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
