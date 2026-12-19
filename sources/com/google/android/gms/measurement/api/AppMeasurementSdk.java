package com.google.android.gms.measurement.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.gms.measurement.internal.zzhi;
import com.google.android.gms.measurement.internal.zzhj;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
public class AppMeasurementSdk {
    private final zzee zza;

    @KeepForSdk
    public static final class ConditionalUserProperty {
        private ConditionalUserProperty() {
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public interface EventInterceptor extends zzhi {
        @Override // com.google.android.gms.measurement.internal.zzhi
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        void interceptEvent(@NonNull String r1, @NonNull String r2, @NonNull Bundle r3, long r4);
    }

    @ShowFirstParty
    @KeepForSdk
    public interface OnEventListener extends zzhj {
        @Override // com.google.android.gms.measurement.internal.zzhj
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        void onEvent(@NonNull String r1, @NonNull String r2, @NonNull Bundle r3, long r4);
    }

    public AppMeasurementSdk(zzee r1) {
        this.zza = r1;
    }

    @NonNull
    @RequiresPermission
    @ShowFirstParty
    @KeepForSdk
    public static AppMeasurementSdk getInstance(@NonNull Context r1) {
        return zzee.zzg(r1, null, null, null, null).zzd();
    }

    @NonNull
    @RequiresPermission
    @KeepForSdk
    public static AppMeasurementSdk getInstance(@NonNull Context r0, @NonNull String r1, @NonNull String r2, @Nullable String r3, @NonNull Bundle r4) {
        return zzee.zzg(r0, r1, r2, r3, r4).zzd();
    }

    @KeepForSdk
    public void beginAdUnitExposure(@NonNull @Size String r2) {
        this.zza.zzu(r2);
    }

    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size String r2, @Nullable String r3, @Nullable Bundle r4) {
        this.zza.zzv(r2, r3, r4);
    }

    @KeepForSdk
    public void endAdUnitExposure(@NonNull @Size String r2) {
        this.zza.zzw(r2);
    }

    @KeepForSdk
    public long generateEventId() {
        return this.zza.zzb();
    }

    @Nullable
    @KeepForSdk
    public String getAppIdOrigin() {
        return this.zza.zzj();
    }

    @Nullable
    @KeepForSdk
    public String getAppInstanceId() {
        return this.zza.zzl();
    }

    @NonNull
    @KeepForSdk
    @WorkerThread
    public List<Bundle> getConditionalUserProperties(@Nullable String r2, @Nullable @Size String r3) {
        return this.zza.zzp(r2, r3);
    }

    @Nullable
    @KeepForSdk
    public String getCurrentScreenClass() {
        return this.zza.zzm();
    }

    @Nullable
    @KeepForSdk
    public String getCurrentScreenName() {
        return this.zza.zzn();
    }

    @Nullable
    @KeepForSdk
    public String getGmpAppId() {
        return this.zza.zzo();
    }

    @KeepForSdk
    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size String r2) {
        return this.zza.zza(r2);
    }

    @NonNull
    @KeepForSdk
    @WorkerThread
    public Map<String, Object> getUserProperties(@Nullable String r2, @Nullable @Size String r3, boolean r4) {
        return this.zza.zzq(r2, r3, r4);
    }

    @KeepForSdk
    public void logEvent(@NonNull String r2, @NonNull String r3, @NonNull Bundle r4) {
        this.zza.zzy(r2, r3, r4);
    }

    @KeepForSdk
    public void logEventNoInterceptor(@NonNull String r7, @NonNull String r8, @NonNull Bundle r9, long r10) {
        this.zza.zzz(r7, r8, r9, r10);
    }

    @Nullable
    @KeepForSdk
    public void performAction(@NonNull Bundle r3) {
        this.zza.zzc(r3, false);
    }

    @Nullable
    @KeepForSdk
    public Bundle performActionWithResponse(@NonNull Bundle r3) {
        return this.zza.zzc(r3, true);
    }

    @ShowFirstParty
    @KeepForSdk
    public void registerOnMeasurementEventListener(@NonNull OnEventListener r2) {
        this.zza.zzB(r2);
    }

    @KeepForSdk
    public void setConditionalUserProperty(@NonNull Bundle r2) {
        this.zza.zzD(r2);
    }

    @KeepForSdk
    public void setConsent(@NonNull Bundle r2) {
        this.zza.zzE(r2);
    }

    @KeepForSdk
    public void setCurrentScreen(@NonNull Activity r2, @Nullable @Size String r3, @Nullable @Size String r4) {
        this.zza.zzG(r2, r3, r4);
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public void setEventInterceptor(@NonNull EventInterceptor r2) {
        this.zza.zzJ(r2);
    }

    @KeepForSdk
    public void setMeasurementEnabled(@Nullable Boolean r2) {
        this.zza.zzK(r2);
    }

    @KeepForSdk
    public void setMeasurementEnabled(boolean r2) {
        this.zza.zzK(Boolean.valueOf(r2));
    }

    @KeepForSdk
    public void setUserProperty(@NonNull String r3, @NonNull String r4, @NonNull Object r5) {
        this.zza.zzN(r3, r4, r5, true);
    }

    @ShowFirstParty
    @KeepForSdk
    public void unregisterOnMeasurementEventListener(@NonNull OnEventListener r2) {
        this.zza.zzO(r2);
    }

    public final void zza(boolean r2) {
        this.zza.zzH(r2);
    }
}
