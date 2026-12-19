package com.vungle.ads.internal;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ConfigurationError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.util.o;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlinx.serialization.json.m;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ConfigManager {

    @NotNull
    public static final ConfigManager INSTANCE = null;

    @Nullable
    private static com.vungle.ads.internal.model.f config;

    @Nullable
    private static String configExt;

    @Nullable
    private static com.vungle.ads.internal.model.f.e endpoints;

    @NotNull
    private static final kotlinx.serialization.json.a json = null;

    @Nullable
    private static List<com.vungle.ads.internal.model.i> placements;

    static {
        INSTANCE = new ConfigManager();
        json = m.b(null, ConfigManager$json$1.INSTANCE, 1, null);
    }

    private ConfigManager() {
    }

    public static /* synthetic */ void a(Context r0) {
        m82updateConfigSwitchThread$lambda3(r0);
    }

    public static /* synthetic */ void b(Context r0, String r1) {
        m79onConfigExtensionReceived$lambda6$lambda5(r0, r1);
    }

    /* JADX INFO: renamed from: fetchConfig$lambda-0, reason: not valid java name */
    private static final VungleApiClient m75fetchConfig$lambda0(kotlin.j<VungleApiClient> r0) {
        return r0.getValue();
    }

    public static /* synthetic */ void initWithConfig$default(ConfigManager r0, Context r1, com.vungle.ads.internal.model.f r2, boolean r3, String r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        r0.initWithConfig(r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: initWithConfig$lambda-7, reason: not valid java name */
    private static final com.vungle.ads.internal.persistence.b m76initWithConfig$lambda7(kotlin.j<com.vungle.ads.internal.persistence.b> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: initWithConfig$lambda-9, reason: not valid java name */
    private static final com.vungle.ads.internal.omsdk.b m77initWithConfig$lambda9(kotlin.j<com.vungle.ads.internal.omsdk.b> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: onConfigExtensionReceived$lambda-6$lambda-4, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.d m78onConfigExtensionReceived$lambda6$lambda4(kotlin.j<com.vungle.ads.internal.executor.d> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: onConfigExtensionReceived$lambda-6$lambda-5, reason: not valid java name */
    private static final void m79onConfigExtensionReceived$lambda6$lambda5(Context r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        Intrinsics.checkNotNullParameter(r2, "$extString");
        INSTANCE.updateConfigExtension$vungle_ads_release(r1, r2);
    }

    public static /* synthetic */ void updateCachedConfig$default(ConfigManager r0, com.vungle.ads.internal.model.f r1, com.vungle.ads.internal.persistence.b r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.updateCachedConfig(r1, r2, r3);
    }

    /* JADX INFO: renamed from: updateConfigExtension$lambda-1, reason: not valid java name */
    private static final com.vungle.ads.internal.persistence.b m80updateConfigExtension$lambda1(kotlin.j<com.vungle.ads.internal.persistence.b> r0) {
        return r0.getValue();
    }

    private final void updateConfigSwitchThread(final Context r3) {
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        m81updateConfigSwitchThread$lambda2(k.a(LazyThreadSafetyMode.SYNCHRONIZED, new ConfigManager$updateConfigSwitchThread$$inlined$inject$1(r3))).getBackgroundExecutor().execute(new b(r3));
    }

    /* JADX INFO: renamed from: updateConfigSwitchThread$lambda-2, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.d m81updateConfigSwitchThread$lambda2(kotlin.j<com.vungle.ads.internal.executor.d> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: updateConfigSwitchThread$lambda-3, reason: not valid java name */
    private static final void m82updateConfigSwitchThread$lambda3(Context r8) {
        Intrinsics.checkNotNullParameter(r8, "$context");
        ConfigManager r1 = INSTANCE;
        com.vungle.ads.internal.model.f r3 = r1.fetchConfig$vungle_ads_release(r8);
        if (r3 == null) goto L5;
        initWithConfig$default(r1, r8, r3, false, null, 8, null);
        return;
    L5:
        new ConfigurationError().logErrorNoReturnValue$vungle_ads_release();
    }

    public static /* synthetic */ boolean validateEndpoints$vungle_ads_release$default(ConfigManager r0, com.vungle.ads.internal.model.f.e r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = endpoints;
    L6:
        return r0.validateEndpoints$vungle_ads_release(r1);
    }

    @Nullable
    public final com.vungle.ads.internal.model.f fetchConfig$vungle_ads_release(@NotNull final Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.f> r6 = m75fetchConfig$lambda0(k.a(LazyThreadSafetyMode.SYNCHRONIZED, new ConfigManager$fetchConfig$$inlined$inject$1(r5))).config();     // Catch: Throwable -> L23
        if (r6 == null) goto L6;
        com.vungle.ads.internal.network.d<com.vungle.ads.internal.model.f> r7 = r6.execute();     // Catch: Throwable -> L23
    L7:
        if (r7 != null) goto L9;
    L22:
        return null;
    L9:
        if (r7.isSuccessful() == false) goto L22;
        com.vungle.ads.internal.model.f r8 = r7.body();     // Catch: Throwable -> L23
        if (r8 != null) goto L15;
        return null;
    L15:
        if (r8.getEndpoints() == null) goto L22;
        if (validateEndpoints$vungle_ads_release(r8.getEndpoints()) == false) goto L22;
        if (r8.getPlacements() == null) goto L22;
        return r8;
    L6:
        r7 = null;
    L23:
        th = move-exception;
        o.Companion.e("ConfigManager", "Error while fetching config: " + th.getMessage());
        return null;
    }

    public final boolean fpdEnabled() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L7;
        Boolean r1 = r0.getFpdEnabled();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return true;
    }

    @Nullable
    public final String getAdsEndpoint() {
        com.vungle.ads.internal.model.f.e r0 = endpoints;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getAdsEndpoint();
    }

    @Nullable
    public final com.vungle.ads.internal.model.f getCachedConfig(@NotNull com.vungle.ads.internal.persistence.b r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "filePreferences");
        Intrinsics.checkNotNullParameter(r8, "appId");
        String r2 = r7.getString("config_app_id");     // Catch: Exception -> L31
        if (r2 != null) goto L6;
    L9:
        boolean r4 = true;
    L10:
        if (r4 == false) goto L12;
    L29:
        o.Companion.w("ConfigManager", "app id mismatch, re-config");     // Catch: Exception -> L31
        return null;
    L12:
        if (kotlin.text.h.z(r2, r8, true) == false) goto L29;
        String r9 = r7.getString("config_response");     // Catch: Exception -> L31
        if (r9 == null) goto L28;
        long r3 = r7.getLong("config_update_time", 0);     // Catch: Exception -> L31
        kotlinx.serialization.json.a r10 = json;     // Catch: Exception -> L31
        kotlinx.serialization.c<Object> r5 = kotlinx.serialization.h.b(r10.a(), z.m(com.vungle.ads.internal.model.f.class));     // Catch: Exception -> L31
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L31
        com.vungle.ads.internal.model.f r11 = (com.vungle.ads.internal.model.f) r10.d(r5, r9);     // Catch: Exception -> L31
        com.vungle.ads.internal.model.f.d r12 = r11.getConfigSettings();     // Catch: Exception -> L31
        if (r12 == null) goto L21;
        Long r13 = r12.getRefreshTime();     // Catch: Exception -> L31
        if (r13 == null) goto L21;
        long r6 = r13.longValue();     // Catch: Exception -> L31
    L23:
        if ((r6 + r3) >= System.currentTimeMillis()) goto L26;
        o.Companion.w("ConfigManager", "cache config expired. re-config");     // Catch: Exception -> L31
        return null;
    L26:
        o.Companion.w("ConfigManager", "use cache config.");     // Catch: Exception -> L31
        return r11;
    L21:
        r6 = -1;
        goto L23
    L28:
        return null;
    L6:
        if (r2.length() == 0) goto L9;
        r4 = false;
    L31:
        e = move-exception;
        o.Companion.e("ConfigManager", "Error while parsing cached config: " + e.getMessage());
        return null;
    }

    public final int getCleverCacheDiskPercentage() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L9;
        com.vungle.ads.internal.model.f.b r1 = r0.getCleverCache();
        if (r1 == null) goto L9;
        Integer r2 = r1.getDiskPercentage();
        if (r2 == null) goto L9;
        return r2.intValue();
    L9:
        return 3;
    }

    public final long getCleverCacheDiskSize() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L10;
        com.vungle.ads.internal.model.f.b r1 = r0.getCleverCache();
        if (r1 == null) goto L12;
        Long r2 = r1.getDiskSize();
        if (r2 == null) goto L13;
        long r3 = r2.longValue();
        long r4 = Segment.SHARE_MINIMUM;
        return (r3 * r4) * r4;
    L13:
        return 1048576000;
    L12:
        return 1048576000;
    L10:
        return 1048576000;
    }

    @NotNull
    public final String getConfigExtension() {
        String r0 = configExt;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Nullable
    public final String getErrorLoggingEndpoint() {
        com.vungle.ads.internal.model.f.e r0 = endpoints;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getErrorLogsEndpoint();
    }

    @Nullable
    public final String getGDPRButtonAccept() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L9;
        com.vungle.ads.internal.model.f.h r1 = r0.getUserPrivacy();
        if (r1 == null) goto L9;
        com.vungle.ads.internal.model.f.C0693f r2 = r1.getGdpr();
        if (r2 == null) goto L9;
        return r2.getButtonAccept();
    L9:
        return null;
    }

    @Nullable
    public final String getGDPRButtonDeny() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L9;
        com.vungle.ads.internal.model.f.h r1 = r0.getUserPrivacy();
        if (r1 == null) goto L9;
        com.vungle.ads.internal.model.f.C0693f r2 = r1.getGdpr();
        if (r2 == null) goto L9;
        return r2.getButtonDeny();
    L9:
        return null;
    }

    @Nullable
    public final String getGDPRConsentMessage() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L9;
        com.vungle.ads.internal.model.f.h r1 = r0.getUserPrivacy();
        if (r1 == null) goto L9;
        com.vungle.ads.internal.model.f.C0693f r2 = r1.getGdpr();
        if (r2 == null) goto L9;
        return r2.getConsentMessage();
    L9:
        return null;
    }

    @NotNull
    public final String getGDPRConsentMessageVersion() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L10;
        com.vungle.ads.internal.model.f.h r1 = r0.getUserPrivacy();
        if (r1 == null) goto L10;
        com.vungle.ads.internal.model.f.C0693f r2 = r1.getGdpr();
        if (r2 == null) goto L10;
        String r3 = r2.getConsentMessageVersion();
        if (r3 == null) goto L10;
        return r3;
    L10:
        return "";
    }

    @Nullable
    public final String getGDPRConsentTitle() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L9;
        com.vungle.ads.internal.model.f.h r1 = r0.getUserPrivacy();
        if (r1 == null) goto L9;
        com.vungle.ads.internal.model.f.C0693f r2 = r1.getGdpr();
        if (r2 == null) goto L9;
        return r2.getConsentTitle();
    L9:
        return null;
    }

    public final boolean getGDPRIsCountryDataProtected() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L11;
        com.vungle.ads.internal.model.f.h r1 = r0.getUserPrivacy();
        if (r1 == null) goto L11;
        com.vungle.ads.internal.model.f.C0693f r2 = r1.getGdpr();
        if (r2 == null) goto L11;
        Boolean r3 = r2.isCountryDataProtected();
        if (r3 == null) goto L11;
        return r3.booleanValue();
    L11:
        return false;
    }

    public final int getLogLevel() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L10;
        com.vungle.ads.internal.model.f.g r1 = r0.getLogMetricsSettings();
        if (r1 == null) goto L10;
        Integer r2 = r1.getErrorLogLevel();
        if (r2 == null) goto L10;
        return r2.intValue();
    L10:
        return AnalyticsClient.LogLevel.ERROR_LOG_LEVEL_ERROR.getLevel();
    }

    public final boolean getMetricsEnabled() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L9;
        com.vungle.ads.internal.model.f.g r1 = r0.getLogMetricsSettings();
        if (r1 == null) goto L9;
        Boolean r2 = r1.getMetricsEnabled();
        if (r2 == null) goto L9;
        return r2.booleanValue();
    L9:
        return false;
    }

    @Nullable
    public final String getMetricsEndpoint() {
        com.vungle.ads.internal.model.f.e r0 = endpoints;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getMetricsEndpoint();
    }

    @Nullable
    public final String getMraidEndpoint() {
        com.vungle.ads.internal.model.f.e r0 = endpoints;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getMraidEndpoint();
    }

    @NotNull
    public final String getMraidJsVersion() {
        String r0 = getMraidEndpoint();
        if (r0 == null) goto L6;
        String r1 = "mraid_" + Uri.parse(r0).getLastPathSegment();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "mraid_1";
    }

    @Nullable
    public final com.vungle.ads.internal.model.i getPlacement(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "id");
        List<com.vungle.ads.internal.model.i> r0 = placements;
        Object r1 = null;
        if (r0 == null) goto L15;
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L11;
        Object r3 = r2.next();
        if (Intrinsics.c(((com.vungle.ads.internal.model.i) r3).getReferenceId(), r5) == false) goto L6;
        r1 = r3;
    L11:
        return (com.vungle.ads.internal.model.i) r1;
    L15:
        return null;
    }

    @Nullable
    public final String getRiEndpoint() {
        com.vungle.ads.internal.model.f.e r0 = endpoints;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getRiEndpoint();
    }

    public final long getSessionTimeout() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L7;
        Integer r1 = r0.getSessionTimeout();
        if (r1 == null) goto L7;
        int r2 = r1.intValue();
    L9:
        return ((long) r2) * 1000;
    L7:
        r2 = 900;
        goto L9
    }

    public final long getSignalsSessionTimeout() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L7;
        Integer r1 = r0.getSignalSessionTimeout();
        if (r1 == null) goto L7;
        int r2 = r1.intValue();
    L9:
        return ((long) r2) * 1000;
    L7:
        r2 = 1800;
        goto L9
    }

    public final void initWithConfig(@NotNull final Context r3, @NotNull com.vungle.ads.internal.model.f r4, boolean r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "config");
        config = r4;
        endpoints = r4.getEndpoints();
        placements = r4.getPlacements();
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        LazyThreadSafetyMode r1 = LazyThreadSafetyMode.SYNCHRONIZED;
        kotlin.j r2 = k.a(r1, new ConfigManager$initWithConfig$$inlined$inject$1(r3));
        if (r5 == true) goto L5;
        updateCachedConfig(r4, m76initWithConfig$lambda7(r2), r6);
    L5:
        String r7 = r4.getConfigExtension();
        if (r7 == null) goto L9;
        INSTANCE.updateConfigExtension$vungle_ads_release(r3, r7);
    L9:
        if (omEnabled() == false) goto L11;
        m77initWithConfig$lambda9(k.a(r1, new ConfigManager$initWithConfig$$inlined$inject$2(r3))).init();
    L11:
        com.vungle.ads.internal.privacy.a.INSTANCE.updateDisableAdId(shouldDisableAdId());
    }

    public final boolean isCacheableAssetsRequired() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L7;
        Boolean r1 = r0.isCacheableAssetsRequired();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return false;
    }

    public final boolean isCleverCacheEnabled() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L9;
        com.vungle.ads.internal.model.f.b r1 = r0.getCleverCache();
        if (r1 == null) goto L9;
        Boolean r2 = r1.getEnabled();
        if (r2 == null) goto L9;
        return r2.booleanValue();
    L9:
        return false;
    }

    public final boolean isReportIncentivizedEnabled() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L7;
        Boolean r1 = r0.isReportIncentivizedEnabled();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return false;
    }

    public final boolean omEnabled() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L9;
        com.vungle.ads.internal.model.f.i r1 = r0.getViewAbility();
        if (r1 == null) goto L9;
        Boolean r2 = r1.getOm();
        if (r2 == null) goto L9;
        return r2.booleanValue();
    L9:
        return false;
    }

    public final void onConfigExtensionReceived$vungle_ads_release(@NotNull final Context r4, @NotNull com.vungle.ads.internal.model.e r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "ext");
        final String r0 = r5.getConfigExt();
        if (r0 == null) goto L6;
        ServiceLocator.Companion r1 = ServiceLocator.Companion;
        m78onConfigExtensionReceived$lambda6$lambda4(k.a(LazyThreadSafetyMode.SYNCHRONIZED, new ConfigManager$onConfigExtensionReceived$lambda6$$inlined$inject$1(r4))).getBackgroundExecutor().execute(new c(r4, r0));
    L6:
        if (Intrinsics.c(r5.getNeedRefresh(), Boolean.TRUE) == false) goto L9;
        updateConfigSwitchThread(r4);
        return;
    }

    @Nullable
    public final List<com.vungle.ads.internal.model.i> placements() {
        return placements;
    }

    public final boolean rtaDebuggingEnabled() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L7;
        Boolean r1 = r0.getRtaDebugging();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return false;
    }

    public final boolean shouldDisableAdId() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L7;
        Boolean r1 = r0.getDisableAdId();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return true;
    }

    public final boolean signalsDisabled() {
        com.vungle.ads.internal.model.f r0 = config;
        if (r0 == null) goto L7;
        Boolean r1 = r0.getSignalsDisabled();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return false;
    }

    public final void updateCachedConfig(@NotNull com.vungle.ads.internal.model.f r4, @NotNull com.vungle.ads.internal.persistence.b r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "config");
        Intrinsics.checkNotNullParameter(r5, "filePreferences");
        if (r6 != null) goto L11;
    L7:
        r5.put("config_update_time", System.currentTimeMillis());     // Catch: Exception -> L5
        kotlinx.serialization.json.a r0 = json;     // Catch: Exception -> L5
        kotlinx.serialization.c<Object> r1 = kotlinx.serialization.h.b(r0.a(), z.m(com.vungle.ads.internal.model.f.class));     // Catch: Exception -> L5
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L5
        r5.put("config_response", r0.c(r1, r4));     // Catch: Exception -> L5
        r5.apply();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        o.Companion.e("ConfigManager", "Exception: " + e.getMessage() + " for updating cached config");
        return;
    L11:
        r5.put("config_app_id", r6);     // Catch: Exception -> L5
        goto L7
    }

    @VisibleForTesting
    public final void updateConfigExtension$vungle_ads_release(@NotNull final Context r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "ext");
        configExt = r4;
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        m80updateConfigExtension$lambda1(k.a(LazyThreadSafetyMode.SYNCHRONIZED, new ConfigManager$updateConfigExtension$$inlined$inject$1(r3))).put("config_extension", r4).apply();
    }

    @VisibleForTesting
    public final boolean validateEndpoints$vungle_ads_release(@Nullable com.vungle.ads.internal.model.f.e r14) {
        String r0 = null;
        if (r14 == null) goto L5;
        String r1 = r14.getAdsEndpoint();
    L6:
        boolean r2 = true;
        if (r1 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == false) goto L15;
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 122, "The ads endpoint was not provided in the config.", null, null, null, 28, null);
        boolean r4 = false;
    L16:
        if (r14 == null) goto L18;
        String r5 = r14.getRiEndpoint();
    L19:
        if (r5 != null) goto L21;
    L24:
        boolean r6 = true;
    L25:
        if (r6 == false) goto L27;
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 123, "The ri endpoint was not provided in the config.", null, null, null, 28, null);
    L27:
        if (r14 == null) goto L29;
        String r7 = r14.getMraidEndpoint();
    L30:
        if (r7 != null) goto L32;
    L35:
        boolean r8 = true;
    L36:
        if (r8 == false) goto L38;
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 130, "The mraid endpoint was not provided in the config.", null, null, null, 28, null);
        r4 = false;
    L38:
        if (r14 == null) goto L40;
        String r9 = r14.getMetricsEndpoint();
    L41:
        if (r9 != null) goto L43;
    L46:
        boolean r10 = true;
    L47:
        if (r10 == false) goto L49;
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 125, "The metrics endpoint was not provided in the config.", null, null, null, 28, null);
    L49:
        if (r14 == null) goto L51;
        r0 = r14.getErrorLogsEndpoint();
    L51:
        if (r0 != null) goto L53;
    L56:
        if (r2 == false) goto L58;
        o.Companion.e("ConfigManager", "The error logging endpoint was not provided in the config.");
    L58:
        return r4;
    L53:
        if (r0.length() == 0) goto L56;
        r2 = false;
        goto L56
    L43:
        if (r9.length() == 0) goto L46;
        r10 = false;
        goto L47
    L40:
        r9 = null;
        goto L41
    L32:
        if (r7.length() == 0) goto L35;
        r8 = false;
        goto L36
    L29:
        r7 = null;
        goto L30
    L21:
        if (r5.length() == 0) goto L24;
        r6 = false;
        goto L25
    L18:
        r5 = null;
        goto L19
    L15:
        r4 = true;
        goto L16
    L9:
        if (r1.length() == 0) goto L12;
        r3 = false;
        goto L13
    L5:
        r1 = null;
        goto L6
    }
}
