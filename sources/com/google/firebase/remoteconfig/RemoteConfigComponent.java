package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import com.google.firebase.remoteconfig.internal.ConfigGetParameterHandler;
import com.google.firebase.remoteconfig.internal.ConfigMetadataClient;
import com.google.firebase.remoteconfig.internal.ConfigStorageClient;
import com.google.firebase.remoteconfig.internal.Personalization;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class RemoteConfigComponent {
    private static final Clock DEFAULT_CLOCK = null;
    private static final Random DEFAULT_RANDOM = null;

    @Nullable
    private final Provider<AnalyticsConnector> analyticsConnector;
    private final String appId;
    private final Context context;

    @GuardedBy
    private Map<String, String> customHeaders;
    private final ExecutorService executorService;
    private final FirebaseABTesting firebaseAbt;
    private final FirebaseApp firebaseApp;
    private final FirebaseInstallationsApi firebaseInstallations;

    @GuardedBy
    private final Map<String, FirebaseRemoteConfig> frcNamespaceInstances;

    static {
        DEFAULT_CLOCK = DefaultClock.getInstance();
        DEFAULT_RANDOM = new Random();
    }

    RemoteConfigComponent(Context r11, FirebaseApp r12, FirebaseInstallationsApi r13, FirebaseABTesting r14, Provider<AnalyticsConnector> r15) {
        this(r11, com.yy.base.taskexecutor.hook.a.b("\u200bcom.google.firebase.remoteconfig.RemoteConfigComponent", "com.google.firebase.remoteconfig.RemoteConfigComponent#<init>"), r12, r13, r14, r15, true);
    }

    @VisibleForTesting
    protected RemoteConfigComponent(Context r2, ExecutorService r3, FirebaseApp r4, FirebaseInstallationsApi r5, FirebaseABTesting r6, Provider<AnalyticsConnector> r7, boolean r8) {
        this.frcNamespaceInstances = new HashMap();
        this.customHeaders = new HashMap();
        this.context = r2;
        this.executorService = r3;
        this.firebaseApp = r4;
        this.firebaseInstallations = r5;
        this.firebaseAbt = r6;
        this.analyticsConnector = r7;
        this.appId = r4.getOptions().getApplicationId();
        if (r8 == false) goto L6;
        Tasks.call(r3, new m(this));
        return;
    }

    public static /* synthetic */ AnalyticsConnector a() {
        return lambda$getFetchHandler$0();
    }

    private ConfigCacheClient getCacheClient(String r4, String r5) {
        return ConfigCacheClient.getInstance(com.yy.base.taskexecutor.hook.a.b("\u200bcom.google.firebase.remoteconfig.RemoteConfigComponent", "com.google.firebase.remoteconfig.RemoteConfigComponent#getCacheClient"), ConfigStorageClient.getInstance(this.context, String.format("%s_%s_%s_%s.json", new Object[]{"frc", this.appId, r4, r5})));
    }

    private ConfigGetParameterHandler getGetHandler(ConfigCacheClient r3, ConfigCacheClient r4) {
        return new ConfigGetParameterHandler(this.executorService, r3, r4);
    }

    @VisibleForTesting
    static ConfigMetadataClient getMetadataClient(Context r3, String r4, String r5) {
        return new ConfigMetadataClient(r3.getSharedPreferences(String.format("%s_%s_%s_%s", new Object[]{"frc", r4, r5, "settings"}), 0));
    }

    @Nullable
    private static Personalization getPersonalization(FirebaseApp r0, String r1, Provider<AnalyticsConnector> r2) {
        if (isPrimaryApp(r0) == true) goto L5;
        return null;
    L5:
        if (r1.equals("firebase") == true) goto L7;
        return null;
    L7:
        return new Personalization(r2);
    }

    private static boolean isAbtSupported(FirebaseApp r1, String r2) {
        if (r2.equals("firebase") == true) goto L5;
    L7:
        return false;
    L5:
        if (isPrimaryApp(r1) == false) goto L7;
        return true;
    }

    private static boolean isPrimaryApp(FirebaseApp r1) {
        return r1.getName().equals("[DEFAULT]");
    }

    private static /* synthetic */ AnalyticsConnector lambda$getFetchHandler$0() {
        return null;
    }

    @VisibleForTesting
    synchronized FirebaseRemoteConfig get(FirebaseApp r16, String r17, FirebaseInstallationsApi r18, FirebaseABTesting r19, Executor r20, ConfigCacheClient r21, ConfigCacheClient r22, ConfigCacheClient r23, ConfigFetchHandler r24, ConfigGetParameterHandler r25, ConfigMetadataClient r26) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.frcNamespaceInstances.containsKey(r17) == true) goto L11;
        Context r4 = this.context;     // Catch: Throwable -> L14
        if (isAbtSupported(r16, r17) == false) goto L9;
        FirebaseABTesting r7 = r19;
    L10:
        FirebaseRemoteConfig r2 = new FirebaseRemoteConfig(r4, r16, r18, r7, r20, r21, r22, r23, r24, r25, r26);     // Catch: Throwable -> L14
        r2.startLoadingConfigsFromDisk();     // Catch: Throwable -> L14
        this.frcNamespaceInstances.put(r17, r2);     // Catch: Throwable -> L14
        goto L11
    L9:
        r7 = null;
    L11:
        FirebaseRemoteConfig r0 = this.frcNamespaceInstances.get(r17);     // Catch: Throwable -> L14
        monitor-exit(this);
        return r0;
    }

    @KeepForSdk
    @VisibleForTesting
    public synchronized FirebaseRemoteConfig get(String r14) {
        monitor-enter(this);
        ConfigCacheClient r7 = getCacheClient(r14, "fetch");     // Catch: Throwable -> L9
        ConfigCacheClient r8 = getCacheClient(r14, "activate");     // Catch: Throwable -> L9
        ConfigCacheClient r9 = getCacheClient(r14, "defaults");     // Catch: Throwable -> L9
        ConfigMetadataClient r12 = getMetadataClient(this.context, this.appId, r14);     // Catch: Throwable -> L9
        ConfigGetParameterHandler r11 = getGetHandler(r8, r9);     // Catch: Throwable -> L9
        final Personalization r0 = getPersonalization(this.firebaseApp, r14, this.analyticsConnector);     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        r11.addListener(new l(r0));     // Catch: Throwable -> L9
    L6:
        FirebaseRemoteConfig r15 = get(this.firebaseApp, r14, this.firebaseInstallations, this.firebaseAbt, this.executorService, r7, r8, r9, getFetchHandler(r14, r7, r12), r11, r12);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r15;
    L9:
        th = move-exception;
        throw th;
    }

    FirebaseRemoteConfig getDefault() {
        return get("firebase");
    }

    @VisibleForTesting
    synchronized ConfigFetchHandler getFetchHandler(String r12, ConfigCacheClient r13, ConfigMetadataClient r14) {
        monitor-enter(this);
        FirebaseInstallationsApi r1 = this.firebaseInstallations;     // Catch: Throwable -> L10
        if (isPrimaryApp(this.firebaseApp) == false) goto L6;
        Provider<AnalyticsConnector> r0 = this.analyticsConnector;     // Catch: Throwable -> L10
    L7:
        ConfigFetchHandler r10 = new ConfigFetchHandler(r1, r0, this.executorService, DEFAULT_CLOCK, DEFAULT_RANDOM, r13, getFrcBackendApiClient(this.firebaseApp.getOptions().getApiKey(), r12, r14), r14, this.customHeaders);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r10;
    L6:
        r0 = new k();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    ConfigFetchHttpClient getFrcBackendApiClient(String r11, String r12, ConfigMetadataClient r13) {
        String r3 = this.firebaseApp.getOptions().getApplicationId();
        return new ConfigFetchHttpClient(this.context, r3, r11, r12, r13.getFetchTimeoutInSeconds(), r13.getFetchTimeoutInSeconds());
    }

    @VisibleForTesting
    public synchronized void setCustomHeaders(Map<String, String> r1) {
        monitor-enter(this);
        this.customHeaders = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
