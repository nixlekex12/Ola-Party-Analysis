package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.android.gms.measurement.internal.zzgi;
import com.google.android.gms.measurement.internal.zzhe;
import com.google.android.gms.measurement.internal.zzhi;
import com.google.android.gms.measurement.internal.zzhj;
import com.google.android.gms.measurement.internal.zzio;
import com.google.android.gms.measurement.internal.zzit;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
@Deprecated
public class AppMeasurement {
    private static volatile AppMeasurement zza;
    private final zzd zzb;

    @ShowFirstParty
    @KeepForSdk
    public static class ConditionalUserProperty {

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public boolean mActive;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public String mAppId;

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mCreationTimestamp;

        @NonNull
        @Keep
        public String mExpiredEventName;

        @NonNull
        @Keep
        public Bundle mExpiredEventParams;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public String mName;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public String mOrigin;

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mTimeToLive;

        @NonNull
        @Keep
        public String mTimedOutEventName;

        @NonNull
        @Keep
        public Bundle mTimedOutEventParams;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public String mTriggerEventName;

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mTriggerTimeout;

        @NonNull
        @Keep
        public String mTriggeredEventName;

        @NonNull
        @Keep
        public Bundle mTriggeredEventParams;

        @ShowFirstParty
        @Keep
        @KeepForSdk
        public long mTriggeredTimestamp;

        @NonNull
        @Keep
        @ShowFirstParty
        @KeepForSdk
        public Object mValue;

        @KeepForSdk
        public ConditionalUserProperty() {
        }

        @VisibleForTesting
        ConditionalUserProperty(@NonNull Bundle r7) {
            Preconditions.checkNotNull(r7);
            this.mAppId = (String) zzhe.zza(r7, HiAnalyticsConstant.BI_KEY_APP_ID, String.class, null);
            this.mOrigin = (String) zzhe.zza(r7, "origin", String.class, null);
            this.mName = (String) zzhe.zza(r7, "name", String.class, null);
            this.mValue = zzhe.zza(r7, "value", Object.class, null);
            this.mTriggerEventName = (String) zzhe.zza(r7, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) zzhe.zza(r7, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) zzhe.zza(r7, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) zzhe.zza(r7, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) zzhe.zza(r7, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) zzhe.zza(r7, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) zzhe.zza(r7, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) zzhe.zza(r7, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) zzhe.zza(r7, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) zzhe.zza(r7, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) zzhe.zza(r7, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) zzhe.zza(r7, "triggered_timestamp", Long.class, 0L)).longValue();
        }

        @KeepForSdk
        public ConditionalUserProperty(@NonNull ConditionalUserProperty r3) {
            Preconditions.checkNotNull(r3);
            this.mAppId = r3.mAppId;
            this.mOrigin = r3.mOrigin;
            this.mCreationTimestamp = r3.mCreationTimestamp;
            this.mName = r3.mName;
            Object r0 = r3.mValue;
            if (r0 == null) goto L7;
            Object r1 = zzit.zza(r0);
            this.mValue = r1;
            if (r1 != null) goto L7;
            this.mValue = r3.mValue;
        L7:
            this.mActive = r3.mActive;
            this.mTriggerEventName = r3.mTriggerEventName;
            this.mTriggerTimeout = r3.mTriggerTimeout;
            this.mTimedOutEventName = r3.mTimedOutEventName;
            Bundle r2 = r3.mTimedOutEventParams;
            if (r2 == null) goto L10;
            this.mTimedOutEventParams = new Bundle(r2);
        L10:
            this.mTriggeredEventName = r3.mTriggeredEventName;
            Bundle r4 = r3.mTriggeredEventParams;
            if (r4 == null) goto L13;
            this.mTriggeredEventParams = new Bundle(r4);
        L13:
            this.mTriggeredTimestamp = r3.mTriggeredTimestamp;
            this.mTimeToLive = r3.mTimeToLive;
            this.mExpiredEventName = r3.mExpiredEventName;
            Bundle r5 = r3.mExpiredEventParams;
            if (r5 == null) goto L17;
            this.mExpiredEventParams = new Bundle(r5);
            return;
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

    public AppMeasurement(zzgi r2) {
        this.zzb = new zza(r2);
    }

    public AppMeasurement(zzio r2) {
        this.zzb = new zzb(r2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @NonNull
    @Keep
    @Deprecated
    @RequiresPermission
    @ShowFirstParty
    @KeepForSdk
    public static AppMeasurement getInstance(@NonNull Context r14) {
        if (zza != null) goto L23;
        monitor-enter(AppMeasurement.class);
    L19:
        th = move-exception;
        throw th;
    L7:
        if (zza == null) goto L11;
    L17:
        monitor-exit(AppMeasurement.class);     // Catch: Throwable -> L19
        goto L23
    L11:
        zzio r2 = (zzio) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", new Class[]{Context.class, Bundle.class}).invoke(null, new Object[]{r14, null});     // Catch: Throwable -> L19
        if (r2 == null) goto L16;
        zza = new AppMeasurement(r2);     // Catch: Throwable -> L19
        goto L17
    L16:
        zza = new AppMeasurement(zzgi.zzp(r14, new zzcl(0, 0, true, null, null, null, null, null), null));     // Catch: Throwable -> L19
    L23:
        return zza;
    }

    @Keep
    public void beginAdUnitExposure(@NonNull @Size String r2) {
        this.zzb.zzp(r2);
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull @Size String r2, @NonNull String r3, @NonNull Bundle r4) {
        this.zzb.zzq(r2, r3, r4);
    }

    @Keep
    public void endAdUnitExposure(@NonNull @Size String r2) {
        this.zzb.zzr(r2);
    }

    @Keep
    public long generateEventId() {
        return this.zzb.zzb();
    }

    @NonNull
    @Keep
    public String getAppInstanceId() {
        return this.zzb.zzh();
    }

    @NonNull
    @KeepForSdk
    public Boolean getBoolean() {
        return this.zzb.zzc();
    }

    @NonNull
    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public List<ConditionalUserProperty> getConditionalUserProperties(@NonNull String r3, @NonNull @Size String r4) {
        List r5 = this.zzb.zzm(r3, r4);
        if (r5 != null) goto L5;
        int r0 = 0;
    L6:
        ArrayList r6 = new ArrayList(r0);
        Iterator r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        r6.add(new ConditionalUserProperty((Bundle) r7.next()));
        goto L8
    L10:
        return r6;
    L5:
        r0 = r5.size();
        goto L6
    }

    @NonNull
    @Keep
    public String getCurrentScreenClass() {
        return this.zzb.zzi();
    }

    @NonNull
    @Keep
    public String getCurrentScreenName() {
        return this.zzb.zzj();
    }

    @NonNull
    @KeepForSdk
    public Double getDouble() {
        return this.zzb.zzd();
    }

    @NonNull
    @Keep
    public String getGmpAppId() {
        return this.zzb.zzk();
    }

    @NonNull
    @KeepForSdk
    public Integer getInteger() {
        return this.zzb.zze();
    }

    @NonNull
    @KeepForSdk
    public Long getLong() {
        return this.zzb.zzf();
    }

    @Keep
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size String r2) {
        return this.zzb.zza(r2);
    }

    @NonNull
    @KeepForSdk
    public String getString() {
        return this.zzb.zzl();
    }

    @NonNull
    @VisibleForTesting
    @Keep
    @WorkerThread
    protected Map<String, Object> getUserProperties(@NonNull String r2, @NonNull @Size String r3, boolean r4) {
        return this.zzb.zzo(r2, r3, r4);
    }

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public Map<String, Object> getUserProperties(boolean r2) {
        return this.zzb.zzn(r2);
    }

    @ShowFirstParty
    @Keep
    public void logEventInternal(@NonNull String r2, @NonNull String r3, @NonNull Bundle r4) {
        this.zzb.zzs(r2, r3, r4);
    }

    @ShowFirstParty
    @KeepForSdk
    public void logEventInternalNoInterceptor(@NonNull String r7, @NonNull String r8, @NonNull Bundle r9, long r10) {
        this.zzb.zzt(r7, r8, r9, r10);
    }

    @ShowFirstParty
    @KeepForSdk
    public void registerOnMeasurementEventListener(@NonNull OnEventListener r2) {
        this.zzb.zzu(r2);
    }

    @ShowFirstParty
    @Keep
    @KeepForSdk
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty r6) {
        Preconditions.checkNotNull(r6);
        zzd r0 = this.zzb;
        Bundle r1 = new Bundle();
        String r2 = r6.mAppId;
        if (r2 == null) goto L5;
        r1.putString(HiAnalyticsConstant.BI_KEY_APP_ID, r2);
    L5:
        String r3 = r6.mOrigin;
        if (r3 == null) goto L8;
        r1.putString("origin", r3);
    L8:
        String r4 = r6.mName;
        if (r4 == null) goto L11;
        r1.putString("name", r4);
    L11:
        Object r5 = r6.mValue;
        if (r5 == null) goto L14;
        zzhe.zzb(r1, r5);
    L14:
        String r7 = r6.mTriggerEventName;
        if (r7 == null) goto L17;
        r1.putString("trigger_event_name", r7);
    L17:
        r1.putLong("trigger_timeout", r6.mTriggerTimeout);
        String r8 = r6.mTimedOutEventName;
        if (r8 == null) goto L20;
        r1.putString("timed_out_event_name", r8);
    L20:
        Bundle r9 = r6.mTimedOutEventParams;
        if (r9 == null) goto L23;
        r1.putBundle("timed_out_event_params", r9);
    L23:
        String r10 = r6.mTriggeredEventName;
        if (r10 == null) goto L26;
        r1.putString("triggered_event_name", r10);
    L26:
        Bundle r11 = r6.mTriggeredEventParams;
        if (r11 == null) goto L29;
        r1.putBundle("triggered_event_params", r11);
    L29:
        r1.putLong("time_to_live", r6.mTimeToLive);
        String r12 = r6.mExpiredEventName;
        if (r12 == null) goto L32;
        r1.putString("expired_event_name", r12);
    L32:
        Bundle r13 = r6.mExpiredEventParams;
        if (r13 == null) goto L35;
        r1.putBundle("expired_event_params", r13);
    L35:
        r1.putLong("creation_timestamp", r6.mCreationTimestamp);
        r1.putBoolean("active", r6.mActive);
        r1.putLong("triggered_timestamp", r6.mTriggeredTimestamp);
        r0.zzv(r1);
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public void setEventInterceptor(@NonNull EventInterceptor r2) {
        this.zzb.zzw(r2);
    }

    @ShowFirstParty
    @KeepForSdk
    public void unregisterOnMeasurementEventListener(@NonNull OnEventListener r2) {
        this.zzb.zzx(r2);
    }
}
