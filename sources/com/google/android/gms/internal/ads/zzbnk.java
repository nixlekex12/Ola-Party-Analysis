package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzbnk implements BaseGmsClient.BaseConnectionCallbacks {
    final /* synthetic */ zzccn zza;
    final /* synthetic */ zzbnm zzb;

    zzbnk(zzbnm r1, zzccn r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle r2) {
        this.zza.zzc(zzbnm.zzb(this.zzb).zzp());     // Catch: DeadObjectException -> L4
        return;
    L4:
        e = move-exception;
        this.zza.zzd(e);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int r4) {
        this.zza.zzd(new RuntimeException("onConnectionSuspended: " + r4));
    }
}
