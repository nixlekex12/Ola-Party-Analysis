package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.gms.measurement.internal.zzio;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallations;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseAnalytics {
    private static volatile FirebaseAnalytics zza;
    private final zzee zzb;
    private ExecutorService zzc;

    public static final enum ConsentStatus extends Enum<ConsentStatus> {

        @NonNull
        public static final ConsentStatus DENIED = null;

        @NonNull
        public static final ConsentStatus GRANTED = null;
        private static final /* synthetic */ ConsentStatus[] zza = null;

        static {
            ConsentStatus r0 = new ConsentStatus("GRANTED", 0);
            GRANTED = r0;
            ConsentStatus r1 = new ConsentStatus("DENIED", 1);
            DENIED = r1;
            zza = new ConsentStatus[]{r0, r1};
        }

        private ConsentStatus(String r1, int r2) {
            super(r1, r2);
        }

        @NonNull
        public static ConsentStatus valueOf(@NonNull String r1) {
            return (ConsentStatus) Enum.valueOf(ConsentStatus.class, r1);
        }

        @NonNull
        public static ConsentStatus[] values() {
            return (ConsentStatus[]) zza.clone();
        }
    }

    public static final enum ConsentType extends Enum<ConsentType> {

        @NonNull
        public static final ConsentType AD_STORAGE = null;

        @NonNull
        public static final ConsentType ANALYTICS_STORAGE = null;
        private static final /* synthetic */ ConsentType[] zza = null;

        static {
            ConsentType r0 = new ConsentType("AD_STORAGE", 0);
            AD_STORAGE = r0;
            ConsentType r1 = new ConsentType("ANALYTICS_STORAGE", 1);
            ANALYTICS_STORAGE = r1;
            zza = new ConsentType[]{r0, r1};
        }

        private ConsentType(String r1, int r2) {
            super(r1, r2);
        }

        @NonNull
        public static ConsentType valueOf(@NonNull String r1) {
            return (ConsentType) Enum.valueOf(ConsentType.class, r1);
        }

        @NonNull
        public static ConsentType[] values() {
            return (ConsentType[]) zza.clone();
        }
    }

    public static class Event {

        @NonNull
        @Deprecated
        public static final String CHECKOUT_PROGRESS = "checkout_progress";

        @NonNull
        @Deprecated
        public static final String ECOMMERCE_PURCHASE = "ecommerce_purchase";

        @NonNull
        @Deprecated
        public static final String PRESENT_OFFER = "present_offer";

        @NonNull
        @Deprecated
        public static final String PURCHASE_REFUND = "purchase_refund";

        @NonNull
        @Deprecated
        public static final String SET_CHECKOUT_OPTION = "set_checkout_option";

        protected Event() {
        }
    }

    public static class Param {

        @NonNull
        @Deprecated
        public static final String CHECKOUT_OPTION = "checkout_option";

        @NonNull
        @Deprecated
        public static final String CHECKOUT_STEP = "checkout_step";

        @NonNull
        @Deprecated
        public static final String ITEM_LIST = "item_list";

        @NonNull
        @Deprecated
        public static final String ITEM_LOCATION_ID = "item_location_id";

        @NonNull
        @Deprecated
        public static final String SIGN_UP_METHOD = "sign_up_method";

        protected Param() {
        }
    }

    public static class UserProperty {
        protected UserProperty() {
        }
    }

    public FirebaseAnalytics(zzee r1) {
        Preconditions.checkNotNull(r1);
        this.zzb = r1;
    }

    @NonNull
    @RequiresPermission
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context r2) {
        if (zza != null) goto L15;
        monitor-enter(FirebaseAnalytics.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (zza != null) goto L9;
        zza = new FirebaseAnalytics(zzee.zzg(r2, null, null, null, null));     // Catch: Throwable -> L11
    L9:
        monitor-exit(FirebaseAnalytics.class);     // Catch: Throwable -> L11
    L15:
        return zza;
    }

    @Nullable
    @Keep
    public static zzio getScionFrontendApiImplementation(Context r1, @Nullable Bundle r2) {
        zzee r3 = zzee.zzg(r1, null, null, null, r2);
        if (r3 != null) goto L6;
        return null;
    L6:
        return new zzc(r3);
    }

    static /* bridge */ /* synthetic */ zzee zza(FirebaseAnalytics r0) {
        return r0.zzb;
    }

    @NonNull
    public Task<String> getAppInstanceId() {
        monitor-enter(FirebaseAnalytics.class);     // Catch: RuntimeException -> L14
    L11:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L14
    L5:
        if (this.zzc != null) goto L7;
        this.zzc = new zza(this, 0, 1, 30, TimeUnit.SECONDS, new ArrayBlockingQueue(100));     // Catch: Throwable -> L11
    L7:
        ExecutorService r1 = this.zzc;     // Catch: Throwable -> L11
        monitor-exit(FirebaseAnalytics.class);     // Catch: Throwable -> L11
    L10:
        return Tasks.call(r1, new zzb(this));
    L14:
        e = move-exception;
        this.zzb.zzA(5, "Failed to schedule task for getAppInstanceId", null, null, null);
        return Tasks.forException(e);
    }

    @NonNull
    @Keep
    public String getFirebaseInstanceId() {
        return (String) Tasks.await(FirebaseInstallations.getInstance().getId(), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, TimeUnit.MILLISECONDS);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    L9:
        e = move-exception;
        throw new IllegalStateException(e.getCause());
    L8:
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    public void logEvent(@NonNull @Size String r2, @Nullable Bundle r3) {
        this.zzb.zzx(r2, r3);
    }

    public void resetAnalyticsData() {
        this.zzb.zzC();
    }

    public void setAnalyticsCollectionEnabled(boolean r2) {
        this.zzb.zzK(Boolean.valueOf(r2));
    }

    public void setConsent(@NonNull Map<ConsentType, ConsentStatus> r7) {
        Bundle r0 = new Bundle();
        ConsentStatus r1 = r7.get(ConsentType.AD_STORAGE);
        if (r1 == null) goto L10;
        int r2 = r1.ordinal();
        if (r2 == 0) goto L9;
        if (r2 != 1) goto L10;
        r0.putString("ad_storage", "denied");
        goto L10
    L9:
        r0.putString("ad_storage", "granted");
    L10:
        ConsentStatus r8 = r7.get(ConsentType.ANALYTICS_STORAGE);
        if (r8 == null) goto L18;
        int r9 = r8.ordinal();
        if (r9 == 0) goto L17;
        if (r9 != 1) goto L18;
        r0.putString("analytics_storage", "denied");
        goto L18
    L17:
        r0.putString("analytics_storage", "granted");
    L18:
        this.zzb.zzF(r0);
    }

    @Keep
    @MainThread
    @Deprecated
    public void setCurrentScreen(@NonNull Activity r2, @Nullable @Size String r3, @Nullable @Size String r4) {
        this.zzb.zzG(r2, r3, r4);
    }

    public void setDefaultEventParameters(@Nullable Bundle r2) {
        this.zzb.zzI(r2);
    }

    public void setSessionTimeoutDuration(long r2) {
        this.zzb.zzL(r2);
    }

    public void setUserId(@Nullable String r2) {
        this.zzb.zzM(r2);
    }

    public void setUserProperty(@NonNull @Size String r4, @Nullable @Size String r5) {
        this.zzb.zzN(null, r4, r5, false);
    }
}
