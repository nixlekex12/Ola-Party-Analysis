package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzbdg implements BaseGmsClient.BaseConnectionCallbacks {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ zzbcy zza;
    final /* synthetic */ zzccn zzb;
    final /* synthetic */ zzbdi zzc;

    zzbdg(zzbdi r1, zzbcy r2, zzccn r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle r6) {
        Object r7 = zzbdi.zzb(this.zzc);
        monitor-enter(r7);
        zzbdi r0 = this.zzc;     // Catch: Throwable -> L15
        if (zzbdi.zzf(r0) == false) goto L8;
        monitor-exit(r7);     // Catch: Throwable -> L15
        return;
    L8:
        zzbdi.zzd(r0, true);     // Catch: Throwable -> L15
        final zzbcx r1 = zzbdi.zza(this.zzc);     // Catch: Throwable -> L15
        if (r1 != null) goto L12;
        monitor-exit(r7);     // Catch: Throwable -> L15
        return;
    L12:
        zzgge r2 = zzcci.zza;     // Catch: Throwable -> L15
        final zzbcy r3 = this.zza;     // Catch: Throwable -> L15
        final zzccn r4 = this.zzb;     // Catch: Throwable -> L15
        final com.google.common.util.concurrent.m r5 = r2.zza(new zzbdd(this, r1, r3, r4));     // Catch: Throwable -> L15
        final zzccn r8 = this.zzb;     // Catch: Throwable -> L15
        r8.addListener(new zzbde(r8, r5), zzcci.zzf);     // Catch: Throwable -> L15
        monitor-exit(r7);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int r1) {
    }
}
