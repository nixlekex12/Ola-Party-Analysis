package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.collection.a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends com.google.android.gms.internal.measurement.zzcb {

    @VisibleForTesting
    zzgi zza;

    @GuardedBy
    private final Map zzb;

    public AppMeasurementDynamiteService() {
        this.zzb = new a();
    }

    @EnsuresNonNull
    private final void zzb() {
        if (this.zza == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("Attempting to perform action before initialize.");
    }

    private final void zzc(com.google.android.gms.internal.measurement.zzcf r2, String r3) {
        zzb();
        this.zza.zzv().zzV(r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void beginAdUnitExposure(@NonNull String r2, long r3) throws RemoteException {
        zzb();
        this.zza.zzd().zzd(r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearConditionalUserProperty(@NonNull String r2, @NonNull String r3, @NonNull Bundle r4) throws RemoteException {
        zzb();
        this.zza.zzq().zzA(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearMeasurementEnabled(long r1) throws RemoteException {
        zzb();
        this.zza.zzq().zzW(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void endAdUnitExposure(@NonNull String r2, long r3) throws RemoteException {
        zzb();
        this.zza.zzd().zze(r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void generateEventId(com.google.android.gms.internal.measurement.zzcf r4) throws RemoteException {
        zzb();
        long r0 = this.zza.zzv().zzq();
        zzb();
        this.zza.zzv().zzU(r4, r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getAppInstanceId(com.google.android.gms.internal.measurement.zzcf r3) throws RemoteException {
        zzb();
        this.zza.zzaA().zzp(new zzh(this, r3));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCachedAppInstanceId(com.google.android.gms.internal.measurement.zzcf r2) throws RemoteException {
        zzb();
        zzc(r2, this.zza.zzq().zzo());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getConditionalUserProperties(String r3, String r4, com.google.android.gms.internal.measurement.zzcf r5) throws RemoteException {
        zzb();
        this.zza.zzaA().zzp(new zzl(this, r5, r3, r4));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenClass(com.google.android.gms.internal.measurement.zzcf r2) throws RemoteException {
        zzb();
        zzc(r2, this.zza.zzq().zzp());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenName(com.google.android.gms.internal.measurement.zzcf r2) throws RemoteException {
        zzb();
        zzc(r2, this.zza.zzq().zzq());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getGmpAppId(com.google.android.gms.internal.measurement.zzcf r5) throws RemoteException {
        zzb();
        zzin r0 = this.zza.zzq();
        if (r0.zzs.zzw() == null) goto L11;
        String r1 = r0.zzs.zzw();
    L9:
        zzc(r5, r1);
        return;
    L11:
        r1 = zzit.zzc(r0.zzs.zzav(), "google_app_id", r0.zzs.zzz());     // Catch: IllegalStateException -> L7
    L7:
        e = move-exception;
        r0.zzs.zzaz().zzd().zzb("getGoogleAppId failed with exception", e);
        r1 = null;
        goto L9
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getMaxUserProperties(String r2, com.google.android.gms.internal.measurement.zzcf r3) throws RemoteException {
        zzb();
        this.zza.zzq().zzh(r2);
        zzb();
        this.zza.zzv().zzT(r3, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getTestFlag(com.google.android.gms.internal.measurement.zzcf r5, int r6) throws RemoteException {
        zzb();
        if (r6 != 0) goto L5;
        this.zza.zzv().zzV(r5, this.zza.zzq().zzr());
        return;
    L5:
        if (r6 != 1) goto L7;
        this.zza.zzv().zzU(r5, this.zza.zzq().zzm().longValue());
        return;
    L7:
        if (r6 != 2) goto L9;
        zzlp r7 = this.zza.zzv();
        double r0 = this.zza.zzq().zzj().doubleValue();
        Bundle r2 = new Bundle();
        r2.putDouble("r", r0);
        r5.zzd(r2);     // Catch: RemoteException -> L20
        return;
    L20:
        e = move-exception;
        r7.zzs.zzaz().zzk().zzb("Error returning double value to wrapper", e);
        return;
    L9:
        if (r6 != 3) goto L11;
        this.zza.zzv().zzT(r5, this.zza.zzq().zzl().intValue());
        return;
    L11:
        if (r6 == 4) goto L13;
        return;
    L13:
        this.zza.zzv().zzP(r5, this.zza.zzq().zzi().booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getUserProperties(String r9, String r10, boolean r11, com.google.android.gms.internal.measurement.zzcf r12) throws RemoteException {
        zzb();
        this.zza.zzaA().zzp(new zzj(this, r12, r9, r10, r11));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initForTests(@NonNull Map r1) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initialize(IObjectWrapper r2, com.google.android.gms.internal.measurement.zzcl r3, long r4) throws RemoteException {
        zzgi r0 = this.zza;
        if (r0 != null) goto L6;
        this.zza = zzgi.zzp((Context) Preconditions.checkNotNull((Context) ObjectWrapper.unwrap(r2)), r3, Long.valueOf(r4));
        return;
    L6:
        r0.zzaz().zzk().zza("Attempting to initialize multiple times");
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void isDataCollectionEnabled(com.google.android.gms.internal.measurement.zzcf r3) throws RemoteException {
        zzb();
        this.zza.zzaA().zzp(new zzm(this, r3));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEvent(@NonNull String r11, @NonNull String r12, @NonNull Bundle r13, boolean r14, boolean r15, long r16) throws RemoteException {
        zzb();
        this.zza.zzq().zzF(r11, r12, r13, r14, r15, r16);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEventAndBundle(String r8, String r9, Bundle r10, com.google.android.gms.internal.measurement.zzcf r11, long r12) throws RemoteException {
        zzb();
        Preconditions.checkNotEmpty(r9);
        if (r10 == null) goto L5;
        Bundle r0 = new Bundle(r10);
    L6:
        r0.putString("_o", "app");
        zzav r1 = new zzav(r9, new zzat(r10), "app", r12);
        this.zza.zzaA().zzp(new zzi(this, r11, r1, r8));
        return;
    L5:
        r0 = new Bundle();
        goto L6
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logHealthData(int r10, @NonNull String r11, @NonNull IObjectWrapper r12, @NonNull IObjectWrapper r13, @NonNull IObjectWrapper r14) throws RemoteException {
        zzb();
        Object r0 = null;
        if (r12 != null) goto L5;
        Object r6 = null;
    L6:
        if (r13 != null) goto L8;
        Object r7 = null;
    L9:
        if (r14 == null) goto L12;
        r0 = ObjectWrapper.unwrap(r14);
    L12:
        this.zza.zzaz().zzt(r10, true, false, r11, r6, r7, r0);
        return;
    L8:
        r7 = ObjectWrapper.unwrap(r13);
        goto L9
    L5:
        r6 = ObjectWrapper.unwrap(r12);
        goto L6
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityCreated(@NonNull IObjectWrapper r1, @NonNull Bundle r2, long r3) throws RemoteException {
        zzb();
        zzim r4 = this.zza.zzq().zza;
        if (r4 == null) goto L6;
        this.zza.zzq().zzB();
        r4.onActivityCreated((Activity) ObjectWrapper.unwrap(r1), r2);
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityDestroyed(@NonNull IObjectWrapper r1, long r2) throws RemoteException {
        zzb();
        zzim r3 = this.zza.zzq().zza;
        if (r3 == null) goto L6;
        this.zza.zzq().zzB();
        r3.onActivityDestroyed((Activity) ObjectWrapper.unwrap(r1));
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityPaused(@NonNull IObjectWrapper r1, long r2) throws RemoteException {
        zzb();
        zzim r3 = this.zza.zzq().zza;
        if (r3 == null) goto L6;
        this.zza.zzq().zzB();
        r3.onActivityPaused((Activity) ObjectWrapper.unwrap(r1));
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityResumed(@NonNull IObjectWrapper r1, long r2) throws RemoteException {
        zzb();
        zzim r3 = this.zza.zzq().zza;
        if (r3 == null) goto L6;
        this.zza.zzq().zzB();
        r3.onActivityResumed((Activity) ObjectWrapper.unwrap(r1));
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivitySaveInstanceState(IObjectWrapper r2, com.google.android.gms.internal.measurement.zzcf r3, long r4) throws RemoteException {
        zzb();
        zzim r5 = this.zza.zzq().zza;
        Bundle r6 = new Bundle();
        if (r5 == null) goto L10;
        this.zza.zzq().zzB();
        r5.onActivitySaveInstanceState((Activity) ObjectWrapper.unwrap(r2), r6);
    L10:
        r3.zzd(r6);     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        this.zza.zzaz().zzk().zzb("Error returning bundle value to wrapper", e);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStarted(@NonNull IObjectWrapper r1, long r2) throws RemoteException {
        zzb();
        if (this.zza.zzq().zza == null) goto L6;
        this.zza.zzq().zzB();
        Activity r3 = (Activity) ObjectWrapper.unwrap(r1);
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStopped(@NonNull IObjectWrapper r1, long r2) throws RemoteException {
        zzb();
        if (this.zza.zzq().zza == null) goto L6;
        this.zza.zzq().zzB();
        Activity r3 = (Activity) ObjectWrapper.unwrap(r1);
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void performAction(Bundle r1, com.google.android.gms.internal.measurement.zzcf r2, long r3) throws RemoteException {
        zzb();
        r2.zzd(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.zzci r4) throws RemoteException {
        zzb();
        Map r0 = this.zzb;
        monitor-enter(r0);
        zzhj r1 = (zzhj) this.zzb.get(Integer.valueOf(r4.zzd()));     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        r1 = new zzo(this, r4);     // Catch: Throwable -> L10
        this.zzb.put(Integer.valueOf(r4.zzd()), r1);     // Catch: Throwable -> L10
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L10
        this.zza.zzq().zzK(r1);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void resetAnalyticsData(long r2) throws RemoteException {
        zzb();
        this.zza.zzq().zzL(r2);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConditionalUserProperty(@NonNull Bundle r2, long r3) throws RemoteException {
        zzb();
        if (r2 != null) goto L6;
        this.zza.zzaz().zzd().zza("Conditional user property must not be null");
        return;
    L6:
        this.zza.zzq().zzR(r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsent(@NonNull Bundle r2, long r3) throws RemoteException {
        zzb();
        this.zza.zzq().zzU(r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsentThirdParty(@NonNull Bundle r3, long r4) throws RemoteException {
        zzb();
        this.zza.zzq().zzS(r3, -20, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setCurrentScreen(@NonNull IObjectWrapper r1, @NonNull String r2, @NonNull String r3, long r4) throws RemoteException {
        zzb();
        this.zza.zzs().zzw((Activity) ObjectWrapper.unwrap(r1), r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDataCollectionEnabled(boolean r4) throws RemoteException {
        zzb();
        zzin r0 = this.zza.zzq();
        r0.zza();
        r0.zzs.zzaA().zzp(new zzij(r0, r4));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDefaultEventParameters(@NonNull Bundle r4) {
        zzb();
        final zzin r0 = this.zza.zzq();
        if (r4 != null) goto L5;
        final Bundle r5 = null;
    L6:
        r0.zzs.zzaA().zzp(new zzhn(r0, r5));
        return;
    L5:
        r5 = new Bundle(r4);
        goto L6
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setEventInterceptor(com.google.android.gms.internal.measurement.zzci r3) throws RemoteException {
        zzb();
        zzn r0 = new zzn(this, r3);
        if (this.zza.zzaA().zzs() == false) goto L6;
        this.zza.zzq().zzV(r0);
        return;
    L6:
        this.zza.zzaA().zzp(new zzk(this, r0));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setInstanceIdProvider(com.google.android.gms.internal.measurement.zzck r1) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMeasurementEnabled(boolean r1, long r2) throws RemoteException {
        zzb();
        this.zza.zzq().zzW(Boolean.valueOf(r1));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMinimumSessionDuration(long r1) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setSessionTimeoutDuration(long r4) throws RemoteException {
        zzb();
        zzin r0 = this.zza.zzq();
        r0.zzs.zzaA().zzp(new zzhr(r0, r4));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserId(@NonNull final String r9, long r10) throws RemoteException {
        zzb();
        final zzin r1 = this.zza.zzq();
        if (r9 != null) goto L5;
    L8:
        r1.zzs.zzaA().zzp(new zzhp(r1, r9));
        r1.zzZ(null, "_id", r9, true, r10);
        return;
    L5:
        if (TextUtils.isEmpty(r9) == false) goto L8;
        r1.zzs.zzaz().zzk().zza("User ID must be non-empty or null");
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserProperty(@NonNull String r8, @NonNull String r9, @NonNull IObjectWrapper r10, boolean r11, long r12) throws RemoteException {
        zzb();
        Object r3 = ObjectWrapper.unwrap(r10);
        this.zza.zzq().zzZ(r8, r9, r3, r11, r12);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.zzci r4) throws RemoteException {
        zzb();
        Map r0 = this.zzb;
        monitor-enter(r0);
        zzhj r1 = (zzhj) this.zzb.remove(Integer.valueOf(r4.zzd()));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        if (r1 != null) goto L8;
        r1 = new zzo(this, r4);
    L8:
        this.zza.zzq().zzab(r1);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
