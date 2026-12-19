package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzbct implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzbcu zza;

    zzbct(zzbcu r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult r4) {
        Object r5 = zzbcu.zze(this.zza);
        monitor-enter(r5);
        zzbcu.zzk(this.zza, null);     // Catch: Throwable -> L10
        zzbcu r0 = this.zza;     // Catch: Throwable -> L10
        if (zzbcu.zzc(r0) == null) goto L7;
        zzbcu.zzf(r0, null);     // Catch: Throwable -> L10
    L7:
        zzbcu.zze(this.zza).notifyAll();     // Catch: Throwable -> L10
        monitor-exit(r5);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
