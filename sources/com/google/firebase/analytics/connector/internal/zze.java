package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zze implements zza {
    final Set zza;
    private final AnalyticsConnector.AnalyticsConnectorListener zzb;
    private final AppMeasurementSdk zzc;
    private final zzd zzd;

    public zze(AppMeasurementSdk r1, AnalyticsConnector.AnalyticsConnectorListener r2) {
        this.zzb = r2;
        this.zzc = r1;
        zzd r3 = new zzd(this);
        this.zzd = r3;
        r1.registerOnMeasurementEventListener(r3);
        this.zza = new HashSet();
    }

    static /* bridge */ /* synthetic */ AnalyticsConnector.AnalyticsConnectorListener zzd(zze r0) {
        return r0.zzb;
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final AnalyticsConnector.AnalyticsConnectorListener zza() {
        return this.zzb;
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final void zzb(Set r6) {
        this.zza.clear();
        Set r0 = this.zza;
        HashSet r1 = new HashSet();
        Iterator r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L13;
        String r2 = (String) r7.next();
        if (r1.size() >= 50) goto L13;
        if (zzc.zzf(r2) == false) goto L4;
        if (zzc.zzg(r2) == false) goto L4;
        String r3 = zzc.zzd(r2);
        Preconditions.checkNotNull(r3);
        r1.add(r3);
    L13:
        r0.addAll(r1);
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final void zzc() {
        this.zza.clear();
    }
}
