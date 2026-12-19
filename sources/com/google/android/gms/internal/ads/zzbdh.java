package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzbdh implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzccn zza;
    final /* synthetic */ zzbdi zzb;

    zzbdh(zzbdi r1, zzccn r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult r4) {
        Object r5 = zzbdi.zzb(this.zzb);
        monitor-enter(r5);
        this.zza.zzd(new RuntimeException("Connection failed."));     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
