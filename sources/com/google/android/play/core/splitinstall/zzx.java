package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzx extends com.google.android.play.core.splitinstall.internal.zzs {

    @Nullable
    private static zzx zzc;
    private final Handler zzd;
    private final zzg zze;
    private final Set zzf;

    static {
    }

    @VisibleForTesting
    public zzx(Context r4, zzg r5) {
        super(new com.google.android.play.core.splitinstall.internal.zzu("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), r4);
        this.zzd = new Handler(Looper.getMainLooper());
        this.zzf = new LinkedHashSet();
        this.zze = r5;
    }

    static /* synthetic */ com.google.android.play.core.splitinstall.internal.zzu zzf(zzx r0) {
        return r0.zza;
    }

    public static synchronized zzx zzg(Context r3) {
        monitor-enter(zzx.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zzc != null) goto L7;
        zzc = new zzx(r3, zzo.zza);     // Catch: Throwable -> L10
    L7:
        zzx r4 = zzc;     // Catch: Throwable -> L10
        monitor-exit(zzx.class);
        return r4;
    }

    static /* bridge */ /* synthetic */ void zzh(zzx r2, SplitInstallSessionState r3, int r4, int r5) {
        r2.zzd.post(new zzw(r2, r3, r4, r5));
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzs
    protected final void zza(Context r5, Intent r6) {
        Bundle r0 = r6.getBundleExtra("session_state");
        if (r0 != null) goto L5;
        return;
    L5:
        SplitInstallSessionState r1 = SplitInstallSessionState.zzd(r0);
        this.zza.zza("ListenerRegistryBroadcastReceiver.onReceive: %s", new Object[]{r1});
        zzh r2 = this.zze.zza();
        if (r1.status() != 3) goto L10;
        if (r2 == null) goto L10;
        r2.zzd(r1.zzc(), new zzv(this, r1, r6, r5));
        return;
    L10:
        zzk(r1);
    }

    final synchronized void zzi(SplitInstallStateUpdatedListener r2) {
        monitor-enter(this);
        this.zzf.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    final synchronized void zzj(SplitInstallStateUpdatedListener r2) {
        monitor-enter(this);
        this.zzf.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzk(SplitInstallSessionState r3) {
        monitor-enter(this);
        Iterator r0 = new LinkedHashSet(this.zzf).iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        ((SplitInstallStateUpdatedListener) r0.next()).onStateUpdate(r3);     // Catch: Throwable -> L10
        goto L5
    L7:
        super.zze(r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
