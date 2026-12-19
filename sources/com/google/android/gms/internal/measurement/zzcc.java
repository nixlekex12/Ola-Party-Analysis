package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface zzcc extends IInterface {
    void beginAdUnitExposure(String r1, long r2) throws RemoteException;

    void clearConditionalUserProperty(String r1, String r2, Bundle r3) throws RemoteException;

    void clearMeasurementEnabled(long r1) throws RemoteException;

    void endAdUnitExposure(String r1, long r2) throws RemoteException;

    void generateEventId(zzcf r1) throws RemoteException;

    void getAppInstanceId(zzcf r1) throws RemoteException;

    void getCachedAppInstanceId(zzcf r1) throws RemoteException;

    void getConditionalUserProperties(String r1, String r2, zzcf r3) throws RemoteException;

    void getCurrentScreenClass(zzcf r1) throws RemoteException;

    void getCurrentScreenName(zzcf r1) throws RemoteException;

    void getGmpAppId(zzcf r1) throws RemoteException;

    void getMaxUserProperties(String r1, zzcf r2) throws RemoteException;

    void getTestFlag(zzcf r1, int r2) throws RemoteException;

    void getUserProperties(String r1, String r2, boolean r3, zzcf r4) throws RemoteException;

    void initForTests(Map r1) throws RemoteException;

    void initialize(IObjectWrapper r1, zzcl r2, long r3) throws RemoteException;

    void isDataCollectionEnabled(zzcf r1) throws RemoteException;

    void logEvent(String r1, String r2, Bundle r3, boolean r4, boolean r5, long r6) throws RemoteException;

    void logEventAndBundle(String r1, String r2, Bundle r3, zzcf r4, long r5) throws RemoteException;

    void logHealthData(int r1, String r2, IObjectWrapper r3, IObjectWrapper r4, IObjectWrapper r5) throws RemoteException;

    void onActivityCreated(IObjectWrapper r1, Bundle r2, long r3) throws RemoteException;

    void onActivityDestroyed(IObjectWrapper r1, long r2) throws RemoteException;

    void onActivityPaused(IObjectWrapper r1, long r2) throws RemoteException;

    void onActivityResumed(IObjectWrapper r1, long r2) throws RemoteException;

    void onActivitySaveInstanceState(IObjectWrapper r1, zzcf r2, long r3) throws RemoteException;

    void onActivityStarted(IObjectWrapper r1, long r2) throws RemoteException;

    void onActivityStopped(IObjectWrapper r1, long r2) throws RemoteException;

    void performAction(Bundle r1, zzcf r2, long r3) throws RemoteException;

    void registerOnMeasurementEventListener(zzci r1) throws RemoteException;

    void resetAnalyticsData(long r1) throws RemoteException;

    void setConditionalUserProperty(Bundle r1, long r2) throws RemoteException;

    void setConsent(Bundle r1, long r2) throws RemoteException;

    void setConsentThirdParty(Bundle r1, long r2) throws RemoteException;

    void setCurrentScreen(IObjectWrapper r1, String r2, String r3, long r4) throws RemoteException;

    void setDataCollectionEnabled(boolean r1) throws RemoteException;

    void setDefaultEventParameters(Bundle r1) throws RemoteException;

    void setEventInterceptor(zzci r1) throws RemoteException;

    void setInstanceIdProvider(zzck r1) throws RemoteException;

    void setMeasurementEnabled(boolean r1, long r2) throws RemoteException;

    void setMinimumSessionDuration(long r1) throws RemoteException;

    void setSessionTimeoutDuration(long r1) throws RemoteException;

    void setUserId(String r1, long r2) throws RemoteException;

    void setUserProperty(String r1, String r2, IObjectWrapper r3, boolean r4, long r5) throws RemoteException;

    void unregisterOnMeasurementEventListener(zzci r1) throws RemoteException;
}
