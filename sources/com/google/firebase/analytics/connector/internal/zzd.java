package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: loaded from: classes2.dex */
final class zzd implements AppMeasurementSdk.OnEventListener {
    final /* synthetic */ zze zza;

    public zzd(zze r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzhj
    public final void onEvent(String r1, String r2, Bundle r3, long r4) {
        if (this.zza.zza.contains(r2) == true) goto L5;
        return;
    L5:
        Bundle r5 = new Bundle();
        r5.putString("events", zzc.zzc(r2));
        zze.zzd(this.zza).onMessageTriggered(2, r5);
    }
}
