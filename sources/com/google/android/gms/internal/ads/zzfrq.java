package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzfrq implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    private final zzfsp zza;
    private final zzfsj zzb;
    private final Object zzc;
    private boolean zzd;
    private boolean zze;

    zzfrq(@NonNull Context r8, @NonNull Looper r9, @NonNull zzfsj r10) {
        this.zzc = new Object();
        this.zzd = false;
        this.zze = false;
        this.zzb = r10;
        this.zza = new zzfsp(r8, r9, this, this, 12800000);
    }

    private final void zzb() {
        Object r0 = this.zzc;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.zza.isConnected() == false) goto L7;
    L8:
        this.zza.disconnect();     // Catch: Throwable -> L12
    L9:
        Binder.flushPendingCommands();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        if (this.zza.isConnecting() == false) goto L9;
        goto L8
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle r4) {
        Object r5 = this.zzc;
        monitor-enter(r5);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.zze == false) goto L8;
        monitor-exit(r5);     // Catch: Throwable -> L16
        return;
    L8:
        this.zze = true;     // Catch: Throwable -> L16
        this.zza.zzp().zzg(new zzfsn(this.zzb.zzaV()));     // Catch: Exception -> L19 Throwable -> L11
    L11:
        th = move-exception;
        zzb();     // Catch: Throwable -> L16
        throw th;     // Catch: Throwable -> L16
    L10:
        zzb();     // Catch: Throwable -> L16
        monitor-exit(r5);     // Catch: Throwable -> L16
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult r1) {
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int r1) {
    }

    final void zza() {
        Object r0 = this.zzc;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd == true) goto L7;
        this.zzd = true;     // Catch: Throwable -> L9
        this.zza.checkAvailabilityAndConnect();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }
}
