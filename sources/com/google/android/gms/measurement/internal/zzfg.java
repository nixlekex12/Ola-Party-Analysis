package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
final class zzfg extends BroadcastReceiver {

    @VisibleForTesting
    static final String zza = null;
    private final zzli zzb;
    private boolean zzc;
    private boolean zzd;

    static {
        zza = zzfg.class.getName();
    }

    zzfg(zzli r1) {
        Preconditions.checkNotNull(r1);
        this.zzb = r1;
    }

    static /* bridge */ /* synthetic */ zzli zza(zzfg r0) {
        return r0.zzb;
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context r2, Intent r3) {
        this.zzb.zzB();
        String r4 = r3.getAction();
        this.zzb.zzaz().zzj().zzb("NetworkBroadcastReceiver received action", r4);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(r4) == false) goto L8;
        boolean r5 = this.zzb.zzl().zza();
        if (this.zzd == r5) goto L10;
        this.zzd = r5;
        this.zzb.zzaA().zzp(new zzff(this, r5));
        return;
    L10:
        return;
    L8:
        this.zzb.zzaz().zzk().zzb("NetworkBroadcastReceiver received unknown action", r4);
    }

    @WorkerThread
    public final void zzb() {
        this.zzb.zzB();
        this.zzb.zzaA().zzg();
        if (this.zzc == false) goto L5;
        return;
    L5:
        this.zzb.zzav().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.zzd = this.zzb.zzl().zza();
        this.zzb.zzaz().zzj().zzb("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.zzd));
        this.zzc = true;
    }

    @WorkerThread
    public final void zzc() {
        this.zzb.zzB();
        this.zzb.zzaA().zzg();
        this.zzb.zzaA().zzg();
        if (this.zzc == false) goto L12;
        this.zzb.zzaz().zzj().zza("Unregistering connectivity change receiver");
        this.zzc = false;
        this.zzd = false;
        this.zzb.zzav().unregisterReceiver(this);     // Catch: IllegalArgumentException -> L7
        return;
    L7:
        e = move-exception;
        this.zzb.zzaz().zzd().zzb("Failed to unregister the network broadcast receiver", e);
        return;
    }
}
