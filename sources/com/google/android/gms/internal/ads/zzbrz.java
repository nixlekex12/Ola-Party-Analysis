package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;

/* JADX INFO: loaded from: classes3.dex */
final class zzbrz implements InitializationCompleteCallback {
    final /* synthetic */ zzbnr zza;

    zzbrz(zzbsg r1, zzbnr r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.ads.mediation.InitializationCompleteCallback
    public final void onInitializationFailed(String r2) {
        this.zza.zze(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.mediation.InitializationCompleteCallback
    public final void onInitializationSucceeded() {
        this.zza.zzf();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }
}
