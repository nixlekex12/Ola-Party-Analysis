package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg implements zza {
    private final AnalyticsConnector.AnalyticsConnectorListener zza;
    private final AppMeasurementSdk zzb;
    private final zzf zzc;

    public zzg(AppMeasurementSdk r1, AnalyticsConnector.AnalyticsConnectorListener r2) {
        this.zza = r2;
        this.zzb = r1;
        zzf r3 = new zzf(this);
        this.zzc = r3;
        r1.registerOnMeasurementEventListener(r3);
    }

    static /* bridge */ /* synthetic */ AnalyticsConnector.AnalyticsConnectorListener zzd(zzg r0) {
        return r0.zza;
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final AnalyticsConnector.AnalyticsConnectorListener zza() {
        return this.zza;
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final void zzb(Set r1) {
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final void zzc() {
    }
}
