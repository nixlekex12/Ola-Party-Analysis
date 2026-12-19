package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import com.inmobi.media.e5;
import com.inmobi.media.ga;
import com.inmobi.media.h4;
import com.inmobi.media.m6;
import com.inmobi.media.p4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class CrashConfig extends Config {

    @NotNull
    public static final a Companion = null;
    public static final long DEFAULT_ANR_WATCHDOG_INTERVAL = 4500;
    public static final long DEFAULT_APP_EXIT_REASON_WAIT_INTERVAL = 1000;
    public static final double DEFAULT_APP_EXIT_SAMPLING_PERCENT = 0.0d;
    public static final boolean DEFAULT_CATCH_ENABLED = false;
    public static final double DEFAULT_CATCH_SAMPLING_PERCENT = 0.0d;
    public static final boolean DEFAULT_CRASH_ENABLED = true;
    public static final double DEFAULT_CRASH_SAMPLING_PERCENT = 1.0d;
    public static final long DEFAULT_EVENT_TTL_SEC = 259200;
    public static final long DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL = 30000;
    public static final long DEFAULT_INGESTION_LATENCY_SEC = 86400;
    public static final int DEFAULT_MAX_BATCH_SIZE = 2;
    public static final int DEFAULT_MAX_EVENTS_TO_PERSIST = 50;
    public static final int DEFAULT_MAX_NO_OF_LINES = 200;
    public static final int DEFAULT_MAX_RETRIES = 3;
    public static final int DEFAULT_MIN_BATCH_SIZE = 1;
    public static final long DEFAULT_PROCESSING_INTERVAL_SEC = 60;
    public static final long DEFAULT_RETRY_INTERVAL_SEC = 10;

    @NotNull
    public static final String DEFAULT_URL = "https://crash-metrics.sdk.inmobi.com/trace";
    public static final double DEFAULT_WATCHDOG_SAMPLING_PERCENT = 0.0d;

    @e5
    private final String TAG;

    @NotNull
    private ANRConfig anr;

    @NotNull
    private CatchConfig catchConfig;
    private boolean catchEnabled;

    @NotNull
    private CrashIncidentConfig crashConfig;
    private boolean crashEnabled;
    private long eventTTL;
    private int maxEventsToPersist;
    private int maxRetryCount;

    @NotNull
    private ga networkType;
    private long processingInterval;
    private long txLatency;

    @NotNull
    private String url;

    @Keep
    @Metadata
    public static final class ANRConfig {

        @NotNull
        private AppExitReasonConfig appExitReason;

        @NotNull
        private WatchDogConfig watchdog;

        public ANRConfig() {
            this.appExitReason = new AppExitReasonConfig();
            this.watchdog = new WatchDogConfig();
        }

        @NotNull
        public final AppExitReasonConfig getAppExitReason() {
            return this.appExitReason;
        }

        @NotNull
        public final WatchDogConfig getWatchdog() {
            return this.watchdog;
        }
    }

    @Keep
    @Metadata
    public static final class AppExitReasonConfig {
        private boolean enabled;
        private long incidentWaitInterval;
        private long incompleteLogThresholdTime;
        private int maxNumberOfLines;
        private boolean reportToLogs;
        private double samplingPercent;
        private boolean useForReporting;

        public AppExitReasonConfig() {
            this.incidentWaitInterval = 1000;
            this.incompleteLogThresholdTime = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
            this.maxNumberOfLines = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getIncidentWaitInterval() {
            return this.incidentWaitInterval;
        }

        public final long getIncompleteLogThresholdTime() {
            return this.incompleteLogThresholdTime;
        }

        public final int getMaxNumberOfLines() {
            return this.maxNumberOfLines;
        }

        public final boolean getReportToLogs() {
            return this.reportToLogs;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }

        public final boolean getUseForReporting() {
            return this.useForReporting;
        }
    }

    @Keep
    @Metadata
    public static final class CatchConfig {
        private boolean enabled;
        private double samplingPercent;

        public CatchConfig() {
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }
    }

    @Keep
    @Metadata
    public static final class CrashIncidentConfig {
        private boolean enabled;
        private double samplingPercent;

        public CrashIncidentConfig() {
            this.enabled = true;
            this.samplingPercent = 1.0d;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }
    }

    @Keep
    @Metadata
    public static final class WatchDogConfig {
        private boolean enabled;
        private long interval;
        private double samplingPercent;
        private boolean useForReporting;

        public WatchDogConfig() {
            this.interval = CrashConfig.DEFAULT_ANR_WATCHDOG_INTERVAL;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getInterval() {
            return this.interval;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }

        public final boolean getUseForReporting() {
            return this.useForReporting;
        }
    }

    public static final class a {
        public a() {
        }
    }

    static {
        Companion = new a();
    }

    public CrashConfig(@Nullable String r3) {
        super(r3);
        this.TAG = "CrashConfig";
        this.url = DEFAULT_URL;
        this.processingInterval = 60;
        this.maxRetryCount = 3;
        this.maxEventsToPersist = 50;
        this.eventTTL = DEFAULT_EVENT_TTL_SEC;
        this.txLatency = 86400;
        this.crashEnabled = true;
        this.networkType = new ga();
        this.anr = new ANRConfig();
        this.crashConfig = new CrashIncidentConfig();
        this.catchConfig = new CatchConfig();
        setDefaultNetworkConfig();
    }

    private final void setDefaultNetworkConfig() {
        ga r0 = this.networkType;
        ga.a r1 = new ga.a();
        r1.a(10);
        r1.c(1);
        r1.b(2);
        Unit r6 = Unit.a;
        r0.getClass();
        Intrinsics.checkNotNullParameter(r1, "<set-?>");
        r0.wifi = r1;
        ga r2 = this.networkType;
        ga.a r3 = new ga.a();
        r3.a(10);
        r3.c(1);
        r3.b(2);
        r2.getClass();
        Intrinsics.checkNotNullParameter(r3, "<set-?>");
        r2.others = r3;
    }

    @NotNull
    public final ANRConfig getANRConfig() {
        return this.anr;
    }

    @NotNull
    public final CatchConfig getCatchConfig() {
        return this.catchConfig;
    }

    @NotNull
    public final CrashIncidentConfig getCrashConfig() {
        return this.crashConfig;
    }

    @NotNull
    public final h4 getEventConfig() {
        return new h4(this.maxRetryCount, this.eventTTL, this.processingInterval, this.txLatency, getWifiConfig().b(), getWifiConfig().a(), getMobileConfig().b(), getMobileConfig().a(), getWifiConfig().c(), getMobileConfig().c());
    }

    public final long getEventTTL() {
        return this.eventTTL;
    }

    public final int getMaxEventsToPersist() {
        return this.maxEventsToPersist;
    }

    @NotNull
    public final ga.a getMobileConfig() {
        return this.networkType.a();
    }

    @Override // com.inmobi.commons.core.configs.Config
    @NotNull
    public String getType() {
        return "crashReporting";
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final ga.a getWifiConfig() {
        return this.networkType.b();
    }

    @Override // com.inmobi.commons.core.configs.Config
    public boolean isValid() {
        if (p4.a(this.url) == false) goto L5;
        return false;
    L5:
        long r2 = this.txLatency;
        if (r2 >= this.processingInterval) goto L8;
        return false;
    L8:
        if (r2 > this.eventTTL) goto L36;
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
        if (this.maxEventsToPersist <= 0) goto L35;
        return true;
    L35:
        return false;
    L13:
        if (r0.a().a(r3) == false) goto L15;
        r1 = true;
        goto L16
    L36:
        return false;
    }

    @Override // com.inmobi.commons.core.configs.Config
    @NotNull
    public JSONObject toJson() {
        Companion.getClass();
        JSONObject r0 = new m6().a(this);
        if (r0 != null) goto L6;
        Intrinsics.checkNotNullExpressionValue(this.TAG, "TAG");
        return new JSONObject();
    L6:
        return r0;
    }
}
