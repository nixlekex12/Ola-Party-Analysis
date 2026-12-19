package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.Nullable;
import com.android.billingclient.api.i1;
import com.google.android.play.core.listener.StateUpdatedListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzs {
    protected final zzu zza;
    protected final Set zzb;
    private final IntentFilter zzc;
    private final Context zzd;

    @Nullable
    private zzr zze;
    private volatile boolean zzf;

    protected zzs(zzu r2, IntentFilter r3, Context r4) {
        this.zzb = new HashSet();
        this.zze = null;
        this.zzf = false;
        this.zza = r2;
        this.zzc = r3;
        this.zzd = zzbr.zza(r4);
    }

    private final void zzf() {
        if (this.zzf == true) goto L7;
        if (this.zzb.isEmpty() == false) goto L7;
    L13:
        if (this.zzf == false) goto L15;
        return;
    L15:
        if (this.zzb.isEmpty() == false) goto L21;
        zzr r0 = this.zze;
        if (r0 == null) goto L22;
        this.zzd.unregisterReceiver(r0);
        this.zze = null;
        return;
    L22:
        return;
    L21:
        return;
    L7:
        if (this.zze != null) goto L13;
        zzr r1 = new zzr(this, null);
        this.zze = r1;
        if (Build.VERSION.SDK_INT < 33) goto L11;
        i1.a(this.zzd, r1, this.zzc, 2);
        goto L13
    L11:
        this.zzd.registerReceiver(r1, this.zzc);
        goto L13
    }

    protected abstract void zza(Context r1, Intent r2);

    public final synchronized void zzb(StateUpdatedListener r4) {
        monitor-enter(this);
        this.zza.zzd("registerListener", new Object[0]);     // Catch: Throwable -> L6
        zzbv.zza(r4, "Registered Play Core listener should not be null.");     // Catch: Throwable -> L6
        this.zzb.add(r4);     // Catch: Throwable -> L6
        zzf();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzc(boolean r1) {
        monitor-enter(this);
        this.zzf = true;     // Catch: Throwable -> L7
        zzf();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(StateUpdatedListener r4) {
        monitor-enter(this);
        this.zza.zzd("unregisterListener", new Object[0]);     // Catch: Throwable -> L6
        zzbv.zza(r4, "Unregistered Play Core listener should not be null.");     // Catch: Throwable -> L6
        this.zzb.remove(r4);     // Catch: Throwable -> L6
        zzf();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zze(Object r3) {
        monitor-enter(this);
        Iterator r0 = new HashSet(this.zzb).iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        ((StateUpdatedListener) r0.next()).onStateUpdate(r3);     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
