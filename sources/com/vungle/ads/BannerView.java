package com.vungle.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.ui.view.MRAIDAdWidget;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
@Metadata
public final class BannerView extends RelativeLayout {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private MRAIDAdWidget adWidget;

    @NotNull
    private final com.vungle.ads.internal.model.a advertisement;
    private int calculatedPixelHeight;
    private int calculatedPixelWidth;

    @NotNull
    private final AtomicBoolean destroyed;

    @Nullable
    private com.vungle.ads.internal.ui.f imageView;

    @NotNull
    private final kotlin.j impressionTracker$delegate;
    private boolean isOnImpressionCalled;

    @NotNull
    private final com.vungle.ads.internal.model.i placement;

    @Nullable
    private MRAIDPresenter presenter;

    @NotNull
    private final AtomicBoolean presenterStarted;

    @Metadata
    public static final class a implements MRAIDAdWidget.a {
        final /* synthetic */ BannerView this$0;

        a(BannerView r1) {
            this.this$0 = r1;
        }

        @Override // com.vungle.ads.internal.ui.view.MRAIDAdWidget.a
        public void close() {
            this.this$0.finishAdInternal(false);
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class c extends com.vungle.ads.internal.presenter.a {
        c(com.vungle.ads.internal.presenter.b r1, com.vungle.ads.internal.model.i r2) {
            super(r1, r2);
        }
    }

    static {
        Companion = new b(null);
    }

    public BannerView(@NotNull final Context r21, @NotNull com.vungle.ads.internal.model.i r22, @NotNull com.vungle.ads.internal.model.a r23, @NotNull b1 r24, @NotNull AdConfig r25, @NotNull com.vungle.ads.internal.presenter.b r26, @Nullable BidPayload r27) throws InstantiationException {
        Intrinsics.checkNotNullParameter(r21, "context");
        Intrinsics.checkNotNullParameter(r22, "placement");
        Intrinsics.checkNotNullParameter(r23, "advertisement");
        Intrinsics.checkNotNullParameter(r24, "adSize");
        Intrinsics.checkNotNullParameter(r25, "adConfig");
        Intrinsics.checkNotNullParameter(r26, "adPlayCallback");
        super(r21);
        this.placement = r22;
        this.advertisement = r23;
        boolean r5 = false;
        this.destroyed = new AtomicBoolean(false);
        this.presenterStarted = new AtomicBoolean(false);
        this.impressionTracker$delegate = kotlin.k.b(new BannerView$impressionTracker$2(r21));
        com.vungle.ads.internal.util.t r3 = com.vungle.ads.internal.util.t.INSTANCE;
        this.calculatedPixelHeight = r3.dpToPixels(r21, r24.getHeight());
        this.calculatedPixelWidth = r3.dpToPixels(r21, r24.getWidth());
        c r13 = new c(r26, r22);
        MRAIDAdWidget r14 = new MRAIDAdWidget(r21);     // Catch: InstantiationException -> L13
        this.adWidget = r14;
        r14.setCloseDelegate(new a(this));
        ServiceLocator.Companion r2 = ServiceLocator.Companion;
        LazyThreadSafetyMode r4 = LazyThreadSafetyMode.SYNCHRONIZED;
        kotlin.j r15 = kotlin.k.a(r4, new BannerView$special$$inlined$inject$1(r21));
        com.vungle.ads.internal.omsdk.c.b r6 = m43_init_$lambda4(kotlin.k.a(r4, new BannerView$special$$inlined$inject$2(r21)));
        if (ConfigManager.INSTANCE.omEnabled() == true) goto L7;
    L9:
        com.vungle.ads.internal.omsdk.c r9 = r6.make(r5);
        kotlin.j r16 = kotlin.k.a(r4, new BannerView$special$$inlined$inject$3(r21));
        com.vungle.ads.internal.ui.e r8 = new com.vungle.ads.internal.ui.e(r23, r22, m42_init_$lambda3(r15).getOffloadExecutor(), null, m44_init_$lambda5(r16), 8, null);
        r8.setWebViewObserver(r9);
        MRAIDPresenter r10 = new MRAIDPresenter(r14, r23, r22, r8, m42_init_$lambda3(r15).getJobExecutor(), r9, r27, m44_init_$lambda5(r16));
        r10.setEventListener(r13);
        this.presenter = r10;
        String r7 = r25.getWatermark$vungle_ads_release();
        if (r7 == null) goto L18;
        this.imageView = new com.vungle.ads.internal.ui.f(r21, r7);
        return;
    L18:
        return;
    L7:
        if (r23.omEnabled() == false) goto L9;
        r5 = true;
    L13:
        e = move-exception;
        AdCantPlayWithoutWebView r11 = new AdCantPlayWithoutWebView();
        r11.setPlacementId$vungle_ads_release(this.placement.getReferenceId());
        r11.setEventId$vungle_ads_release(this.advertisement.eventId());
        r11.setCreativeId$vungle_ads_release(this.advertisement.getCreativeId());
        r13.onError(r11.logError$vungle_ads_release(), this.placement.getReferenceId());
        throw e;
    }

    /* JADX INFO: renamed from: _init_$lambda-3, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.a m42_init_$lambda3(kotlin.j<? extends com.vungle.ads.internal.executor.a> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: _init_$lambda-4, reason: not valid java name */
    private static final com.vungle.ads.internal.omsdk.c.b m43_init_$lambda4(kotlin.j<com.vungle.ads.internal.omsdk.c.b> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: _init_$lambda-5, reason: not valid java name */
    private static final com.vungle.ads.internal.platform.d m44_init_$lambda5(kotlin.j<? extends com.vungle.ads.internal.platform.d> r0) {
        return r0.getValue();
    }

    public static /* synthetic */ void a(BannerView r0, View r1) {
        m45onAttachedToWindow$lambda0(r0, r1);
    }

    private final void checkHardwareAcceleration() {
        com.vungle.ads.internal.util.o.Companion.w("BannerView", "hardwareAccelerated = " + isHardwareAccelerated());
        if (isHardwareAccelerated() == true) goto L6;
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, Sdk$SDKMetric.SDKMetricType.HARDWARE_ACCELERATE_DISABLED, 0, this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId(), null, 34, null);
        return;
    }

    private final com.vungle.ads.internal.e getImpressionTracker() {
        return (com.vungle.ads.internal.e) this.impressionTracker$delegate.getValue();
    }

    /* JADX INFO: renamed from: onAttachedToWindow$lambda-0, reason: not valid java name */
    private static final void m45onAttachedToWindow$lambda0(BannerView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.vungle.ads.internal.util.o.Companion.d("BannerView", "ImpressionTracker checked the banner view become visible.");
        r2.isOnImpressionCalled = true;
        r2.checkHardwareAcceleration();
        MRAIDPresenter r4 = r2.presenter;
        if (r4 == null) goto L6;
        r4.start();
        return;
    }

    private final void renderAd() {
        MRAIDAdWidget r0 = this.adWidget;
        if (r0 == null) goto L14;
        if (r0 == null) goto L6;
        ViewParent r1 = r0.getParent();
    L8:
        if (Intrinsics.c(r1, this) == true) goto L14;
        addView(this.adWidget, this.calculatedPixelWidth, this.calculatedPixelHeight);
        com.vungle.ads.internal.ui.f r2 = this.imageView;
        if (r2 == null) goto L14;
        addView(r2, this.calculatedPixelWidth, this.calculatedPixelHeight);
        com.vungle.ads.internal.ui.f r3 = this.imageView;
        if (r3 == null) goto L14;
        r3.bringToFront();
        goto L14
    L6:
        r1 = null;
    L14:
        ViewGroup.LayoutParams r4 = getLayoutParams();
        if (r4 == null) goto L18;
        r4.height = this.calculatedPixelHeight;
        r4.width = this.calculatedPixelWidth;
        requestLayout();
        return;
    }

    private final void setAdVisibility(boolean r2) {
        if (this.isOnImpressionCalled == true) goto L6;
        return;
    L6:
        if (this.destroyed.get() == true) goto L11;
        MRAIDPresenter r0 = this.presenter;
        if (r0 == null) goto L12;
        r0.setAdVisibility(r2);
        return;
    L12:
        return;
    }

    public final void finishAdInternal(boolean r4) {
        if (this.destroyed.get() == false) goto L5;
        return;
    L5:
        this.destroyed.set(true);
        if (r4 == false) goto L8;
        int r5 = 4;
    L9:
        int r6 = r5 | 2;
        MRAIDPresenter r0 = this.presenter;
        if (r0 == null) goto L12;
        r0.stop();
    L12:
        MRAIDPresenter r1 = this.presenter;
        if (r1 == null) goto L15;
        r1.detach(r6);
    L15:
        getImpressionTracker().destroy();
        ViewParent r7 = getParent();     // Catch: Exception -> L23
        if (r7 != null) goto L19;
    L21:
        removeAllViews();     // Catch: Exception -> L23
        return;
    L19:
        if ((r7 instanceof ViewGroup) == false) goto L21;
        ((ViewGroup) r7).removeView(this);     // Catch: Exception -> L23
    L23:
        e = move-exception;
        com.vungle.ads.internal.util.o.Companion.d("BannerView", "Removing webView error: " + e);
        return;
    L8:
        r5 = 0;
        goto L9
    }

    @NotNull
    public final com.vungle.ads.internal.model.a getAdvertisement() {
        return this.advertisement;
    }

    @NotNull
    public final com.vungle.ads.internal.model.i getPlacement() {
        return this.placement;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.vungle.ads.internal.util.o.Companion.d("BannerView", "onAttachedToWindow()");
        if (this.presenterStarted.getAndSet(true) == true) goto L8;
        MRAIDPresenter r0 = this.presenter;
        if (r0 == null) goto L7;
        r0.prepare();
    L7:
        getImpressionTracker().addView(this, new o(this));
    L8:
        renderAd();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r1) {
        super.onWindowVisibilityChanged(r1);
        if (r1 != 0) goto L5;
        boolean r2 = true;
    L6:
        setAdVisibility(r2);
        return;
    L5:
        r2 = false;
        goto L6
    }
}
