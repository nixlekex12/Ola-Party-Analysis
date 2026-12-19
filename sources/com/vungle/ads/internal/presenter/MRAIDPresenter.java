package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.InternalError;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ClickCoordinateTracker;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.ui.view.MRAIDAdWidget;
import com.vungle.ads.internal.util.SuspendableTimer;
import com.vungle.ads.internal.util.p;
import com.vungle.ads.internal.util.s;
import com.vungle.ads.z0;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class MRAIDPresenter implements com.vungle.ads.internal.ui.view.b.a, com.vungle.ads.internal.ui.view.b.InterfaceC0699b {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private Long adStartTime;
    private boolean adViewed;

    @NotNull
    private final MRAIDAdWidget adWidget;

    @NotNull
    private final com.vungle.ads.internal.model.a advertisement;
    private boolean backEnabled;

    @Nullable
    private final BidPayload bidPayload;

    @Nullable
    private com.vungle.ads.internal.presenter.a bus;

    @NotNull
    private final kotlin.j clickCoordinateTracker$delegate;

    @NotNull
    private Executor executor;

    @NotNull
    private final kotlin.j executors$delegate;
    private boolean heartbeatEnabled;

    @NotNull
    private final AtomicBoolean isDestroying;

    @NotNull
    private final com.vungle.ads.internal.omsdk.c omTracker;

    @NotNull
    private final kotlin.j pathProvider$delegate;

    @NotNull
    private final com.vungle.ads.internal.model.i placement;

    @NotNull
    private final com.vungle.ads.internal.platform.d platform;

    @Nullable
    private o presenterDelegate;

    @NotNull
    private final kotlin.j scheduler$delegate;

    @NotNull
    private final AtomicBoolean sendReportIncentivized;

    @NotNull
    private final kotlin.j signalManager$delegate;

    @NotNull
    private final kotlin.j suspendableTimer$delegate;

    @Nullable
    private String userId;

    @NotNull
    private final kotlin.j vungleApiClient$delegate;

    @NotNull
    private final com.vungle.ads.internal.ui.e vungleWebClient;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getACTION_WITH_VALUE$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getCLOSE$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getCONSENT_ACTION$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getCREATIVE_HEARTBEAT$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getERROR$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getGET_AVAILABLE_DISK_SPACE$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getOPEN$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getOPEN_PRIVACY$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getSET_ORIENTATION_PROPERTIES$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getSUCCESSFUL_VIEW$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getTPAT$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getUPDATE_SIGNALS$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getVIDEO_LENGTH$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getVIDEO_VIEWED$vungle_ads_release$annotations() {
        }
    }

    @Metadata
    public static final class b implements com.vungle.ads.internal.ui.a {
        final /* synthetic */ MRAIDPresenter this$0;

        b(MRAIDPresenter r1) {
            this.this$0 = r1;
        }

        @Override // com.vungle.ads.internal.ui.a
        public void onDeeplinkClick(boolean r10) {
            List r11 = com.vungle.ads.internal.model.a.getTpatUrls$default(MRAIDPresenter.access$getAdvertisement$p(this.this$0), "deeplink.click", String.valueOf(r10), null, 4, null);
            com.vungle.ads.internal.network.g r8 = new com.vungle.ads.internal.network.g(this.this$0.getVungleApiClient$vungle_ads_release(), MRAIDPresenter.access$getPlacement$p(this.this$0).getReferenceId(), MRAIDPresenter.access$getAdvertisement$p(this.this$0).getCreativeId(), MRAIDPresenter.access$getAdvertisement$p(this.this$0).eventId(), MRAIDPresenter.access$getExecutors(this.this$0).getIoExecutor(), MRAIDPresenter.access$getPathProvider(this.this$0), MRAIDPresenter.access$getSignalManager(this.this$0));
            if (r11 == null) goto L8;
            MRAIDPresenter r0 = this.this$0;
            Iterator r12 = r11.iterator();
        L6:
            if (r12.hasNext() == false) goto L10;
            r8.sendTpat((String) r12.next(), MRAIDPresenter.access$getExecutor$p(r0));
            goto L6
        L10:
            return;
        }
    }

    @Metadata
    public static final class c implements com.vungle.ads.internal.network.b<Void> {
        c() {
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(@Nullable com.vungle.ads.internal.network.a<Void> r2, @Nullable Throwable r3) {
            com.vungle.ads.internal.util.o.Companion.d("MRAIDPresenter", "send RI Failure");
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(@Nullable com.vungle.ads.internal.network.a<Void> r2, @Nullable com.vungle.ads.internal.network.d<Void> r3) {
            com.vungle.ads.internal.util.o.Companion.d("MRAIDPresenter", "send RI success");
        }
    }

    static {
        Companion = new a(null);
    }

    public MRAIDPresenter(@NotNull MRAIDAdWidget r2, @NotNull com.vungle.ads.internal.model.a r3, @NotNull com.vungle.ads.internal.model.i r4, @NotNull com.vungle.ads.internal.ui.e r5, @NotNull Executor r6, @NotNull com.vungle.ads.internal.omsdk.c r7, @Nullable BidPayload r8, @NotNull com.vungle.ads.internal.platform.d r9) {
        Intrinsics.checkNotNullParameter(r2, "adWidget");
        Intrinsics.checkNotNullParameter(r3, "advertisement");
        Intrinsics.checkNotNullParameter(r4, "placement");
        Intrinsics.checkNotNullParameter(r5, "vungleWebClient");
        Intrinsics.checkNotNullParameter(r6, "executor");
        Intrinsics.checkNotNullParameter(r7, "omTracker");
        Intrinsics.checkNotNullParameter(r9, "platform");
        this.adWidget = r2;
        this.advertisement = r3;
        this.placement = r4;
        this.vungleWebClient = r5;
        this.executor = r6;
        this.omTracker = r7;
        this.bidPayload = r8;
        this.platform = r9;
        this.isDestroying = new AtomicBoolean(false);
        this.sendReportIncentivized = new AtomicBoolean(false);
        ServiceLocator.Companion r10 = ServiceLocator.Companion;
        final Context r11 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "adWidget.context");
        LazyThreadSafetyMode r12 = LazyThreadSafetyMode.SYNCHRONIZED;
        this.vungleApiClient$delegate = kotlin.k.a(r12, new MRAIDPresenter$special$$inlined$inject$1(r11));
        final Context r13 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "adWidget.context");
        this.executors$delegate = kotlin.k.a(r12, new MRAIDPresenter$special$$inlined$inject$2(r13));
        final Context r14 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r14, "adWidget.context");
        this.pathProvider$delegate = kotlin.k.a(r12, new MRAIDPresenter$special$$inlined$inject$3(r14));
        final Context r15 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r15, "adWidget.context");
        this.signalManager$delegate = kotlin.k.a(r12, new MRAIDPresenter$special$$inlined$inject$4(r15));
        this.scheduler$delegate = kotlin.k.b(MRAIDPresenter$scheduler$2.INSTANCE);
        this.suspendableTimer$delegate = kotlin.k.b(new MRAIDPresenter$suspendableTimer$2(this));
        this.clickCoordinateTracker$delegate = kotlin.k.b(new MRAIDPresenter$clickCoordinateTracker$2(this));
    }

    public static /* synthetic */ void a(MRAIDPresenter r0) {
        m132processCommand$lambda6(r0);
    }

    public static final /* synthetic */ MRAIDAdWidget access$getAdWidget$p(MRAIDPresenter r0) {
        return r0.adWidget;
    }

    public static final /* synthetic */ com.vungle.ads.internal.model.a access$getAdvertisement$p(MRAIDPresenter r0) {
        return r0.advertisement;
    }

    public static final /* synthetic */ Executor access$getExecutor$p(MRAIDPresenter r0) {
        return r0.executor;
    }

    public static final /* synthetic */ com.vungle.ads.internal.executor.a access$getExecutors(MRAIDPresenter r0) {
        return r0.getExecutors();
    }

    public static final /* synthetic */ p access$getPathProvider(MRAIDPresenter r0) {
        return r0.getPathProvider();
    }

    public static final /* synthetic */ com.vungle.ads.internal.model.i access$getPlacement$p(MRAIDPresenter r0) {
        return r0.placement;
    }

    public static final /* synthetic */ SignalManager access$getSignalManager(MRAIDPresenter r0) {
        return r0.getSignalManager();
    }

    public static final /* synthetic */ void access$reportErrorAndCloseAd(MRAIDPresenter r0, VungleError r1) {
        r0.reportErrorAndCloseAd(r1);
    }

    public static /* synthetic */ void b(MRAIDPresenter r0) {
        m134processCommand$lambda9(r0);
    }

    public static /* synthetic */ void c(MRAIDPresenter r0) {
        m129processCommand$lambda11(r0);
    }

    private final void closeView() {
        Long r0 = this.adStartTime;
        if (r0 == null) goto L7;
        long r1 = r0.longValue();
        long r2 = System.currentTimeMillis() - r1;
        com.vungle.ads.internal.network.g r3 = new com.vungle.ads.internal.network.g(getVungleApiClient$vungle_ads_release(), this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId(), getExecutors().getIoExecutor(), getPathProvider(), getSignalManager());
        List<String> r4 = this.advertisement.getTpatUrls("ad.close", String.valueOf(r2), String.valueOf(this.platform.getVolumeLevel()));
        if (r4 == null) goto L7;
        r3.sendTpats(r4, this.executor);
    L7:
        this.adWidget.close();
    }

    public static /* synthetic */ void d(MRAIDPresenter r0) {
        m127prepare$lambda14(r0);
    }

    public static /* synthetic */ void e(MRAIDPresenter r0, long r1) {
        m130processCommand$lambda12(r0, r1);
    }

    public static /* synthetic */ void f(MRAIDPresenter r0) {
        m131processCommand$lambda3(r0);
    }

    public static /* synthetic */ void g(MRAIDPresenter r0, boolean r1, String r2, String r3) {
        m128processCommand$lambda10(r0, r1, r2, r3);
    }

    @VisibleForTesting
    public static /* synthetic */ void getAdStartTime$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getBackEnabled$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getBus$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getClickCoordinateTracker$vungle_ads_release$annotations() {
    }

    private final com.vungle.ads.internal.executor.a getExecutors() {
        return (com.vungle.ads.internal.executor.a) this.executors$delegate.getValue();
    }

    @VisibleForTesting
    public static /* synthetic */ void getHeartbeatEnabled$vungle_ads_release$annotations() {
    }

    private final p getPathProvider() {
        return (p) this.pathProvider$delegate.getValue();
    }

    private final com.vungle.ads.internal.util.j getScheduler() {
        return (com.vungle.ads.internal.util.j) this.scheduler$delegate.getValue();
    }

    private final SignalManager getSignalManager() {
        return (SignalManager) this.signalManager$delegate.getValue();
    }

    @VisibleForTesting
    public static /* synthetic */ void getSuspendableTimer$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getUserId$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getVungleApiClient$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void h(MRAIDPresenter r0) {
        m133processCommand$lambda7(r0);
    }

    private final void handleWebViewException(VungleError r4, boolean r5, String r6) {
        com.vungle.ads.internal.util.o.Companion.e("MRAIDPresenter", "handleWebViewException: " + r4.getLocalizedMessage() + ", fatal: " + r5 + ", errorMsg: " + r6);
        if (r5 == false) goto L6;
        makeBusError(r4);
        closeView();
        return;
    }

    static /* synthetic */ void handleWebViewException$default(MRAIDPresenter r0, VungleError r1, boolean r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.handleWebViewException(r1, r2, r3);
    }

    @VisibleForTesting
    public static /* synthetic */ void isDestroying$vungle_ads_release$annotations() {
    }

    private final boolean loadMraid(File r8) {
        File r0 = new File(r8.getPath(), "index.html");
        if (r0.exists() == true) goto L6;
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(310, "Fail to load html " + r0.getPath(), this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId());
        return false;
    L6:
        this.adWidget.showWebsite("file://" + r0.getPath());
        return true;
    }

    private final void makeBusError(VungleError r3) {
        com.vungle.ads.internal.presenter.a r0 = this.bus;
        if (r0 == null) goto L6;
        r0.onError(r3, this.placement.getReferenceId());
        return;
    }

    /* JADX INFO: renamed from: prepare$lambda-14, reason: not valid java name */
    private static final void m127prepare$lambda14(MRAIDPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.backEnabled = true;
    }

    /* JADX INFO: renamed from: processCommand$lambda-10, reason: not valid java name */
    private static final void m128processCommand$lambda10(MRAIDPresenter r4, boolean r5, String r6, String r7) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.handleWebViewException(new InternalError(10041, null, 2, null), r5, r6 + " : " + r7);
    }

    /* JADX INFO: renamed from: processCommand$lambda-11, reason: not valid java name */
    private static final void m129processCommand$lambda11(MRAIDPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getSuspendableTimer$vungle_ads_release().reset();
    }

    /* JADX INFO: renamed from: processCommand$lambda-12, reason: not valid java name */
    private static final void m130processCommand$lambda12(MRAIDPresenter r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.vungleWebClient.notifyDiskAvailableSize(r2);
    }

    /* JADX INFO: renamed from: processCommand$lambda-3, reason: not valid java name */
    private static final void m131processCommand$lambda3(MRAIDPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.closeView();
    }

    /* JADX INFO: renamed from: processCommand$lambda-6, reason: not valid java name */
    private static final void m132processCommand$lambda6(MRAIDPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.vungleWebClient.notifyPropertiesChange(true);
    }

    /* JADX INFO: renamed from: processCommand$lambda-7, reason: not valid java name */
    private static final void m133processCommand$lambda7(MRAIDPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.adWidget.setVisibility(0);
    }

    /* JADX INFO: renamed from: processCommand$lambda-9, reason: not valid java name */
    private static final void m134processCommand$lambda9(MRAIDPresenter r10) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        String r6 = r10.placement.getReferenceId();
        String r5 = r10.advertisement.advAppId();
        List r2 = null;
        com.vungle.ads.internal.model.d.b r3 = null;
        com.vungle.ads.internal.model.d.h r0 = new com.vungle.ads.internal.model.d.h(r2, r3, r10.adStartTime, r5, r6, r10.userId, 3, null);
        com.vungle.ads.internal.network.a<Void> r11 = r10.getVungleApiClient$vungle_ads_release().ri(r0);
        if (r11 != null) goto L6;
        com.vungle.ads.internal.util.o.Companion.e("MRAIDPresenter", "Invalid ri call.");
        return;
    L6:
        r11.enqueue(new c());
    }

    private final void recordPlayAssetMetric() {
        if (this.advertisement.getAssetsFullyDownloaded() == false) goto L5;
        Sdk$SDKMetric.SDKMetricType r0 = Sdk$SDKMetric.SDKMetricType.LOCAL_ASSETS_USED;
    L6:
        z0 r2 = new z0(r0);
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, r2, this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId(), null, 16, null);
        return;
    L5:
        r0 = Sdk$SDKMetric.SDKMetricType.REMOTE_ASSETS_USED;
        goto L6
    }

    private final void reportErrorAndCloseAd(VungleError r1) {
        makeBusError(r1);
        closeView();
    }

    public final void detach(@MRAIDAdWidget.AdStopReason int r5) {
        com.vungle.ads.internal.util.o.Companion.d("MRAIDPresenter", "detach()");
        boolean r1 = false;
        if ((r5 & 1) == 0) goto L5;
        boolean r0 = true;
    L7:
        if ((r5 & 2) == 0) goto L9;
        r1 = true;
    L9:
        this.vungleWebClient.setWebViewObserver(null);
        this.vungleWebClient.setMraidDelegate(null);
        if (r0 == true) goto L17;
        if (r1 == false) goto L17;
        if (this.isDestroying.getAndSet(true) == true) goto L17;
        com.vungle.ads.internal.presenter.a r6 = this.bus;
        if (r6 == null) goto L17;
        r6.onNext("end", null, this.placement.getReferenceId());
    L17:
        long r2 = this.omTracker.stop();
        this.adWidget.destroyWebView(r2);
        if (this.heartbeatEnabled == false) goto L21;
        getSuspendableTimer$vungle_ads_release().cancel();
        return;
    L21:
        return;
    L5:
        r0 = false;
        goto L7
    }

    @Nullable
    public final Long getAdStartTime$vungle_ads_release() {
        return this.adStartTime;
    }

    public final boolean getBackEnabled$vungle_ads_release() {
        return this.backEnabled;
    }

    @Nullable
    public final com.vungle.ads.internal.presenter.a getBus() {
        return this.bus;
    }

    @NotNull
    public final ClickCoordinateTracker getClickCoordinateTracker$vungle_ads_release() {
        return (ClickCoordinateTracker) this.clickCoordinateTracker$delegate.getValue();
    }

    public final boolean getHeartbeatEnabled$vungle_ads_release() {
        return this.heartbeatEnabled;
    }

    @NotNull
    public final SuspendableTimer getSuspendableTimer$vungle_ads_release() {
        return (SuspendableTimer) this.suspendableTimer$delegate.getValue();
    }

    @Nullable
    public final String getUserId$vungle_ads_release() {
        return this.userId;
    }

    @NotNull
    public final VungleApiClient getVungleApiClient$vungle_ads_release() {
        return (VungleApiClient) this.vungleApiClient$delegate.getValue();
    }

    public final void handleExit() {
        if (this.backEnabled == false) goto L6;
        this.adWidget.showWebsite("javascript:window.vungle.mraidBridgeExt.requestMRAIDClose()");
        return;
    }

    @NotNull
    public final AtomicBoolean isDestroying$vungle_ads_release() {
        return this.isDestroying;
    }

    @Override // com.vungle.ads.internal.ui.view.b.InterfaceC0699b
    public void onReceivedError(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "errorDesc");
        if (r4 == false) goto L6;
        reportErrorAndCloseAd(new InternalError(10038, null, 2, null));
        return;
    }

    @Override // com.vungle.ads.internal.ui.view.b.InterfaceC0699b
    public void onRenderProcessUnresponsive(@Nullable WebView r7, @Nullable WebViewRenderProcess r8) {
        handleWebViewException$default(this, new InternalError(10032, null, 2, null), true, null, 4, null);
    }

    public final void onViewConfigurationChanged() {
        this.vungleWebClient.notifyPropertiesChange(true);
    }

    public final void onViewTouched(@Nullable MotionEvent r2) {
        if (r2 == null) goto L5;
        getClickCoordinateTracker$vungle_ads_release().trackCoordinate(r2);
        return;
    }

    @Override // com.vungle.ads.internal.ui.view.b.InterfaceC0699b
    public boolean onWebRenderingProcessGone(@Nullable WebView r7, @Nullable Boolean r8) {
        handleWebViewException$default(this, new InternalError(10031, null, 2, null), true, null, 4, null);
        return true;
    }

    public final void prepare() {
        boolean r1 = false;
        this.isDestroying.set(false);
        this.adWidget.linkWebView(this.vungleWebClient);
        AdConfig r0 = this.advertisement.getAdConfig();
        if (r0 == null) goto L11;
        int r2 = r0.getSettings();
        if (r2 <= 0) goto L11;
        if ((r2 & 2) != 2) goto L9;
        boolean r3 = true;
    L10:
        this.backEnabled = r3;
        goto L11
    L9:
        r3 = false;
    L11:
        this.heartbeatEnabled = this.advertisement.heartbeatEnabled();
        AdConfig r4 = this.advertisement.getAdConfig();
        if (r4 == null) goto L14;
        Integer r5 = Integer.valueOf(r4.getAdOrientation());
    L15:
        if (r5 != null) goto L18;
    L20:
        if (r5 != null) goto L23;
    L25:
        int r6 = 4;
    L26:
        this.adWidget.setOrientation(r6);
        this.omTracker.start();
        this.vungleWebClient.setMraidDelegate(this);
        this.vungleWebClient.setErrorHandler(this);
        File r7 = this.advertisement.getAssetDirectory();
        if (r7 != null) goto L29;
    L79:
        AdNotLoadedCantPlay r8 = new AdNotLoadedCantPlay();
    L34:
        reportErrorAndCloseAd(r8);
        return;
    L29:
        if (r7.exists() == false) goto L79;
        if (loadMraid(r7) == true) goto L36;
        r8 = new AdNotLoadedCantPlay();
        goto L34
    L36:
        this.adStartTime = Long.valueOf(System.currentTimeMillis());
        o r9 = this.presenterDelegate;
        if (r9 == null) goto L39;
        String r10 = r9.getUserId();
    L40:
        this.userId = r10;
        o r11 = this.presenterDelegate;
        if (r11 == null) goto L44;
        String r12 = r11.getAlertTitleText();
        if (r12 == null) goto L44;
    L45:
        o r13 = this.presenterDelegate;
        if (r13 == null) goto L49;
        String r14 = r13.getAlertBodyText();
        if (r14 == null) goto L49;
    L50:
        o r15 = this.presenterDelegate;
        if (r15 == null) goto L54;
        String r16 = r15.getAlertContinueButtonText();
        if (r16 == null) goto L54;
    L55:
        o r17 = this.presenterDelegate;
        if (r17 == null) goto L59;
        String r18 = r17.getAlertCloseButtonText();
        if (r18 == null) goto L59;
    L60:
        this.advertisement.setIncentivizedText(r12, r14, r16, r18);
        ConfigManager r19 = ConfigManager.INSTANCE;
        if (r19.getGDPRIsCountryDataProtected() == true) goto L63;
    L65:
        this.vungleWebClient.setConsentStatus(r1, r19.getGDPRConsentTitle(), r19.getGDPRConsentMessage(), r19.getGDPRButtonAccept(), r19.getGDPRButtonDeny());
        if (r1 == false) goto L68;
        com.vungle.ads.internal.privacy.a.INSTANCE.updateGdprConsent("opted_out_by_timeout", "vungle_modal", "");
    L68:
        int r20 = this.advertisement.getShowCloseDelay(Boolean.valueOf(this.placement.isRewardedVideo()));
        if (r20 <= 0) goto L71;
        getScheduler().schedule(new d(this), r20);
    L72:
        com.vungle.ads.internal.presenter.a r21 = this.bus;
        if (r21 == null) goto L76;
        r21.onNext("start", null, this.placement.getReferenceId());
    L76:
        if (this.heartbeatEnabled == false) goto L80;
        getSuspendableTimer$vungle_ads_release().start();
        return;
    L80:
        return;
    L71:
        this.backEnabled = true;
        goto L72
    L63:
        if (Intrinsics.c("unknown", com.vungle.ads.internal.privacy.a.INSTANCE.getConsentStatus()) == false) goto L65;
        r1 = true;
    L59:
        r18 = "";
    L54:
        r16 = "";
    L49:
        r14 = "";
    L44:
        r12 = "";
        goto L45
    L39:
        r10 = null;
        goto L40
    L23:
        if (r5.intValue() != 1) goto L25;
        r6 = 6;
        goto L26
    L18:
        if (r5.intValue() != 0) goto L20;
        r6 = 7;
        goto L26
    L14:
        r5 = null;
        goto L15
    }

    @Override // com.vungle.ads.internal.ui.view.b.a
    public boolean processCommand(@NotNull String r22, @NotNull JsonObject r23) {
        Intrinsics.checkNotNullParameter(r22, "command");
        Intrinsics.checkNotNullParameter(r23, "arguments");
        Handler r3 = new Handler(Looper.getMainLooper());
        boolean r10 = false;
        String r11 = null;
        switch(r22.hashCode()) {
            case -1912374177: goto L183;
            case -1422950858: goto L179;
            case -735200587: goto L146;
            case -660787472: goto L137;
            case -511324706: goto L116;
            case -418575596: goto L91;
            case -348095344: goto L87;
            case 3417674: goto L84;
            case 3566511: goto L66;
            case 94756344: goto L61;
            case 96784904: goto L52;
            case 133423073: goto L35;
            case 592314818: goto L24;
            case 1496446614: goto L17;
            case 1614272768: goto L13;
            case 1850430989: goto L6;
            default: goto L196;
        };
    L196:
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(311, "Unknown MRAID Command: " + r22, this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId());
        com.vungle.ads.internal.util.o.Companion.w("MRAIDPresenter", "processCommand# Unknown MRAID Command: " + r22);
        return true;
    L6:
        if (r22.equals("creativeHeartbeat") == false) goto L196;
        if (this.heartbeatEnabled == false) goto L11;
        r3.post(new j(this));
    L11:
        return true;
    L13:
        if (r22.equals("useCustomClose") == false) goto L196;
        return true;
    L17:
        if (r22.equals("getAvailableDiskSpace") == false) goto L196;
        File r1 = this.adWidget.getContext().getNoBackupFilesDir();     // Catch: Exception -> L21
        p r2 = getPathProvider();     // Catch: Exception -> L21
        String r4 = r1.getPath();     // Catch: Exception -> L21
        Intrinsics.checkNotNullExpressionValue(r4, "dir.path");     // Catch: Exception -> L21
        final long r5 = r2.getAvailableBytes(r4);     // Catch: Exception -> L21
        r3.post(new k(this, r5));     // Catch: Exception -> L21
    L22:
        return true;
    L21:
        com.vungle.ads.internal.util.o.Companion.e("MRAIDPresenter", "Failed to get available disk space");
        goto L22
    L24:
        if (r22.equals("updateSignals") == false) goto L196;
        String r6 = com.vungle.ads.internal.util.n.INSTANCE.getContentStringValue(r23, "signals");
        if (r6 != null) goto L29;
    L30:
        r10 = true;
    L31:
        if (r10 == true) goto L33;
        getSignalManager().updateTemplateSignals(r6);
    L33:
        return true;
    L29:
        if (r6.length() != 0) goto L31;
    L35:
        if (r22.equals("setOrientationProperties") == false) goto L196;
        String r7 = com.vungle.ads.internal.util.n.INSTANCE.getContentStringValue(r23, "forceOrientation");
        if (r7 != null) goto L40;
    L41:
        r10 = true;
    L42:
        if (r10 == true) goto L50;
        Locale r8 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r8, "ENGLISH");
        String r9 = r7.toLowerCase(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase(locale)");
        if (Intrinsics.c(r9, "landscape") == false) goto L48;
        MRAIDAdWidget r12 = this.adWidget;
        int r13 = 6;
    L46:
        r12.setOrientation(r13);
        goto L50
    L48:
        if (Intrinsics.c(r9, "portrait") == false) goto L50;
        r12 = this.adWidget;
        r13 = 7;
    L50:
        return true;
    L40:
        if (r7.length() != 0) goto L42;
    L52:
        if (r22.equals("error") == false) goto L196;
        com.vungle.ads.internal.util.n r14 = com.vungle.ads.internal.util.n.INSTANCE;
        final String r15 = r14.getContentStringValue(r23, "code");
        final boolean r16 = Boolean.parseBoolean(r14.getContentStringValue(r23, "fatal"));
        final String r17 = r14.getContentStringValue(r23, "errorMessage");
        if (r16 == false) goto L57;
        int r18 = 317;
    L58:
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(r18, r15 + " : " + r17, this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId());
        s.INSTANCE.runOnUiThread(new i(this, r16, r15, r17));
        return true;
    L57:
        r18 = 301;
        goto L58
    L61:
        if (r22.equals("close") == false) goto L196;
        r3.post(new e(this));
        return true;
    L66:
        if (r22.equals("tpat") == false) goto L196;
        String r19 = com.vungle.ads.internal.util.n.INSTANCE.getContentStringValue(r23, "event");
        if (r19 != null) goto L71;
    L72:
        r10 = true;
    L73:
        if (r10 == false) goto L76;
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(129, "Empty tpat key", this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId());
        return true;
    L76:
        com.vungle.ads.internal.network.g r20 = new com.vungle.ads.internal.network.g(getVungleApiClient$vungle_ads_release(), this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId(), getExecutors().getIoExecutor(), getPathProvider(), getSignalManager());
        if (Intrinsics.c(r19, "checkpoint.0") == false) goto L79;
        List<String> r21 = this.advertisement.getTpatUrls(r19, this.platform.getCarrierName(), String.valueOf(this.platform.getVolumeLevel()));
    L80:
        if (r21 == null) goto L82;
        r20.sendTpats(r21, this.executor);
    L82:
        return true;
    L79:
        r21 = com.vungle.ads.internal.model.a.getTpatUrls$default(this.advertisement, r19, null, null, 6, null);
        goto L80
    L71:
        if (r19.length() != 0) goto L73;
    L84:
        if (r22.equals("open") == false) goto L196;
    L93:
        com.vungle.ads.internal.model.a.c r24 = this.advertisement.adUnit();
        if (r24 == null) goto L96;
        r11 = r24.getDeeplinkUrl();
    L96:
        String r25 = com.vungle.ads.internal.util.n.INSTANCE.getContentStringValue(r23, RemoteMessageConst.Notification.URL);
        if (r11 != null) goto L99;
    L102:
        boolean r26 = true;
    L103:
        if (r26 == false) goto L110;
        if (r25 != null) goto L106;
    L107:
        r10 = true;
    L108:
        if (r10 == false) goto L110;
        com.vungle.ads.internal.util.o.Companion.e("MRAIDPresenter", "CTA destination URL is not configured properly");
    L111:
        com.vungle.ads.internal.presenter.a r27 = this.bus;
        if (r27 == null) goto L114;
        r27.onNext("open", "adClick", this.placement.getReferenceId());
    L114:
        return true;
    L106:
        if (r25.length() != 0) goto L108;
    L110:
        Context r28 = this.adWidget.getContext();
        Intrinsics.checkNotNullExpressionValue(r28, "adWidget.context");
        com.vungle.ads.internal.util.e.launch(r11, r25, r28, new com.vungle.ads.internal.ui.b(this.bus, this.placement.getReferenceId()), new b(this));
        goto L111
    L99:
        if (r11.length() == 0) goto L102;
        r26 = false;
        goto L103
    L87:
        if (r22.equals("useCustomPrivacy") == false) goto L196;
        return true;
    L91:
        if (r22.equals("openNonMraid") == true) goto L93;
    L116:
        if (r22.equals("openPrivacy") == false) goto L196;
        String r29 = com.vungle.ads.internal.util.n.INSTANCE.getContentStringValue(r23, RemoteMessageConst.Notification.URL);
        if (r29 != null) goto L121;
    L122:
        r10 = true;
    L123:
        if (r10 == true) goto L132;
        if (com.vungle.ads.internal.util.i.INSTANCE.isValidUrl(r29) == false) goto L132;
        Context r30 = this.adWidget.getContext();
        Intrinsics.checkNotNullExpressionValue(r30, "adWidget.context");
        if (com.vungle.ads.internal.util.e.launch(null, r29, r30, new com.vungle.ads.internal.ui.b(this.bus, this.placement.getReferenceId()), null) == true) goto L130;
        new PrivacyUrlError(r29).logErrorNoReturnValue$vungle_ads_release();
    L130:
        return true;
    L132:
        if (r29 != null) goto L134;
        r29 = "nonePrivacyUrl";
    L134:
        new PrivacyUrlError(r29).setPlacementId$vungle_ads_release(this.placement.getReferenceId()).setCreativeId$vungle_ads_release(this.advertisement.getCreativeId()).setEventId$vungle_ads_release(this.advertisement.eventId()).logErrorNoReturnValue$vungle_ads_release();
        return true;
    L121:
        if (r29.length() != 0) goto L123;
    L137:
        if (r22.equals("consentAction") == false) goto L196;
        String r31 = com.vungle.ads.internal.util.n.INSTANCE.getContentStringValue(r23, "event");
        PrivacyConsent r32 = PrivacyConsent.OPT_OUT;
        if (Intrinsics.c(r31, r32.getValue()) == false) goto L142;
        String r33 = r32.getValue();
    L143:
        com.vungle.ads.internal.privacy.a.INSTANCE.updateGdprConsent(r33, "vungle_modal", null);
        return true;
    L142:
        r33 = PrivacyConsent.OPT_IN.getValue();
        goto L143
    L146:
        if (r22.equals("actionWithValue") == false) goto L196;
        com.vungle.ads.internal.util.n r34 = com.vungle.ads.internal.util.n.INSTANCE;
        String r35 = r34.getContentStringValue(r23, "event");
        String r36 = r34.getContentStringValue(r23, "value");
        if (Intrinsics.c(r35, "videoViewed") == false) goto L174;
        if (r36 != null) goto L198;
    L155:
        float r37 = 0.0f;
    L156:
        com.vungle.ads.internal.presenter.a r38 = this.bus;
        if (r38 == null) goto L174;
        if (r37 <= 0.0f) goto L174;
        if (this.adViewed == true) goto L174;
        this.adViewed = true;
        if (r38 == null) goto L165;
        r38.onNext("adViewed", null, this.placement.getReferenceId());
    L165:
        BidPayload r39 = this.bidPayload;
        if (r39 == null) goto L174;
        com.vungle.ads.internal.network.g r40 = new com.vungle.ads.internal.network.g(getVungleApiClient$vungle_ads_release(), this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId(), getExecutors().getIoExecutor(), getPathProvider(), getSignalManager());
        List<String> r41 = r39.getImpression();
        if (r41 == null) goto L174;
        Iterator<T> r42 = r41.iterator();
    L171:
        if (r42.hasNext() == false) goto L174;
        r40.sendTpat((String) r42.next(), this.executor);
        goto L171
    L198:
        r37 = Float.parseFloat(r36);     // Catch: NumberFormatException -> L154
    L154:
        com.vungle.ads.internal.util.o.Companion.e("MRAIDPresenter", "value for videoViewed is null !");
    L174:
        if (Intrinsics.c(r35, "videoLength") == false) goto L176;
        r3.post(new f(this));
    L176:
        r3.post(new g(this));
        return true;
    L179:
        if (r22.equals("action") == false) goto L196;
        return true;
    L183:
        if (r22.equals("successfulView") == false) goto L196;
        com.vungle.ads.internal.presenter.a r43 = this.bus;
        if (r43 == null) goto L189;
        r43.onNext("successfulView", null, this.placement.getReferenceId());
    L189:
        if (this.placement.isRewardedVideo() == true) goto L191;
    L195:
        return true;
    L191:
        if (ConfigManager.INSTANCE.isReportIncentivizedEnabled() == false) goto L195;
        if (this.sendReportIncentivized.getAndSet(true) == true) goto L195;
        this.executor.execute(new h(this));
        goto L195
    }

    public final void setAdStartTime$vungle_ads_release(@Nullable Long r1) {
        this.adStartTime = r1;
    }

    public final void setAdVisibility(boolean r2) {
        this.vungleWebClient.setAdVisibility(r2);
    }

    public final void setBackEnabled$vungle_ads_release(boolean r1) {
        this.backEnabled = r1;
    }

    public final void setBus(@Nullable com.vungle.ads.internal.presenter.a r1) {
        this.bus = r1;
    }

    public final void setEventListener(@Nullable com.vungle.ads.internal.presenter.a r1) {
        this.bus = r1;
    }

    public final void setHeartbeatEnabled$vungle_ads_release(boolean r1) {
        this.heartbeatEnabled = r1;
    }

    public final void setPresenterDelegate$vungle_ads_release(@Nullable o r1) {
        this.presenterDelegate = r1;
    }

    public final void setUserId$vungle_ads_release(@Nullable String r1) {
        this.userId = r1;
    }

    public final void start() {
        com.vungle.ads.internal.util.o.Companion.d("MRAIDPresenter", "start()");
        this.adWidget.resumeWeb();
        setAdVisibility(true);
        if (this.advertisement.adLoadOptimizationEnabled() == false) goto L6;
        recordPlayAssetMetric();
        return;
    }

    public final void stop() {
        com.vungle.ads.internal.util.o.Companion.d("MRAIDPresenter", "stop()");
        this.adWidget.pauseWeb();
        setAdVisibility(false);
    }
}
