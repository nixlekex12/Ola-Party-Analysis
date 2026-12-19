package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: loaded from: classes2.dex */
final class zzf implements AppMeasurementSdk.OnEventListener {
    final /* synthetic */ zzg zza;

    public zzf(zzg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzhj
    public final void onEvent(String r2, String r3, Bundle r4, long r5) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.equals(CrashHianalyticsData.EVENT_ID_CRASH) == false) goto L6;
        return;
    L6:
        if (zzc.zzk(r3) == false) goto L11;
        Bundle r6 = new Bundle();
        r6.putString("name", r3);
        r6.putLong("timestampInMillis", r5);
        r6.putBundle("params", r4);
        zzg.zzd(this.zza).onMessageTriggered(3, r6);
        return;
    }
}
