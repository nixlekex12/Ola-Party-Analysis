package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzbnl implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzccn zza;

    zzbnl(zzbnm r1, zzccn r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult r2) {
        RuntimeException r3 = new RuntimeException("Connection failed.");
        this.zza.zzd(r3);
    }
}
