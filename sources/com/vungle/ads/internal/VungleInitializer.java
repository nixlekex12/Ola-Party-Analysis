package com.vungle.ads.internal;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.PermissionChecker;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ConfigurationError;
import com.vungle.ads.InvalidAppId;
import com.vungle.ads.NetworkPermissionsNotGranted;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.SdkAlreadyInitialized;
import com.vungle.ads.SdkInitializationInProgress;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.UnknownConfigurationError;
import com.vungle.ads.VungleError;
import com.vungle.ads.a1;
import com.vungle.ads.e0;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.task.CleanupJob;
import com.vungle.ads.internal.task.ResendTpatJob;
import com.vungle.ads.internal.util.ActivityManager;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import com.vungle.ads.internal.util.s;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VungleInitializer {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private a1 initRequestToResponseMetric;
    private boolean isInitialized;

    @NotNull
    private AtomicBoolean isInitializing;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public VungleInitializer() {
        this.isInitializing = new AtomicBoolean(false);
        this.initRequestToResponseMetric = new a1(Sdk$SDKMetric.SDKMetricType.INIT_REQUEST_TO_RESPONSE_DURATION_MS);
    }

    public static /* synthetic */ void a(e0 r0) {
        m96onInitSuccess$lambda13(r0);
    }

    public static /* synthetic */ void b(e0 r0, VungleError r1) {
        m95onInitError$lambda12(r0, r1);
    }

    public static /* synthetic */ void c(VungleInitializer r0, e0 r1) {
        m94init$lambda4(r0, r1);
    }

    private final void configure(final Context r13, String r14, e0 r15) {
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        LazyThreadSafetyMode r1 = LazyThreadSafetyMode.SYNCHRONIZED;
        kotlin.j r2 = k.a(r1, new VungleInitializer$configure$$inlined$inject$1(r13));
        boolean r3 = true;
        kotlin.j r4 = k.a(r1, new VungleInitializer$configure$$inlined$inject$2(r13));     // Catch: Throwable -> L12
        ConfigManager r5 = ConfigManager.INSTANCE;     // Catch: Throwable -> L12
        com.vungle.ads.internal.model.f r6 = r5.getCachedConfig(m86configure$lambda6(r4), r14);     // Catch: Throwable -> L12
        if (r6 != null) goto L6;
        this.initRequestToResponseMetric.markStart();     // Catch: Throwable -> L12
        r6 = r5.fetchConfig$vungle_ads_release(r13);     // Catch: Throwable -> L12
        this.initRequestToResponseMetric.markEnd();     // Catch: Throwable -> L12
        boolean r7 = false;
    L7:
        if (r6 != null) goto L10;
        onInitError(r15, new ConfigurationError().logError$vungle_ads_release());     // Catch: Throwable -> L12
        return;
    L10:
        r5.initWithConfig(r13, r6, r7, r14);     // Catch: Throwable -> L12
        kotlin.j r16 = k.a(r1, new VungleInitializer$configure$$inlined$inject$3(r13));     // Catch: Throwable -> L12
        kotlin.j r8 = k.a(r1, new VungleInitializer$configure$$inlined$inject$4(r13));     // Catch: Throwable -> L12
        AnalyticsClient.INSTANCE.init$vungle_ads_release(m85configure$lambda5(r2), m87configure$lambda7(r16).getLoggerExecutor(), r5.getLogLevel(), r5.getMetricsEnabled(), m88configure$lambda8(r8));     // Catch: Throwable -> L12
        kotlin.j r9 = k.a(r1, new VungleInitializer$configure$$inlined$inject$5(r13));     // Catch: Throwable -> L12
        m89configure$lambda9(r9).execute(CleanupJob.a.makeJobInfo$default(CleanupJob.Companion, null, 1, null));     // Catch: Throwable -> L12
        m89configure$lambda9(r9).execute(ResendTpatJob.Companion.makeJobInfo());     // Catch: Throwable -> L12
        this.isInitialized = true;     // Catch: Throwable -> L12
        onInitSuccess(r15);     // Catch: Throwable -> L12
        kotlin.j r10 = k.a(r1, new VungleInitializer$configure$$inlined$inject$6(r13));     // Catch: Throwable -> L12
        kotlin.j r17 = k.a(r1, new VungleInitializer$configure$$inlined$inject$7(r13));     // Catch: Throwable -> L12
        com.vungle.ads.internal.load.i.downloadJs$default(com.vungle.ads.internal.load.i.INSTANCE, m83configure$lambda10(r10), m84configure$lambda11(r17), m87configure$lambda7(r16).getBackgroundExecutor(), null, 8, null);     // Catch: Throwable -> L12
        return;
    L6:
        r7 = true;
    L12:
        th = move-exception;
        this.isInitialized = false;
        o.Companion.e("VungleInitializer", "Cannot finish init", th);
        if ((th instanceof UnknownHostException) == true) goto L17;
        r3 = th instanceof SecurityException;
    L17:
        if (r3 == false) goto L22;
        VungleError r18 = new NetworkUnreachable();
    L19:
        VungleError r19 = r18.logError$vungle_ads_release();
    L20:
        onInitError(r15, r19);
        return;
    L22:
        if ((th instanceof VungleError) == false) goto L24;
        r19 = th;
        goto L20
    L24:
        r18 = new UnknownConfigurationError();
        goto L19
    }

    /* JADX INFO: renamed from: configure$lambda-10, reason: not valid java name */
    private static final p m83configure$lambda10(kotlin.j<p> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: configure$lambda-11, reason: not valid java name */
    private static final Downloader m84configure$lambda11(kotlin.j<? extends Downloader> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: configure$lambda-5, reason: not valid java name */
    private static final VungleApiClient m85configure$lambda5(kotlin.j<VungleApiClient> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: configure$lambda-6, reason: not valid java name */
    private static final com.vungle.ads.internal.persistence.b m86configure$lambda6(kotlin.j<com.vungle.ads.internal.persistence.b> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: configure$lambda-7, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.a m87configure$lambda7(kotlin.j<? extends com.vungle.ads.internal.executor.a> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: configure$lambda-8, reason: not valid java name */
    private static final SignalManager m88configure$lambda8(kotlin.j<SignalManager> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: configure$lambda-9, reason: not valid java name */
    private static final com.vungle.ads.internal.task.c m89configure$lambda9(kotlin.j<? extends com.vungle.ads.internal.task.c> r0) {
        return r0.getValue();
    }

    public static /* synthetic */ void d(Context r0, String r1, VungleInitializer r2, e0 r3, kotlin.j r4) {
        m93init$lambda3(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: init$lambda-0, reason: not valid java name */
    private static final com.vungle.ads.internal.platform.d m90init$lambda0(kotlin.j<? extends com.vungle.ads.internal.platform.d> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.a m91init$lambda1(kotlin.j<? extends com.vungle.ads.internal.executor.a> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: init$lambda-2, reason: not valid java name */
    private static final VungleApiClient m92init$lambda2(kotlin.j<VungleApiClient> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: init$lambda-3, reason: not valid java name */
    private static final void m93init$lambda3(Context r1, String r2, VungleInitializer r3, e0 r4, kotlin.j r5) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        Intrinsics.checkNotNullParameter(r2, "$appId");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$initializationCallback");
        Intrinsics.checkNotNullParameter(r5, "$vungleApiClient$delegate");
        com.vungle.ads.internal.privacy.a.INSTANCE.init(r1);
        m92init$lambda2(r5).initialize(r2);
        r3.configure(r1, r2, r4);
    }

    /* JADX INFO: renamed from: init$lambda-4, reason: not valid java name */
    private static final void m94init$lambda4(VungleInitializer r2, e0 r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$initializationCallback");
        r2.onInitError(r3, new OutOfMemory("Config: Out of Memory").logError$vungle_ads_release());
    }

    private final boolean isAppIdInvalid(String r1) {
        return kotlin.text.h.C(r1);
    }

    @VisibleForTesting
    public static /* synthetic */ void isInitialized$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void isInitializing$vungle_ads_release$annotations() {
    }

    private final void onInitError(final e0 r3, final VungleError r4) {
        this.isInitializing.set(false);
        s.INSTANCE.runOnUiThread(new f(r3, r4));
        String r5 = r4.getLocalizedMessage();
        if (r5 != null) goto L5;
        r5 = "Exception code is " + r4.getCode();
    L5:
        o.Companion.e("VungleInitializer", r5);
    }

    /* JADX INFO: renamed from: onInitError$lambda-12, reason: not valid java name */
    private static final void m95onInitError$lambda12(e0 r1, VungleError r2) {
        Intrinsics.checkNotNullParameter(r1, "$initCallback");
        Intrinsics.checkNotNullParameter(r2, "$exception");
        r1.onError(r2);
    }

    private final void onInitSuccess(final e0 r11) {
        this.isInitializing.set(false);
        s.INSTANCE.runOnUiThread(new i(r11));
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.initRequestToResponseMetric, null, null, null, VungleApiClient.Companion.getBASE_URL$vungle_ads_release(), 14, null);
    }

    /* JADX INFO: renamed from: onInitSuccess$lambda-13, reason: not valid java name */
    private static final void m96onInitSuccess$lambda13(e0 r3) {
        Intrinsics.checkNotNullParameter(r3, "$initCallback");
        o.Companion.d("VungleInitializer", "onSuccess");
        r3.onSuccess();
    }

    public final void deInit$vungle_ads_release() {
        ServiceLocator.Companion.deInit();
        VungleApiClient.Companion.reset$vungle_ads_release();
        this.isInitialized = false;
        this.isInitializing.set(false);
    }

    public final void init(@NotNull final String r10, @NotNull final Context r11, @NotNull final e0 r12) {
        Intrinsics.checkNotNullParameter(r10, "appId");
        Intrinsics.checkNotNullParameter(r11, "context");
        Intrinsics.checkNotNullParameter(r12, "initializationCallback");
        ActivityManager.Companion.init(r11);
        if (isAppIdInvalid(r10) == false) goto L6;
        onInitError(r12, new InvalidAppId().logError$vungle_ads_release());
        return;
    L6:
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        LazyThreadSafetyMode r1 = LazyThreadSafetyMode.SYNCHRONIZED;
        if (m90init$lambda0(k.a(r1, new VungleInitializer$init$$inlined$inject$1(r11))).isAtLeastMinimumSDK() == true) goto L11;
        o.Companion.e("VungleInitializer", "SDK is supported only for API versions 21 and above");
        onInitError(r12, new SdkVersionTooLow().logError$vungle_ads_release());
        return;
    L11:
        if (isInitialized() == false) goto L15;
        o.Companion.d("VungleInitializer", "init already complete");
        new SdkAlreadyInitialized().logErrorNoReturnValue$vungle_ads_release();
        onInitSuccess(r12);
        return;
    L15:
        if (this.isInitializing.getAndSet(true) == false) goto L19;
        o.Companion.d("VungleInitializer", "init ongoing");
        onInitError(r12, new SdkInitializationInProgress().logError$vungle_ads_release());
        return;
    L19:
        if (PermissionChecker.a(r11, "android.permission.ACCESS_NETWORK_STATE") == 0) goto L21;
    L25:
        o.Companion.e("VungleInitializer", "Network permissions not granted");
        onInitError(r12, new NetworkPermissionsNotGranted());
        return;
    L21:
        if (PermissionChecker.a(r11, "android.permission.INTERNET") != 0) goto L25;
        kotlin.j r2 = k.a(r1, new VungleInitializer$init$$inlined$inject$2(r11));
        final kotlin.j r8 = k.a(r1, new VungleInitializer$init$$inlined$inject$3(r11));
        m91init$lambda1(r2).getBackgroundExecutor().execute(new g(r11, r10, this, r12, r8), new h(this, r12));
    }

    public final boolean isInitialized() {
        return this.isInitialized;
    }

    public final boolean isInitialized$vungle_ads_release() {
        return this.isInitialized;
    }

    @NotNull
    public final AtomicBoolean isInitializing$vungle_ads_release() {
        return this.isInitializing;
    }

    public final void setInitialized$vungle_ads_release(boolean r1) {
        this.isInitialized = r1;
    }

    public final void setInitializing$vungle_ads_release(@NotNull AtomicBoolean r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.isInitializing = r2;
    }
}
