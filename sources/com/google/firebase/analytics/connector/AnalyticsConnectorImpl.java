package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.internal.zzc;
import com.google.firebase.analytics.connector.internal.zze;
import com.google.firebase.analytics.connector.internal.zzg;
import com.google.firebase.events.Event;
import com.google.firebase.events.Subscriber;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class AnalyticsConnectorImpl implements AnalyticsConnector {
    private static volatile AnalyticsConnector zzc;

    @VisibleForTesting
    final AppMeasurementSdk zza;

    @VisibleForTesting
    final Map zzb;

    AnalyticsConnectorImpl(AppMeasurementSdk r1) {
        Preconditions.checkNotNull(r1);
        this.zza = r1;
        this.zzb = new ConcurrentHashMap();
    }

    @NonNull
    @KeepForSdk
    public static AnalyticsConnector getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    @NonNull
    @KeepForSdk
    public static AnalyticsConnector getInstance(@NonNull FirebaseApp r1) {
        return (AnalyticsConnector) r1.get(AnalyticsConnector.class);
    }

    @NonNull
    @RequiresPermission
    @KeepForSdk
    public static AnalyticsConnector getInstance(@NonNull FirebaseApp r5, @NonNull Context r6, @NonNull Subscriber r7) {
        Preconditions.checkNotNull(r5);
        Preconditions.checkNotNull(r6);
        Preconditions.checkNotNull(r7);
        Preconditions.checkNotNull(r6.getApplicationContext());
        if (zzc != null) goto L18;
        monitor-enter(AnalyticsConnectorImpl.class);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (zzc != null) goto L12;
        Bundle r1 = new Bundle(1);     // Catch: Throwable -> L14
        if (r5.isDefaultApp() == false) goto L11;
        r7.subscribe(DataCollectionDefaultChange.class, zzb.zza, zza.zza);     // Catch: Throwable -> L14
        r1.putBoolean("dataCollectionDefaultEnabled", r5.isDataCollectionDefaultEnabled());     // Catch: Throwable -> L14
    L11:
        zzc = new AnalyticsConnectorImpl(zzee.zzg(r6, null, null, null, r1).zzd());     // Catch: Throwable -> L14
    L12:
        monitor-exit(AnalyticsConnectorImpl.class);     // Catch: Throwable -> L14
    L18:
        return zzc;
    }

    static /* synthetic */ void zza(Event r2) {
        boolean r3 = ((DataCollectionDefaultChange) r2.getPayload()).enabled;
        monitor-enter(AnalyticsConnectorImpl.class);
        ((AnalyticsConnectorImpl) Preconditions.checkNotNull(zzc)).zza.zza(r3);     // Catch: Throwable -> L7
        monitor-exit(AnalyticsConnectorImpl.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ boolean zzb(AnalyticsConnectorImpl r0, String r1) {
        return r0.zzc(r1);
    }

    private final boolean zzc(@NonNull String r2) {
        if (r2.isEmpty() == false) goto L5;
        return false;
    L5:
        if (this.zzb.containsKey(r2) == true) goto L7;
        return false;
    L7:
        if (this.zzb.get(r2) == null) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size String r2, @NonNull String r3, @NonNull Bundle r4) {
        if (r3 != null) goto L4;
    L6:
        this.zza.clearConditionalUserProperty(r2, r3, r4);
        return;
    L4:
        if (zzc.zzj(r3, r4) == true) goto L6;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @NonNull
    @KeepForSdk
    @WorkerThread
    public List<AnalyticsConnector.ConditionalUserProperty> getConditionalUserProperties(@NonNull String r3, @NonNull @Size String r4) {
        ArrayList r0 = new ArrayList();
        Iterator<Bundle> r5 = this.zza.getConditionalUserProperties(r3, r4).iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(zzc.zzb(r5.next()));
        goto L4
    L6:
        return r0;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @KeepForSdk
    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size String r2) {
        return this.zza.getMaxUserProperties(r2);
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @NonNull
    @KeepForSdk
    @WorkerThread
    public Map<String, Object> getUserProperties(boolean r3) {
        return this.zza.getUserProperties(null, null, r3);
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @KeepForSdk
    public void logEvent(@NonNull String r2, @NonNull String r3, @NonNull Bundle r4) {
        if (r4 != null) goto L5;
        r4 = new Bundle();
    L5:
        if (zzc.zzl(r2) == true) goto L8;
        return;
    L8:
        if (zzc.zzj(r3, r4) == true) goto L11;
        return;
    L11:
        if (zzc.zzh(r2, r3, r4) == true) goto L13;
        return;
    L13:
        zzc.zze(r2, r3, r4);
        this.zza.logEvent(r2, r3, r4);
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @NonNull
    @KeepForSdk
    @WorkerThread
    public AnalyticsConnector.AnalyticsConnectorHandle registerAnalyticsConnectorListener(@NonNull final String r4, @NonNull AnalyticsConnector.AnalyticsConnectorListener r5) {
        Preconditions.checkNotNull(r5);
        if (zzc.zzl(r4) == true) goto L6;
        return null;
    L6:
        if (zzc(r4) == false) goto L8;
        return null;
    L8:
        AppMeasurementSdk r0 = this.zza;
        if ("fiam".equals(r4) == false) goto L12;
        com.google.firebase.analytics.connector.internal.zza r2 = new zze(r0, r5);
    L18:
        if (r2 == null) goto L21;
        this.zzb.put(r4, r2);
        return new AnonymousClass1(this, r4);
    L21:
        return null;
    L12:
        if (CrashHianalyticsData.EVENT_ID_CRASH.equals(r4) == false) goto L14;
    L17:
        r2 = new zzg(r0, r5);
        goto L18
    L14:
        if ("clx".equals(r4) == true) goto L17;
        r2 = null;
        goto L18
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @KeepForSdk
    public void setConditionalUserProperty(@NonNull AnalyticsConnector.ConditionalUserProperty r2) {
        if (zzc.zzi(r2) == true) goto L5;
        return;
    L5:
        this.zza.setConditionalUserProperty(zzc.zza(r2));
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @KeepForSdk
    public void setUserProperty(@NonNull String r2, @NonNull String r3, @NonNull Object r4) {
        if (zzc.zzl(r2) == true) goto L6;
        return;
    L6:
        if (zzc.zzm(r2, r3) == true) goto L8;
        return;
    L8:
        this.zza.setUserProperty(r2, r3, r4);
    }
}
