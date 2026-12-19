package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzca extends zzbm implements zzcc {
    zzca(IBinder r2) {
        super(r2, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void beginAdUnitExposure(String r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeLong(r3);
        zzc(23, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void clearConditionalUserProperty(String r2, String r3, Bundle r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbo.zze(r0, r4);
        zzc(9, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void clearMeasurementEnabled(long r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeLong(r2);
        zzc(43, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void endAdUnitExposure(String r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeLong(r3);
        zzc(24, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void generateEventId(zzcf r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzc(22, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getAppInstanceId(zzcf r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzc(20, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getCachedAppInstanceId(zzcf r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzc(19, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getConditionalUserProperties(String r2, String r3, zzcf r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbo.zzf(r0, r4);
        zzc(10, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getCurrentScreenClass(zzcf r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzc(17, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getCurrentScreenName(zzcf r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzc(16, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getGmpAppId(zzcf r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzc(21, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getMaxUserProperties(String r2, zzcf r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzbo.zzf(r0, r3);
        zzc(6, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getTestFlag(zzcf r2, int r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        r0.writeInt(r3);
        zzc(38, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getUserProperties(String r2, String r3, boolean r4, zzcf r5) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbo.zzd(r0, r4);
        zzbo.zzf(r0, r5);
        zzc(5, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void initForTests(Map r1) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void initialize(IObjectWrapper r2, zzcl r3, long r4) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzbo.zze(r0, r3);
        r0.writeLong(r4);
        zzc(1, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void isDataCollectionEnabled(zzcf r1) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void logEvent(String r2, String r3, Bundle r4, boolean r5, boolean r6, long r7) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbo.zze(r0, r4);
        zzbo.zzd(r0, r5);
        zzbo.zzd(r0, r6);
        r0.writeLong(r7);
        zzc(2, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void logEventAndBundle(String r1, String r2, Bundle r3, zzcf r4, long r5) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void logHealthData(int r2, String r3, IObjectWrapper r4, IObjectWrapper r5, IObjectWrapper r6) throws RemoteException {
        Parcel r7 = zza();
        r7.writeInt(5);
        r7.writeString(r3);
        zzbo.zzf(r7, r4);
        zzbo.zzf(r7, r5);
        zzbo.zzf(r7, r6);
        zzc(33, r7);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityCreated(IObjectWrapper r2, Bundle r3, long r4) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzbo.zze(r0, r3);
        r0.writeLong(r4);
        zzc(27, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityDestroyed(IObjectWrapper r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        r0.writeLong(r3);
        zzc(28, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityPaused(IObjectWrapper r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        r0.writeLong(r3);
        zzc(29, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityResumed(IObjectWrapper r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        r0.writeLong(r3);
        zzc(30, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivitySaveInstanceState(IObjectWrapper r2, zzcf r3, long r4) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzbo.zzf(r0, r3);
        r0.writeLong(r4);
        zzc(31, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityStarted(IObjectWrapper r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        r0.writeLong(r3);
        zzc(25, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityStopped(IObjectWrapper r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        r0.writeLong(r3);
        zzc(26, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void performAction(Bundle r2, zzcf r3, long r4) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zze(r0, r2);
        zzbo.zzf(r0, r3);
        r0.writeLong(r4);
        zzc(32, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void registerOnMeasurementEventListener(zzci r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzc(35, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void resetAnalyticsData(long r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeLong(r2);
        zzc(12, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setConditionalUserProperty(Bundle r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zze(r0, r2);
        r0.writeLong(r3);
        zzc(8, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setConsent(Bundle r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zze(r0, r2);
        r0.writeLong(r3);
        zzc(44, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setConsentThirdParty(Bundle r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zze(r0, r2);
        r0.writeLong(r3);
        zzc(45, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setCurrentScreen(IObjectWrapper r2, String r3, String r4, long r5) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        r0.writeString(r3);
        r0.writeString(r4);
        r0.writeLong(r5);
        zzc(15, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setDataCollectionEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzd(r0, r2);
        zzc(39, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setDefaultEventParameters(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zze(r0, r2);
        zzc(42, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setEventInterceptor(zzci r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzc(34, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setInstanceIdProvider(zzck r1) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setMeasurementEnabled(boolean r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzd(r0, r2);
        r0.writeLong(r3);
        zzc(11, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setMinimumSessionDuration(long r1) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setSessionTimeoutDuration(long r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeLong(r2);
        zzc(14, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setUserId(String r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeLong(r3);
        zzc(7, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setUserProperty(String r2, String r3, IObjectWrapper r4, boolean r5, long r6) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbo.zzf(r0, r4);
        zzbo.zzd(r0, r5);
        r0.writeLong(r6);
        zzc(4, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void unregisterOnMeasurementEventListener(zzci r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zzf(r0, r2);
        zzc(36, r0);
    }
}
