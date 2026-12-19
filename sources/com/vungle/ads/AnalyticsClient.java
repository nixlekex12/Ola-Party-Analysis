package com.vungle.ads;

import android.os.Build;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.ActivityManager;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class AnalyticsClient {

    @NotNull
    public static final AnalyticsClient INSTANCE = null;

    @NotNull
    private static final String TAG = null;

    @NotNull
    private static final BlockingQueue<Sdk$SDKError.a> errors = null;

    @Nullable
    private static VungleThreadPoolExecutor executor;

    @NotNull
    private static LogLevel logLevel;
    private static int maxErrorLogLevel;

    @NotNull
    private static final BlockingQueue<Sdk$SDKMetric.a> metrics = null;
    private static boolean metricsEnabled;
    private static boolean paused;

    @NotNull
    private static final BlockingQueue<Sdk$SDKError.a> pendingErrors = null;

    @NotNull
    private static final BlockingQueue<Sdk$SDKMetric.a> pendingMetrics = null;
    private static boolean refreshEnabled;

    @Nullable
    private static SignalManager signalManager;

    @Nullable
    private static VungleApiClient vungleApiClient;

    @Metadata
    public static final enum LogLevel extends Enum<LogLevel> {
        private static final /* synthetic */ LogLevel[] $VALUES = null;

        @NotNull
        public static final a Companion = null;
        public static final LogLevel ERROR_LOG_LEVEL_DEBUG = null;
        public static final LogLevel ERROR_LOG_LEVEL_ERROR = null;
        public static final LogLevel ERROR_LOG_LEVEL_OFF = null;
        private final int level;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final LogLevel fromValue(int r4) {
                LogLevel r0 = LogLevel.ERROR_LOG_LEVEL_DEBUG;
                if (r4 != r0.getLevel()) goto L5;
                return r0;
            L5:
                LogLevel r1 = LogLevel.ERROR_LOG_LEVEL_ERROR;
                if (r4 != r1.getLevel()) goto L8;
                return r1;
            L8:
                LogLevel r2 = LogLevel.ERROR_LOG_LEVEL_OFF;
                if (r4 != r2.getLevel()) goto L11;
                return r2;
            L11:
                return r1;
            }
        }

        private static final /* synthetic */ LogLevel[] $values() {
            return new LogLevel[]{ERROR_LOG_LEVEL_OFF, ERROR_LOG_LEVEL_ERROR, ERROR_LOG_LEVEL_DEBUG};
        }

        static {
            ERROR_LOG_LEVEL_OFF = new LogLevel("ERROR_LOG_LEVEL_OFF", 0, 0);
            ERROR_LOG_LEVEL_ERROR = new LogLevel("ERROR_LOG_LEVEL_ERROR", 1, 1);
            ERROR_LOG_LEVEL_DEBUG = new LogLevel("ERROR_LOG_LEVEL_DEBUG", 2, 2);
            $VALUES = $values();
            Companion = new a(null);
        }

        private LogLevel(String r1, int r2, int r3) {
            super(r1, r2);
            this.level = r3;
        }

        public static LogLevel valueOf(String r1) {
            return (LogLevel) Enum.valueOf(LogLevel.class, r1);
        }

        public static LogLevel[] values() {
            return (LogLevel[]) $VALUES.clone();
        }

        public final int getLevel() {
            return this.level;
        }
    }

    @Metadata
    public interface a {
        void onFailure();

        void onSuccess();
    }

    @Metadata
    public static final class b implements a {
        final /* synthetic */ BlockingQueue<Sdk$SDKError.a> $currentSendingErrors;

        b(BlockingQueue<Sdk$SDKError.a> r1) {
            this.$currentSendingErrors = r1;
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onFailure() {
            com.vungle.ads.internal.util.o.Companion.d(AnalyticsClient.access$getTAG$p(), "Failed to send " + this.$currentSendingErrors.size() + " errors");
            AnalyticsClient.INSTANCE.getErrors$vungle_ads_release().addAll(this.$currentSendingErrors);
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onSuccess() {
            com.vungle.ads.internal.util.o.Companion.d(AnalyticsClient.access$getTAG$p(), "Sent " + this.$currentSendingErrors.size() + " errors");
        }
    }

    @Metadata
    public static final class c implements a {
        final /* synthetic */ BlockingQueue<Sdk$SDKMetric.a> $currentSendingMetrics;

        c(BlockingQueue<Sdk$SDKMetric.a> r1) {
            this.$currentSendingMetrics = r1;
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onFailure() {
            com.vungle.ads.internal.util.o.Companion.d(AnalyticsClient.access$getTAG$p(), "Failed to send " + this.$currentSendingMetrics.size() + " metrics");
            AnalyticsClient.INSTANCE.getMetrics$vungle_ads_release().addAll(this.$currentSendingMetrics);
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onSuccess() {
            com.vungle.ads.internal.util.o.Companion.d(AnalyticsClient.access$getTAG$p(), "Sent " + this.$currentSendingMetrics.size() + " metrics");
        }
    }

    @Metadata
    public static final class d extends ActivityManager.c {
        d() {
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onPause() {
            super.onPause();
            AnalyticsClient.INSTANCE.pause();
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onResume() {
            super.onResume();
            AnalyticsClient.INSTANCE.resume();
        }
    }

    static {
        INSTANCE = new AnalyticsClient();
        String r0 = AnalyticsClient.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r0, "AnalyticsClient::class.java.simpleName");
        TAG = r0;
        errors = new LinkedBlockingQueue();
        metrics = new LinkedBlockingQueue();
        pendingErrors = new LinkedBlockingQueue();
        pendingMetrics = new LinkedBlockingQueue();
        maxErrorLogLevel = Integer.MAX_VALUE;
        logLevel = LogLevel.ERROR_LOG_LEVEL_ERROR;
        refreshEnabled = true;
    }

    private AnalyticsClient() {
    }

    public static /* synthetic */ void a() {
        m39init$lambda1$lambda0();
    }

    public static final /* synthetic */ String access$getTAG$p() {
        return TAG;
    }

    public static /* synthetic */ void b(Sdk$SDKError.Reason r0, String r1, String r2, String r3, String r4) {
        m40logError$lambda2(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void c(VungleThreadPoolExecutor r0) {
        m38init$lambda1(r0);
    }

    public static /* synthetic */ void d(Sdk$SDKMetric.SDKMetricType r0, long r1, String r3, String r4, String r5, String r6) {
        m41logMetric$lambda3(r0, r1, r3, r4, r5, r6);
    }

    @WorkerThread
    private final void flushErrors() {
        com.vungle.ads.internal.util.o.a r0 = com.vungle.ads.internal.util.o.Companion;
        String r1 = TAG;
        StringBuilder r2 = new StringBuilder();
        r2.append("Sending ");
        BlockingQueue<Sdk$SDKError.a> r3 = errors;
        r2.append(r3.size());
        r2.append(" errors");
        r0.d(r1, r2.toString());
        LinkedBlockingQueue r4 = new LinkedBlockingQueue();
        r3.drainTo(r4);
        if (r4.isEmpty() == false) goto L5;
        return;
    L5:
        VungleApiClient r5 = vungleApiClient;
        if (r5 == null) goto L9;
        r5.reportErrors(r4, new b(r4));
        return;
    }

    @WorkerThread
    private final void flushMetrics() {
        com.vungle.ads.internal.util.o.a r0 = com.vungle.ads.internal.util.o.Companion;
        String r1 = TAG;
        StringBuilder r2 = new StringBuilder();
        r2.append("Sending ");
        BlockingQueue<Sdk$SDKMetric.a> r3 = metrics;
        r2.append(r3.size());
        r2.append(" metrics");
        r0.d(r1, r2.toString());
        LinkedBlockingQueue r4 = new LinkedBlockingQueue();
        r3.drainTo(r4);
        if (r4.isEmpty() == false) goto L5;
        return;
    L5:
        VungleApiClient r5 = vungleApiClient;
        if (r5 == null) goto L9;
        r5.reportMetrics(r4, new c(r4));
        return;
    }

    private final Sdk$SDKMetric.a genMetric(Sdk$SDKMetric.SDKMetricType r2, long r3, String r5, String r6, String r7, String r8) {
        Sdk$SDKMetric.a r4 = Sdk$SDKMetric.newBuilder().setType(r2).setValue(r3).setMake(Build.MANUFACTURER).setModel(Build.MODEL).setOs("Android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT));
        String r9 = "";
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        Sdk$SDKMetric.a r10 = r4.setPlacementReferenceId(r5);
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        Sdk$SDKMetric.a r11 = r10.setCreativeId(r6);
        if (r7 != null) goto L11;
        r7 = "";
    L11:
        Sdk$SDKMetric.a r12 = r11.setEventId(r7);
        if (r8 != null) goto L14;
        r8 = "";
    L14:
        Sdk$SDKMetric.a r13 = r12.setMeta(r8);
        SignalManager r14 = signalManager;
        if (r14 == null) goto L20;
        String r15 = r14.getUuid();
        if (r15 == null) goto L20;
        r9 = r15;
    L20:
        Sdk$SDKMetric.a r16 = r13.setSessionId(r9);
        Intrinsics.checkNotNullExpressionValue(r16, "newBuilder()\n           …ignalManager?.uuid ?: \"\")");
        return r16;
    }

    static /* synthetic */ Sdk$SDKMetric.a genMetric$default(AnalyticsClient r7, Sdk$SDKMetric.SDKMetricType r8, long r9, String r11, String r12, String r13, String r14, int r15, Object r16) {
        if ((r15 & 2) == 0) goto L5;
        long r0 = 0;
    L6:
        String r3 = null;
        if ((r15 & 4) == 0) goto L9;
        String r2 = null;
    L11:
        if ((r15 & 8) == 0) goto L13;
        String r4 = null;
    L15:
        if ((r15 & 16) == 0) goto L17;
        String r5 = null;
    L19:
        if ((r15 & 32) != 0) goto L23;
        r3 = r14;
    L23:
        return r7.genMetric(r8, r0, r2, r4, r5, r3);
    L17:
        r5 = r13;
        goto L19
    L13:
        r4 = r12;
        goto L15
    L9:
        r2 = r11;
        goto L11
    L5:
        r0 = r9;
        goto L6
    }

    private final Sdk$SDKError.a genSDKError(Sdk$SDKError.Reason r3, String r4, String r5, String r6, String r7) {
        Sdk$SDKError.a r8 = Sdk$SDKError.newBuilder().setOs("Android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT)).setMake(Build.MANUFACTURER).setModel(Build.MODEL).setReason(r3).setMessage(r4).setAt(System.currentTimeMillis());
        String r9 = "";
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        Sdk$SDKError.a r10 = r8.setPlacementReferenceId(r5);
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        Sdk$SDKError.a r11 = r10.setCreativeId(r6);
        if (r7 != null) goto L11;
        r7 = "";
    L11:
        Sdk$SDKError.a r12 = r11.setEventId(r7);
        SignalManager r13 = signalManager;
        if (r13 == null) goto L17;
        String r14 = r13.getUuid();
        if (r14 == null) goto L17;
        r9 = r14;
    L17:
        Sdk$SDKError.a r15 = r12.setSessionId(r9);
        Intrinsics.checkNotNullExpressionValue(r15, "newBuilder()\n           …ignalManager?.uuid ?: \"\")");
        return r15;
    }

    static /* synthetic */ Sdk$SDKError.a genSDKError$default(AnalyticsClient r7, Sdk$SDKError.Reason r8, String r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 4) == 0) goto L5;
        String r4 = null;
    L7:
        if ((r13 & 8) == 0) goto L9;
        String r5 = null;
    L11:
        if ((r13 & 16) == 0) goto L13;
        String r6 = null;
    L15:
        return r7.genSDKError(r8, r9, r4, r5, r6);
    L13:
        r6 = r12;
        goto L15
    L9:
        r5 = r11;
        goto L11
    L5:
        r4 = r10;
        goto L7
    }

    @VisibleForTesting
    public static /* synthetic */ void getErrors$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getExecutor$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMetrics$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMetricsEnabled$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPendingErrors$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPendingMetrics$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getRefreshEnabled$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSignalManager$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getVungleApiClient$vungle_ads_release$annotations() {
    }

    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    private static final void m38init$lambda1(VungleThreadPoolExecutor r1) {
        Intrinsics.checkNotNullParameter(r1, "$executor");
        r1.execute(new com.vungle.ads.b());
    }

    /* JADX INFO: renamed from: init$lambda-1$lambda-0, reason: not valid java name */
    private static final void m39init$lambda1$lambda0() {
        INSTANCE.report();
    }

    /* JADX INFO: renamed from: logError$lambda-2, reason: not valid java name */
    private static final void m40logError$lambda2(Sdk$SDKError.Reason r7, String r8, String r9, String r10, String r11) {
        Intrinsics.checkNotNullParameter(r7, "$reason");
        Intrinsics.checkNotNullParameter(r8, "$message");
        INSTANCE.logErrorInSameThread(r7, r8, r9, r10, r11);
    }

    public static /* synthetic */ void logError$vungle_ads_release$default(AnalyticsClient r7, int r8, String r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 4) == 0) goto L5;
        String r4 = null;
    L7:
        if ((r13 & 8) == 0) goto L9;
        String r5 = null;
    L11:
        if ((r13 & 16) == 0) goto L13;
        String r6 = null;
    L14:
        r7.logError$vungle_ads_release(r8, r9, r4, r5, r6);
        return;
    L13:
        r6 = r12;
        goto L14
    L9:
        r5 = r11;
        goto L11
    L5:
        r4 = r10;
        goto L7
    }

    public static /* synthetic */ void logError$vungle_ads_release$default(AnalyticsClient r7, Sdk$SDKError.Reason r8, String r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 4) == 0) goto L5;
        String r4 = null;
    L7:
        if ((r13 & 8) == 0) goto L9;
        String r5 = null;
    L11:
        if ((r13 & 16) == 0) goto L13;
        String r6 = null;
    L14:
        r7.logError$vungle_ads_release(r8, r9, r4, r5, r6);
        return;
    L13:
        r6 = r12;
        goto L14
    L9:
        r5 = r11;
        goto L11
    L5:
        r4 = r10;
        goto L7
    }

    private final synchronized void logErrorInSameThread(Sdk$SDKError.Reason r3, String r4, String r5, String r6, String r7) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (logLevel != LogLevel.ERROR_LOG_LEVEL_OFF) goto L18;
        monitor-exit(this);
        return;
    L18:
        Sdk$SDKError.a r8 = genSDKError(r3, r4, r5, r6, r7);     // Catch: Exception -> L11 Throwable -> L15
        BlockingQueue<Sdk$SDKError.a> r9 = errors;     // Catch: Exception -> L11 Throwable -> L15
        r9.put(r8);     // Catch: Exception -> L11 Throwable -> L15
        com.vungle.ads.internal.util.o.Companion.w(TAG, "Logging error: " + r3 + " with message: " + r4);     // Catch: Exception -> L11 Throwable -> L15
        if (r9.size() < 20) goto L13;
        report();     // Catch: Exception -> L11 Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L11:
        e = move-exception;
        com.vungle.ads.internal.util.o.Companion.e(TAG, "Cannot logError", e);     // Catch: Throwable -> L15
        goto L13
    }

    static /* synthetic */ void logErrorInSameThread$default(AnalyticsClient r7, Sdk$SDKError.Reason r8, String r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 4) == 0) goto L5;
        String r4 = null;
    L7:
        if ((r13 & 8) == 0) goto L9;
        String r5 = null;
    L11:
        if ((r13 & 16) == 0) goto L13;
        String r6 = null;
    L14:
        r7.logErrorInSameThread(r8, r9, r4, r5, r6);
        return;
    L13:
        r6 = r12;
        goto L14
    L9:
        r5 = r11;
        goto L11
    L5:
        r4 = r10;
        goto L7
    }

    /* JADX INFO: renamed from: logMetric$lambda-3, reason: not valid java name */
    private static final void m41logMetric$lambda3(Sdk$SDKMetric.SDKMetricType r9, long r10, String r12, String r13, String r14, String r15) {
        Intrinsics.checkNotNullParameter(r9, "$metricType");
        INSTANCE.logMetricInSameThread(r9, r10, r12, r13, r14, r15);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient r7, a1 r8, String r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 2) == 0) goto L5;
        String r3 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        String r4 = null;
    L11:
        if ((r13 & 8) == 0) goto L13;
        String r5 = null;
    L15:
        if ((r13 & 16) == 0) goto L17;
        r12 = r8.getMeta();
    L17:
        r7.logMetric$vungle_ads_release(r8, r3, r4, r5, r12);
        return;
    L13:
        r5 = r11;
        goto L15
    L9:
        r4 = r10;
        goto L11
    L5:
        r3 = r9;
        goto L7
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient r7, i0 r8, String r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 2) == 0) goto L5;
        String r3 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        String r4 = null;
    L11:
        if ((r13 & 8) == 0) goto L13;
        String r5 = null;
    L15:
        if ((r13 & 16) == 0) goto L17;
        String r6 = null;
    L18:
        r7.logMetric$vungle_ads_release(r8, r3, r4, r5, r6);
        return;
    L17:
        r6 = r12;
        goto L18
    L13:
        r5 = r11;
        goto L15
    L9:
        r4 = r10;
        goto L11
    L5:
        r3 = r9;
        goto L7
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient r7, Sdk$SDKMetric.SDKMetricType r8, long r9, String r11, String r12, String r13, String r14, int r15, Object r16) {
        if ((r15 & 2) == 0) goto L5;
        long r0 = 0;
    L6:
        String r3 = null;
        if ((r15 & 4) == 0) goto L9;
        String r2 = null;
    L11:
        if ((r15 & 8) == 0) goto L13;
        String r4 = null;
    L15:
        if ((r15 & 16) == 0) goto L17;
        String r5 = null;
    L19:
        if ((r15 & 32) != 0) goto L22;
        r3 = r14;
    L22:
        r7.logMetric$vungle_ads_release(r8, r0, r2, r4, r5, r3);
        return;
    L17:
        r5 = r13;
        goto L19
    L13:
        r4 = r12;
        goto L15
    L9:
        r2 = r11;
        goto L11
    L5:
        r0 = r9;
        goto L6
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient r7, v0 r8, String r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 2) == 0) goto L5;
        String r3 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        String r4 = null;
    L11:
        if ((r13 & 8) == 0) goto L13;
        String r5 = null;
    L15:
        if ((r13 & 16) == 0) goto L17;
        String r6 = null;
    L18:
        r7.logMetric$vungle_ads_release(r8, r3, r4, r5, r6);
        return;
    L17:
        r6 = r12;
        goto L18
    L13:
        r5 = r11;
        goto L15
    L9:
        r4 = r10;
        goto L11
    L5:
        r3 = r9;
        goto L7
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient r7, z0 r8, String r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 2) == 0) goto L5;
        String r3 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        String r4 = null;
    L11:
        if ((r13 & 8) == 0) goto L13;
        String r5 = null;
    L15:
        if ((r13 & 16) == 0) goto L17;
        String r6 = null;
    L18:
        r7.logMetric$vungle_ads_release(r8, r3, r4, r5, r6);
        return;
    L17:
        r6 = r12;
        goto L18
    L13:
        r5 = r11;
        goto L15
    L9:
        r4 = r10;
        goto L11
    L5:
        r3 = r9;
        goto L7
    }

    private final synchronized void logMetricInSameThread(Sdk$SDKMetric.SDKMetricType r3, long r4, String r6, String r7, String r8, String r9) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (metricsEnabled == true) goto L19;
        monitor-exit(this);
        return;
    L19:
        Sdk$SDKMetric.a r10 = genMetric(r3, r4, r6, r7, r8, r9);     // Catch: Exception -> L11 Throwable -> L15
        BlockingQueue<Sdk$SDKMetric.a> r11 = metrics;     // Catch: Exception -> L11 Throwable -> L15
        r11.put(r10);     // Catch: Exception -> L11 Throwable -> L15
        com.vungle.ads.internal.util.o.Companion.d(TAG, "Logging Metric " + r3 + " with value " + r4 + " for placement " + r6);     // Catch: Exception -> L11 Throwable -> L15
        if (r11.size() < 20) goto L13;
        report();     // Catch: Exception -> L11 Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L11:
        e = move-exception;
        com.vungle.ads.internal.util.o.Companion.e(TAG, "Cannot logMetrics", e);     // Catch: Throwable -> L15
        goto L13
    }

    static /* synthetic */ void logMetricInSameThread$default(AnalyticsClient r7, Sdk$SDKMetric.SDKMetricType r8, long r9, String r11, String r12, String r13, String r14, int r15, Object r16) {
        if ((r15 & 2) == 0) goto L5;
        long r0 = 0;
    L6:
        String r3 = null;
        if ((r15 & 4) == 0) goto L9;
        String r2 = null;
    L11:
        if ((r15 & 8) == 0) goto L13;
        String r4 = null;
    L15:
        if ((r15 & 16) == 0) goto L17;
        String r5 = null;
    L19:
        if ((r15 & 32) != 0) goto L22;
        r3 = r14;
    L22:
        r7.logMetricInSameThread(r8, r0, r2, r4, r5, r3);
        return;
    L17:
        r5 = r13;
        goto L19
    L13:
        r4 = r12;
        goto L15
    L9:
        r2 = r11;
        goto L11
    L5:
        r0 = r9;
        goto L6
    }

    private final synchronized void report() {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (paused == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (logLevel == LogLevel.ERROR_LOG_LEVEL_OFF) goto L13;
        if (errors.size() <= 0) goto L13;
        flushErrors();     // Catch: Throwable -> L19
    L13:
        if (metricsEnabled == true) goto L15;
    L17:
        monitor-exit(this);
        return;
    L15:
        if (metrics.size() <= 0) goto L17;
        flushMetrics();     // Catch: Throwable -> L19
        goto L17
    }

    @NotNull
    public final BlockingQueue<Sdk$SDKError.a> getErrors$vungle_ads_release() {
        return errors;
    }

    @Nullable
    public final VungleThreadPoolExecutor getExecutor$vungle_ads_release() {
        return executor;
    }

    @NotNull
    public final BlockingQueue<Sdk$SDKMetric.a> getMetrics$vungle_ads_release() {
        return metrics;
    }

    public final boolean getMetricsEnabled$vungle_ads_release() {
        return metricsEnabled;
    }

    @NotNull
    public final BlockingQueue<Sdk$SDKError.a> getPendingErrors$vungle_ads_release() {
        return pendingErrors;
    }

    @NotNull
    public final BlockingQueue<Sdk$SDKMetric.a> getPendingMetrics$vungle_ads_release() {
        return pendingMetrics;
    }

    public final boolean getRefreshEnabled$vungle_ads_release() {
        return refreshEnabled;
    }

    @Nullable
    public final SignalManager getSignalManager$vungle_ads_release() {
        return signalManager;
    }

    @Nullable
    public final VungleApiClient getVungleApiClient$vungle_ads_release() {
        return vungleApiClient;
    }

    public final void init$vungle_ads_release(@NotNull VungleApiClient r8, @NotNull final VungleThreadPoolExecutor r9, int r10, boolean r11, @NotNull SignalManager r12) {
        Intrinsics.checkNotNullParameter(r8, "vungleApiClient");
        Intrinsics.checkNotNullParameter(r9, "executor");
        Intrinsics.checkNotNullParameter(r12, "signalManager");
        signalManager = r12;
        executor = r9;
        vungleApiClient = r8;
        metricsEnabled = r11;
        BlockingQueue<Sdk$SDKError.a> r13 = pendingErrors;     // Catch: Exception -> L7
        if ((!r13.isEmpty()) == false) goto L29;
        r13.drainTo(errors);     // Catch: Exception -> L7
    L29:
        BlockingQueue<Sdk$SDKMetric.a> r14 = pendingMetrics;     // Catch: Exception -> L13
        if ((!r14.isEmpty()) == false) goto L16;
        r14.drainTo(metrics);     // Catch: Exception -> L13
    L16:
        if (refreshEnabled == false) goto L18;
        com.yy.base.taskexecutor.hook.a.j("\u200bcom.vungle.ads.AnalyticsClient", "com.vungle.ads.AnalyticsClient#init$vungle_ads_release").scheduleWithFixedDelay(new com.vungle.ads.c(r9), 0, 5000, TimeUnit.MILLISECONDS);
    L18:
        maxErrorLogLevel = r10;
        logLevel = LogLevel.Companion.fromValue(r10);
        if (r10 != LogLevel.ERROR_LOG_LEVEL_DEBUG.getLevel()) goto L22;
        com.vungle.ads.internal.util.o.Companion.enable(true);
    L27:
        ActivityManager.Companion.addLifecycleListener(new d());
        return;
    L22:
        if (r10 != LogLevel.ERROR_LOG_LEVEL_ERROR.getLevel()) goto L25;
    L23:
        com.vungle.ads.internal.util.o.Companion.enable(false);
        goto L27
    L25:
        if (r10 != LogLevel.ERROR_LOG_LEVEL_OFF.getLevel()) goto L27;
    L13:
        e = move-exception;
        com.vungle.ads.internal.util.o.Companion.e(TAG, "Failed to add pendingMetrics to metrics queue.", e);
    L7:
        e = move-exception;
        com.vungle.ads.internal.util.o.Companion.e(TAG, "Failed to add pendingErrors to errors queue.", e);
        goto L29
    }

    public final synchronized void logError$vungle_ads_release(int r8, @NotNull String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);     // Catch: Throwable -> L6
        Sdk$SDKError.Reason r2 = Sdk$SDKError.Reason.forNumber(r8);     // Catch: Throwable -> L6
        Intrinsics.checkNotNullExpressionValue(r2, "forNumber(reasonCode)");     // Catch: Throwable -> L6
        logError$vungle_ads_release(r2, r9, r10, r11, r12);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void logError$vungle_ads_release(@NotNull final Sdk$SDKError.Reason r9, @NotNull final String r10, @Nullable final String r11, @Nullable final String r12, @Nullable final String r13) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r9, "reason");     // Catch: Throwable -> L16
        Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);     // Catch: Throwable -> L16
        VungleThreadPoolExecutor r0 = executor;     // Catch: Exception -> L12 Throwable -> L16
        if (r0 != null) goto L9;
        pendingErrors.put(genSDKError(r9, r10, r11, r12, r13));     // Catch: Exception -> L12 Throwable -> L16
        monitor-exit(this);
        return;
    L9:
        if (r0 == null) goto L14;
        r0.execute(new com.vungle.ads.d(r9, r10, r11, r12, r13));     // Catch: Exception -> L12 Throwable -> L16
    L14:
        monitor-exit(this);
        return;
    L12:
        e = move-exception;
        com.vungle.ads.internal.util.o.Companion.e(TAG, "Cannot logError " + r9 + ", " + r10 + ", " + r11 + ", " + r12 + ',' + r13, e);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull a1 r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "timeIntervalMetric");     // Catch: Throwable -> L6
        logMetric$vungle_ads_release(r2, r3, r4, r5, r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull i0 r10, @Nullable String r11, @Nullable String r12, @Nullable String r13, @Nullable String r14) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r10, "metric");     // Catch: Throwable -> L9
        Sdk$SDKMetric.SDKMetricType r2 = r10.getMetricType();     // Catch: Throwable -> L9
        long r3 = r10.getValue();     // Catch: Throwable -> L9
        if (r14 != null) goto L6;
        r14 = r10.getMeta();     // Catch: Throwable -> L9
    L6:
        logMetric$vungle_ads_release(r2, r3, r11, r12, r13, r14);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull final Sdk$SDKMetric.SDKMetricType r12, final long r13, @Nullable final String r15, @Nullable final String r16, @Nullable final String r17, @Nullable final String r18) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r12, "metricType");     // Catch: Throwable -> L17
        VungleThreadPoolExecutor r0 = executor;     // Catch: Exception -> L13 Throwable -> L17
        if (r0 != null) goto L10;
        pendingMetrics.put(genMetric(r12, r13, r15, r16, r17, r18));     // Catch: Exception -> L13 Throwable -> L17
        monitor-exit(this);
        return;
    L10:
        if (r0 == null) goto L15;
        r0.execute(new e(r12, r13, r15, r16, r17, r18));     // Catch: Exception -> L13 Throwable -> L17
    L15:
        monitor-exit(this);
        return;
    L13:
        e = move-exception;
        com.vungle.ads.internal.util.o.Companion.e(TAG, "Cannot logMetric " + r12 + ", " + r13 + ", " + r15 + ", " + r16 + ',' + r17 + ", " + r18, e);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull v0 r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "oneShotTimeIntervalMetric");     // Catch: Throwable -> L8
        if (r2.isLogged() == true) goto L6;
        logMetric$vungle_ads_release(r2, r3, r4, r5, r6);     // Catch: Throwable -> L8
        r2.markLogged();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull z0 r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "singleValueMetric");     // Catch: Throwable -> L6
        logMetric$vungle_ads_release(r2, r3, r4, r5, r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void pause() {
        paused = true;
    }

    public final void resume() {
        paused = false;
    }

    public final void setExecutor$vungle_ads_release(@Nullable VungleThreadPoolExecutor r1) {
        executor = r1;
    }

    public final void setMetricsEnabled$vungle_ads_release(boolean r1) {
        metricsEnabled = r1;
    }

    public final void setRefreshEnabled$vungle_ads_release(boolean r1) {
        refreshEnabled = r1;
    }

    public final void setSignalManager$vungle_ads_release(@Nullable SignalManager r1) {
        signalManager = r1;
    }

    public final void setVungleApiClient$vungle_ads_release(@Nullable VungleApiClient r1) {
        vungleApiClient = r1;
    }
}
