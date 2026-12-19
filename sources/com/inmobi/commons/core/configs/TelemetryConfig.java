package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.inmobi.commons.utils.json.Constructor;
import com.inmobi.media.d7;
import com.inmobi.media.e5;
import com.inmobi.media.ga;
import com.inmobi.media.h4;
import com.inmobi.media.kc;
import com.inmobi.media.m6;
import com.inmobi.media.p4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class TelemetryConfig extends Config {

    @NotNull
    public static final a Companion = null;
    public static final long DEFAULT_DEEPLINK_FALLBACK_INTERVAL = 1000;
    public static final boolean DEFAULT_DISABLE_GENERAL_EVENTS = false;
    public static final long DEFAULT_EVENT_TTL_SEC = 604800;
    public static final long DEFAULT_INGESTION_LATENCY_SEC = 86400;
    public static final boolean DEFAULT_IS_ENABLED = true;
    public static final boolean DEFAULT_LOG_ENABLED = false;
    public static final long DEFAULT_LOG_EXPIRY = 86400;

    @NotNull
    private static final String DEFAULT_LOG_LEVEL = null;
    public static final int DEFAULT_LOG_MAX_RETRIES = 3;
    public static final long DEFAULT_LOG_RETRY_INTERVAL = 5000;
    public static final double DEFAULT_LOG_SAMPLING_FACTOR = 0.0d;

    @NotNull
    public static final String DEFAULT_LOG_URL = "https://log-activity.templates.inmobi.com/api/v1/ingest";
    public static final int DEFAULT_MAX_BATCH_SIZE = 20;
    public static final int DEFAULT_MAX_ENTRIES = 20;
    public static final int DEFAULT_MAX_EVENTS_TO_PERSIST = 1000;
    public static final int DEFAULT_MAX_RETRIES = 1;
    public static final int DEFAULT_MAX_TEMPLATE_EVENTS = 50;
    public static final int DEFAULT_MIN_BATCH_SIZE = 5;
    public static final long DEFAULT_PROCESSING_INTERVAL_SEC = 30;
    public static final long DEFAULT_REDIRECTION_INTERVAL = 1000;
    public static final long DEFAULT_RETRY_INTERVAL_SEC = 60;
    public static final double DEFAULT_SAMPLING_FACTOR = 0.0d;

    @NotNull
    public static final String DEFAULT_URL = "https://telemetry.sdk.inmobi.com/metrics";

    @e5
    private final String TAG;

    @NotNull
    private AssetReportingConfig assetReporting;

    @NotNull
    private Base base;
    private boolean disableAllGeneralEvents;
    private long eventTTL;

    @NotNull
    private LoggingConfig loggingConfig;

    @NotNull
    private LandingPageConfig lpConfig;
    private int maxEventsToPersist;
    private int maxRetryCount;
    private int maxTemplateEvents;

    @NotNull
    private ga networkType;

    @NotNull
    private List<String> priorityEvents;
    private long processingInterval;
    private double samplingFactor;
    private boolean sendCrashEvents;

    @NotNull
    private String telemetryUrl;
    private long txLatency;

    @Keep
    @Metadata
    public static final class AdTypeLoggingConfig {

        @NotNull
        private PlacementTypeLoggingConfig ab;

        @NotNull
        private PlacementTypeLoggingConfig nonAb;

        public AdTypeLoggingConfig() {
            this.ab = new PlacementTypeLoggingConfig();
            this.nonAb = new PlacementTypeLoggingConfig();
        }

        @NotNull
        public final PlacementTypeLoggingConfig getAb() {
            return this.ab;
        }

        @NotNull
        public final PlacementTypeLoggingConfig getNonAb() {
            return this.nonAb;
        }
    }

    @Keep
    @Metadata
    public static final class AssetReportingConfig {
        private boolean gif;
        private boolean image;
        private boolean video;

        public AssetReportingConfig() {
        }

        public final boolean getGif() {
            return this.gif;
        }

        public final boolean getImage() {
            return this.image;
        }

        public final boolean getVideo() {
            return this.video;
        }

        public final boolean isGifEnabled() {
            return this.gif;
        }

        public final boolean isImageEnabled() {
            return this.image;
        }

        public final boolean isVideoEnabled() {
            return this.video;
        }

        public final void setGif(boolean r1) {
            this.gif = r1;
        }

        public final void setImage(boolean r1) {
            this.image = r1;
        }

        public final void setVideo(boolean r1) {
            this.video = r1;
        }
    }

    @Keep
    @Metadata
    public static final class Base {
        private boolean enabled;

        public Base() {
            this.enabled = true;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }
    }

    @Keep
    @Metadata
    public static final class LandingPageConfig {
        private long ebDeeplinkFallbackInterval;
        private long ebRedirectionInterval;

        public LandingPageConfig() {
            this.ebRedirectionInterval = 1000;
            this.ebDeeplinkFallbackInterval = 1000;
        }

        public final long getEbDeeplinkFallbackInterval() {
            return this.ebDeeplinkFallbackInterval;
        }

        public final long getEbRedirectionInterval() {
            return this.ebRedirectionInterval;
        }

        public final void setEbDeeplinkFallbackInterval(long r1) {
            this.ebDeeplinkFallbackInterval = r1;
        }

        public final void setEbRedirectionInterval(long r1) {
            this.ebRedirectionInterval = r1;
        }
    }

    @Keep
    @Metadata
    public static final class LoggingConfig {

        @NotNull
        private AdTypeLoggingConfig audio;

        @NotNull
        private AdTypeLoggingConfig banner;
        private boolean enabled;
        private long expiry;

        @NotNull
        private PlacementTypeLoggingConfig getToken;

        @NotNull
        private AdTypeLoggingConfig int_html;

        @NotNull
        private AdTypeLoggingConfig int_native;

        @NotNull
        private String loggingUrl;
        private int maxNoOfEntries;
        private int maxRetries;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        @NotNull
        private AdTypeLoggingConfig f1native;
        private long retryInterval;

        public LoggingConfig() {
            this.loggingUrl = TelemetryConfig.DEFAULT_LOG_URL;
            this.maxNoOfEntries = 20;
            this.expiry = 86400;
            this.maxRetries = 3;
            this.retryInterval = 5000;
            this.banner = new AdTypeLoggingConfig();
            this.audio = new AdTypeLoggingConfig();
            this.int_html = new AdTypeLoggingConfig();
            this.int_native = new AdTypeLoggingConfig();
            this.f1native = new AdTypeLoggingConfig();
            this.getToken = new PlacementTypeLoggingConfig();
        }

        @NotNull
        public final AdTypeLoggingConfig getAudio() {
            return this.audio;
        }

        @NotNull
        public final AdTypeLoggingConfig getBanner() {
            return this.banner;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getExpiry() {
            return this.expiry;
        }

        @NotNull
        public final PlacementTypeLoggingConfig getGetToken() {
            return this.getToken;
        }

        @NotNull
        public final AdTypeLoggingConfig getInt_html() {
            return this.int_html;
        }

        @NotNull
        public final AdTypeLoggingConfig getInt_native() {
            return this.int_native;
        }

        @NotNull
        public final String getLoggingUrl() {
            return this.loggingUrl;
        }

        public final int getMaxNoOfEntries() {
            return this.maxNoOfEntries;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        @NotNull
        public final AdTypeLoggingConfig getNative() {
            return this.f1native;
        }

        public final long getRetryInterval() {
            return this.retryInterval;
        }
    }

    @Keep
    @Metadata
    public static final class PlacementTypeLoggingConfig {

        @NotNull
        private String logLevel;
        private double samplePercent;

        public PlacementTypeLoggingConfig() {
            this.logLevel = TelemetryConfig.Companion.b();
        }

        @NotNull
        public final String getLogLevel() {
            return this.logLevel;
        }

        public final double getSamplePercent() {
            return this.samplePercent;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.inmobi.commons.core.configs.TelemetryConfig$a$a, reason: collision with other inner class name */
        public static final class C0560a implements Constructor<List<? extends String>> {
            public C0560a() {
            }

            @Override // com.inmobi.commons.utils.json.Constructor
            public List<? extends String> construct() {
                return new ArrayList();
            }
        }

        public a() {
        }

        public static final List a(a r41) {
            r41.getClass();
            return r.r(new String[]{"ServerFill", "ServerNoFill", "ServerError", "AdLoadFailed", "AdLoadSuccessful", "BlockAutoRedirection", "AssetDownloaded", "CrashEventOccurred", "InvalidConfig", "ConfigFetched", "SdkInitialized", "AdGetSignalsFailed", "AdGetSignalsSucceeded", "AdShowFailed", "AdLoadCalled", "AdLoadDroppedAtSDK", "AdShowCalled", "AdShowSuccessful", "AdGetSignalsCalled", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "MUTTSuccess", "ParseSuccess", "WebViewLoadCalled", "PageStarted", "WebViewLoadFinished", "FireAdReady", "FireAdFailed", "TemplateEventDropped", "NetworkLoadLimitExceeded", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "landingsCompleteSuccess", "landingsCompleteFailed", "userclickClose", "userclickReload"});
        }

        @NotNull
        public final m6<TelemetryConfig> a() {
            return new m6().a(new kc("priorityEvents", TelemetryConfig.class), new d7(new C0560a(), String.class));
        }

        @NotNull
        public final String b() {
            return TelemetryConfig.access$getDEFAULT_LOG_LEVEL$cp();
        }
    }

    static {
        Companion = new a();
        DEFAULT_LOG_LEVEL = "ERROR";
    }

    public TelemetryConfig(@Nullable String r3) {
        super(r3);
        this.telemetryUrl = DEFAULT_URL;
        this.TAG = "TelemetryConfig";
        this.processingInterval = 30;
        this.maxRetryCount = 1;
        this.maxEventsToPersist = 1000;
        this.eventTTL = DEFAULT_EVENT_TTL_SEC;
        this.maxTemplateEvents = 50;
        this.txLatency = 86400;
        this.priorityEvents = a.a(Companion);
        this.base = new Base();
        this.networkType = new ga();
        this.loggingConfig = new LoggingConfig();
        this.lpConfig = new LandingPageConfig();
        setDefaultNetworkConfig();
        this.assetReporting = getDefaultAssetReportingConfig();
    }

    public static final /* synthetic */ String access$getDEFAULT_LOG_LEVEL$cp() {
        return DEFAULT_LOG_LEVEL;
    }

    private final AssetReportingConfig getDefaultAssetReportingConfig() {
        AssetReportingConfig r0 = new AssetReportingConfig();
        r0.setVideo(true);
        r0.setImage(false);
        r0.setGif(false);
        return r0;
    }

    private final void setDefaultNetworkConfig() {
        ga r0 = this.networkType;
        ga.a r1 = new ga.a();
        r1.a(60);
        r1.c(5);
        r1.b(20);
        Unit r6 = Unit.a;
        r0.getClass();
        Intrinsics.checkNotNullParameter(r1, "<set-?>");
        r0.wifi = r1;
        ga r2 = this.networkType;
        ga.a r3 = new ga.a();
        r3.a(60);
        r3.c(5);
        r3.b(20);
        r2.getClass();
        Intrinsics.checkNotNullParameter(r3, "<set-?>");
        r2.others = r3;
    }

    @NotNull
    public final AssetReportingConfig getAssetConfig() {
        return this.assetReporting;
    }

    public final boolean getEnabled() {
        return this.base.getEnabled();
    }

    @NotNull
    public final h4 getEventConfig() {
        return new h4(this.maxRetryCount, this.eventTTL, this.processingInterval, this.txLatency, getWifiConfig().b(), getWifiConfig().a(), getMobileConfig().b(), getMobileConfig().a(), getWifiConfig().c(), getMobileConfig().c());
    }

    @NotNull
    public final LoggingConfig getLoggingConfig() {
        return this.loggingConfig;
    }

    @NotNull
    public final LandingPageConfig getLpConfig() {
        return this.lpConfig;
    }

    public final int getMaxEventsToPersist() {
        return this.maxEventsToPersist;
    }

    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public final int getMaxTemplateEvents() {
        return this.maxTemplateEvents;
    }

    @NotNull
    public final ga.a getMobileConfig() {
        return this.networkType.a();
    }

    @NotNull
    public final List<String> getPriorityEventsList() {
        return this.priorityEvents;
    }

    public final double getSamplingFactor() {
        return this.samplingFactor;
    }

    @NotNull
    public final String getTelemetryUrl() {
        return this.telemetryUrl;
    }

    @Override // com.inmobi.commons.core.configs.Config
    @NotNull
    public String getType() {
        return "telemetry";
    }

    @NotNull
    public final String getUrl() {
        return this.telemetryUrl;
    }

    @NotNull
    public final ga.a getWifiConfig() {
        return this.networkType.b();
    }

    public final boolean isGeneralEventsDisabled() {
        return this.disableAllGeneralEvents;
    }

    @VisibleForTesting
    public final boolean isSameAs(@NotNull TelemetryConfig r8) {
        Intrinsics.checkNotNullParameter(r8, "config");
        if (getAccountId$media_release() != null) goto L7;
        if (r8.getAccountId$media_release() != null) goto L7;
    L10:
        boolean r0 = true;
    L12:
        List<String> r3 = getPriorityEventsList();
        Iterator<T> r4 = r8.getPriorityEventsList().iterator();
    L14:
        if (r4.hasNext() == false) goto L18;
        if (r3.contains((String) r4.next()) == true) goto L14;
        return false;
    L18:
        if (r0 == true) goto L20;
    L39:
        return false;
    L20:
        if (Intrinsics.c(r8.telemetryUrl, this.telemetryUrl) == false) goto L39;
        if (r8.samplingFactor != this.samplingFactor) goto L24;
        boolean r1 = true;
    L25:
        if (r1 == false) goto L39;
        if (r8.eventTTL != this.eventTTL) goto L39;
        if (r8.maxEventsToPersist != this.maxEventsToPersist) goto L39;
        if (r8.maxRetryCount != this.maxRetryCount) goto L39;
        if (r8.getAssetConfig().isImageEnabled() != getAssetConfig().isImageEnabled()) goto L39;
        if (r8.getAssetConfig().isGifEnabled() != getAssetConfig().isGifEnabled()) goto L39;
        if (r8.getAssetConfig().isVideoEnabled() != getAssetConfig().isVideoEnabled()) goto L39;
        return true;
    L24:
        r1 = false;
    L7:
        if (getAccountId$media_release() != null) goto L9;
    L11:
        r0 = false;
        goto L12
    L9:
        if (h.A(getAccountId$media_release(), r8.getAccountId$media_release(), false, 2, null) == false) goto L11;
        goto L10
    }

    @Override // com.inmobi.commons.core.configs.Config
    public boolean isValid() {
        if (p4.a(this.telemetryUrl) == false) goto L5;
        return false;
    L5:
        long r2 = this.txLatency;
        if (r2 >= this.processingInterval) goto L8;
        return false;
    L8:
        if (r2 > this.eventTTL) goto L39;
        ga r0 = this.networkType;
        int r3 = this.maxEventsToPersist;
        if (r0.b().a(r3) == true) goto L13;
    L15:
        boolean r1 = false;
    L16:
        if (r1 == true) goto L19;
        return false;
    L19:
        if (this.processingInterval > 0) goto L21;
        return false;
    L21:
        if (this.maxRetryCount >= 0) goto L23;
        return false;
    L23:
        if (this.txLatency > 0) goto L25;
        return false;
    L25:
        if (this.eventTTL > 0) goto L27;
        return false;
    L27:
        if (this.maxEventsToPersist > 0) goto L29;
        return false;
    L29:
        if (this.samplingFactor < 0.0d) goto L38;
        return true;
    L38:
        return false;
    L13:
        if (r0.a().a(r3) == false) goto L15;
        r1 = true;
        goto L16
    L39:
        return false;
    }

    public final void setTelemetryUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.telemetryUrl = r2;
    }

    public final boolean shouldSendCrashEvents() {
        return this.sendCrashEvents;
    }

    @Override // com.inmobi.commons.core.configs.Config
    @NotNull
    public JSONObject toJson() {
        JSONObject r0 = Companion.a().a(this);
        if (r0 != null) goto L6;
        Intrinsics.checkNotNullExpressionValue(this.TAG, "TAG");
        return new JSONObject();
    L6:
        return r0;
    }
}
