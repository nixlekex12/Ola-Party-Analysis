package com.vungle.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.ui.view.MediaView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class NativeAd extends BaseAd {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private MediaView adContentView;

    @Nullable
    private ImageView adIconView;
    private int adOptionsPosition;

    @NotNull
    private NativeAdOptionsView adOptionsView;

    @NotNull
    private final b adPlayCallback;

    @Nullable
    private FrameLayout adRootView;

    @Nullable
    private Collection<? extends View> clickableViews;

    @NotNull
    private final kotlin.j executors$delegate;

    @NotNull
    private final kotlin.j imageLoader$delegate;

    @NotNull
    private final kotlin.j impressionTracker$delegate;

    @Nullable
    private Map<String, String> nativeAdAssetMap;

    @Nullable
    private NativeAdPresenter presenter;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata
    public @interface AdOptionsPosition {
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements com.vungle.ads.internal.presenter.b {
        final /* synthetic */ String $placementId;
        final /* synthetic */ NativeAd this$0;

        b(NativeAd r1, String r2) {
            this.this$0 = r1;
            this.$placementId = r2;
        }

        public static /* synthetic */ void a(NativeAd r0) {
            m52onAdClick$lambda3(r0);
        }

        public static /* synthetic */ void b(NativeAd r0, VungleError r1) {
            m57onFailure$lambda5(r0, r1);
        }

        public static /* synthetic */ void c(NativeAd r0) {
            m53onAdEnd$lambda2(r0);
        }

        public static /* synthetic */ void d(NativeAd r0) {
            m54onAdImpression$lambda1(r0);
        }

        public static /* synthetic */ void e(NativeAd r0) {
            m56onAdStart$lambda0(r0);
        }

        public static /* synthetic */ void f(NativeAd r0) {
            m55onAdLeftApplication$lambda4(r0);
        }

        /* JADX INFO: renamed from: onAdClick$lambda-3, reason: not valid java name */
        private static final void m52onAdClick$lambda3(NativeAd r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdClicked(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdEnd$lambda-2, reason: not valid java name */
        private static final void m53onAdEnd$lambda2(NativeAd r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdEnd(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdImpression$lambda-1, reason: not valid java name */
        private static final void m54onAdImpression$lambda1(NativeAd r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdImpression(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdLeftApplication$lambda-4, reason: not valid java name */
        private static final void m55onAdLeftApplication$lambda4(NativeAd r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdLeftApplication(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdStart$lambda-0, reason: not valid java name */
        private static final void m56onAdStart$lambda0(NativeAd r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdStart(r1);
            return;
        }

        /* JADX INFO: renamed from: onFailure$lambda-5, reason: not valid java name */
        private static final void m57onFailure$lambda5(NativeAd r1, VungleError r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$error");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdFailedToPlay(r1, r2);
            return;
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdClick(@Nullable String r9) {
            com.vungle.ads.internal.util.s r10 = com.vungle.ads.internal.util.s.INSTANCE;
            final NativeAd r0 = this.this$0;
            r10.runOnUiThread(new m0(r0));
            this.this$0.getDisplayToClickMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getDisplayToClickMetric$vungle_ads_release(), this.$placementId, this.this$0.getCreativeId(), this.this$0.getEventId(), null, 16, null);
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdEnd(@Nullable String r3) {
            this.this$0.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.FINISHED);
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final NativeAd r0 = this.this$0;
            r4.runOnUiThread(new q0(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdImpression(@Nullable String r9) {
            com.vungle.ads.internal.util.s r10 = com.vungle.ads.internal.util.s.INSTANCE;
            final NativeAd r0 = this.this$0;
            r10.runOnUiThread(new r0(r0));
            this.this$0.getShowToDisplayMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getShowToDisplayMetric$vungle_ads_release(), this.$placementId, this.this$0.getCreativeId(), this.this$0.getEventId(), null, 16, null);
            this.this$0.getDisplayToClickMetric$vungle_ads_release().markStart();
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdLeftApplication(@Nullable String r3) {
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final NativeAd r0 = this.this$0;
            r4.runOnUiThread(new p0(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdRewarded(@Nullable String r1) {
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdStart(@Nullable String r3) {
            this.this$0.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.PLAYING);
            this.this$0.getSignalManager$vungle_ads_release().increaseSessionDepthCounter();
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final NativeAd r0 = this.this$0;
            r4.runOnUiThread(new n0(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onFailure(@NotNull final VungleError r4) {
            Intrinsics.checkNotNullParameter(r4, "error");
            this.this$0.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
            com.vungle.ads.internal.util.s r0 = com.vungle.ads.internal.util.s.INSTANCE;
            final NativeAd r1 = this.this$0;
            r0.runOnUiThread(new o0(r1, r4));
        }
    }

    /* JADX INFO: renamed from: com.vungle.ads.NativeAd$displayImage$1, reason: invalid class name */
    @Metadata
    static final class AnonymousClass1 extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ ImageView $imageView;

        AnonymousClass1(ImageView r1) {
            this.$imageView = r1;
            super(1);
        }

        public static /* synthetic */ void a(ImageView r0, Bitmap r1) {
            m58invoke$lambda0(r0, r1);
        }

        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        private static final void m58invoke$lambda0(ImageView r1, Bitmap r2) {
            Intrinsics.checkNotNullParameter(r2, "$it");
            r1.setImageBitmap(r2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull final Bitmap r4) {
            Intrinsics.checkNotNullParameter(r4, "it");
            final ImageView r0 = this.$imageView;
            if (r0 == null) goto L6;
            com.vungle.ads.internal.util.s.INSTANCE.runOnUiThread(new s0(r0, r4));
            return;
        }
    }

    static {
        Companion = new a(null);
    }

    public NativeAd(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        this(r2, r3, new AdConfig());
    }

    private NativeAd(final Context r2, String r3, AdConfig r4) {
        super(r2, r3, r4);
        this.imageLoader$delegate = kotlin.k.b(new NativeAd$imageLoader$2(this));
        ServiceLocator.Companion r5 = ServiceLocator.Companion;
        this.executors$delegate = kotlin.k.a(LazyThreadSafetyMode.SYNCHRONIZED, new NativeAd$special$$inlined$inject$1(r2));
        this.impressionTracker$delegate = kotlin.k.b(new NativeAd$impressionTracker$2(r2));
        this.adOptionsPosition = 1;
        this.adOptionsView = new NativeAdOptionsView(r2);
        this.adPlayCallback = new b(this, r3);
    }

    public static final /* synthetic */ com.vungle.ads.internal.executor.a access$getExecutors(NativeAd r0) {
        return r0.getExecutors();
    }

    public static /* synthetic */ void c(NativeAd r0, View r1) {
        m51registerViewForInteraction$lambda5(r0, r1);
    }

    public static /* synthetic */ void d(NativeAd r0, View r1) {
        m50registerViewForInteraction$lambda4$lambda3(r0, r1);
    }

    private final void displayImage(String r3, ImageView r4) {
        getImageLoader().displayImage(r3, new AnonymousClass1(r4));
    }

    public static /* synthetic */ void e(NativeAd r0, View r1) {
        m49registerViewForInteraction$lambda2(r0, r1);
    }

    @AdOptionsPosition
    public static /* synthetic */ void getAdOptionsPosition$annotations() {
    }

    private final com.vungle.ads.internal.executor.a getExecutors() {
        return (com.vungle.ads.internal.executor.a) this.executors$delegate.getValue();
    }

    private final com.vungle.ads.internal.util.l getImageLoader() {
        return (com.vungle.ads.internal.util.l) this.imageLoader$delegate.getValue();
    }

    private final com.vungle.ads.internal.e getImpressionTracker() {
        return (com.vungle.ads.internal.e) this.impressionTracker$delegate.getValue();
    }

    private final String getMainImagePath() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("MAIN_IMAGE");
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    /* JADX INFO: renamed from: registerViewForInteraction$lambda-1, reason: not valid java name */
    private static final com.vungle.ads.internal.platform.d m48registerViewForInteraction$lambda1(kotlin.j<? extends com.vungle.ads.internal.platform.d> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: registerViewForInteraction$lambda-2, reason: not valid java name */
    private static final void m49registerViewForInteraction$lambda2(NativeAd r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        NativeAdPresenter r3 = r1.presenter;
        if (r3 == null) goto L6;
        r3.processCommand("openPrivacy", r1.getPrivacyUrl$vungle_ads_release());
        return;
    }

    /* JADX INFO: renamed from: registerViewForInteraction$lambda-4$lambda-3, reason: not valid java name */
    private static final void m50registerViewForInteraction$lambda4$lambda3(NativeAd r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        NativeAdPresenter r3 = r1.presenter;
        if (r3 == null) goto L6;
        r3.processCommand("download", r1.getCtaUrl$vungle_ads_release());
        return;
    }

    /* JADX INFO: renamed from: registerViewForInteraction$lambda-5, reason: not valid java name */
    private static final void m51registerViewForInteraction$lambda5(NativeAd r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        NativeAdPresenter r5 = r3.presenter;
        if (r5 == null) goto L5;
        NativeAdPresenter.processCommand$default(r5, "videoViewed", null, 2, null);
    L5:
        NativeAdPresenter r6 = r3.presenter;
        if (r6 == null) goto L8;
        r6.processCommand("tpat", "checkpoint.0");
    L8:
        NativeAdPresenter r7 = r3.presenter;
        if (r7 == null) goto L12;
        r7.onImpression();
        return;
    }

    @Override // com.vungle.ads.BaseAd
    public /* bridge */ /* synthetic */ AdInternal constructAdInternal$vungle_ads_release(Context r1) {
        return constructAdInternal$vungle_ads_release(r1);
    }

    @Override // com.vungle.ads.BaseAd
    @NotNull
    public t0 constructAdInternal$vungle_ads_release(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new t0(r2);
    }

    @NotNull
    public final String getAdBodyText() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("APP_DESCRIPTION");
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @NotNull
    public final String getAdCallToActionText() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("CTA_BUTTON_TEXT");
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    public final int getAdOptionsPosition() {
        return this.adOptionsPosition;
    }

    @NotNull
    public final String getAdSponsoredText() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("SPONSORED_BY");
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @Nullable
    public final Double getAdStarRating() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("APP_RATING_VALUE");
        if (r1 == null) goto L6;
    L8:
        if (TextUtils.isEmpty(r1) == true) goto L15;
        return Double.valueOf(r1);
    L16:
        return null;
    L15:
        return null;
    L6:
        r1 = "";
        goto L8
    }

    @NotNull
    public final String getAdTitle() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("APP_NAME");
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @NotNull
    public final String getAppIcon() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("APP_ICON");
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @NotNull
    public final String getCtaUrl$vungle_ads_release() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("CTA_BUTTON_URL");
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @NotNull
    public final String getPrivacyIconUrl$vungle_ads_release() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("VUNGLE_PRIVACY_ICON_URL");
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @NotNull
    public final String getPrivacyUrl$vungle_ads_release() {
        Map<String, String> r0 = this.nativeAdAssetMap;
        if (r0 == null) goto L6;
        String r1 = r0.get("VUNGLE_PRIVACY_URL");
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    public final boolean hasCallToAction() {
        if (getCtaUrl$vungle_ads_release().length() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.vungle.ads.BaseAd
    public void onAdLoaded$vungle_ads_release(@NotNull com.vungle.ads.internal.model.a r2) {
        Intrinsics.checkNotNullParameter(r2, "advertisement");
        super.onAdLoaded$vungle_ads_release(r2);
        this.nativeAdAssetMap = r2.getMRAIDArgsInMap();
    }

    public final void performCTA() {
        NativeAdPresenter r0 = this.presenter;
        if (r0 == null) goto L6;
        r0.processCommand("download", getCtaUrl$vungle_ads_release());
        return;
    }

    public final void registerViewForInteraction(@NotNull FrameLayout r10, @NotNull MediaView r11, @Nullable ImageView r12, @Nullable Collection<? extends View> r13) {
        Intrinsics.checkNotNullParameter(r10, "rootView");
        Intrinsics.checkNotNullParameter(r11, "mediaView");
        AnalyticsClient r0 = AnalyticsClient.INSTANCE;
        AnalyticsClient.logMetric$vungle_ads_release$default(r0, new z0(Sdk$SDKMetric.SDKMetricType.PLAY_AD_API), getPlacementId(), getCreativeId(), getEventId(), null, 16, null);
        VungleError r1 = getAdInternal$vungle_ads_release().canPlayAd(true);
        if (r1 != null) goto L5;
        getResponseToShowMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(r0, getResponseToShowMetric$vungle_ads_release(), getPlacementId(), getCreativeId(), getEventId(), null, 16, null);
        getShowToDisplayMetric$vungle_ads_release().markStart();
        this.adRootView = r10;
        this.adContentView = r11;
        this.adIconView = r12;
        this.clickableViews = r13;
        ServiceLocator.Companion r2 = ServiceLocator.Companion;
        final Context r3 = getContext();
        kotlin.j r4 = kotlin.k.a(LazyThreadSafetyMode.SYNCHRONIZED, new NativeAd$registerViewForInteraction$$inlined$inject$1(r3));
        Context r5 = getContext();
        com.vungle.ads.internal.load.a r6 = getAdInternal$vungle_ads_release();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.vungle.ads.internal.presenter.NativePresenterDelegate");
        this.presenter = new NativeAdPresenter(r5, (com.vungle.ads.internal.presenter.n) r6, getAdInternal$vungle_ads_release().getAdvertisement(), getExecutors().getJobExecutor(), m48registerViewForInteraction$lambda1(r4));
        Map<String, String> r7 = this.nativeAdAssetMap;
        if (r7 == null) goto L17;
        String r8 = r7.get("OM_SDK_DATA");
        if (r8 == null) goto L17;
    L18:
        NativeAdPresenter r9 = this.presenter;
        if (r9 == null) goto L21;
        r9.initOMTracker(r8);
    L21:
        NativeAdPresenter r14 = this.presenter;
        if (r14 == null) goto L24;
        r14.startTracking(r10);
    L24:
        NativeAdPresenter r15 = this.presenter;
        if (r15 == null) goto L27;
        r15.setEventListener(new com.vungle.ads.internal.presenter.a(this.adPlayCallback, getAdInternal$vungle_ads_release().getPlacement()));
    L27:
        this.adOptionsView.setOnClickListener(new j0(this));
        if (r13 != null) goto L30;
        r13 = kotlin.collections.r.e(r11);
    L30:
        Iterator<T> r16 = r13.iterator();
    L32:
        if (r16.hasNext() == false) goto L34;
        ((View) r16.next()).setOnClickListener(new k0(this));
        goto L32
    L34:
        this.adOptionsView.renderTo(r10, this.adOptionsPosition);
        getImpressionTracker().addView(r10, new l0(this));
        displayImage(getMainImagePath(), r11.getMainImage$vungle_ads_release());
        displayImage(getAppIcon(), r12);
        displayImage(getPrivacyIconUrl$vungle_ads_release(), this.adOptionsView.getPrivacyIcon$vungle_ads_release());
        String r17 = getAdConfig().getWatermark$vungle_ads_release();
        if (r17 == null) goto L37;
        Context r18 = r10.getContext();
        Intrinsics.checkNotNullExpressionValue(r18, "rootView.context");
        com.vungle.ads.internal.ui.f r19 = new com.vungle.ads.internal.ui.f(r18, r17);
        r10.addView(r19);
        r19.bringToFront();
    L37:
        NativeAdPresenter r110 = this.presenter;
        if (r110 == null) goto L43;
        r110.prepare();
        return;
    L43:
        return;
    L17:
        r8 = "";
        goto L18
    L5:
        if (getAdInternal$vungle_ads_release().isErrorTerminal$vungle_ads_release(r1.getCode()) == false) goto L9;
        getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
        Map<String, String> r111 = this.nativeAdAssetMap;
        if (r111 == null) goto L9;
        r111.clear();
    L9:
        r r112 = getAdListener();
        if (r112 == null) goto L42;
        r112.onAdFailedToPlay(this, r1);
        return;
    }

    public final void setAdOptionsPosition(int r1) {
        this.adOptionsPosition = r1;
    }

    public final void unregisterView() {
        if (getAdInternal$vungle_ads_release().getAdState() != AdInternal.AdState.FINISHED) goto L5;
        return;
    L5:
        Collection<? extends View> r0 = this.clickableViews;
        if (r0 == null) goto L11;
        Iterator<T> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        ((View) r1.next()).setOnClickListener(null);
    L11:
        Map<String, String> r2 = this.nativeAdAssetMap;
        if (r2 == null) goto L14;
        r2.clear();
    L14:
        getImpressionTracker().destroy();
        MediaView r3 = this.adContentView;
        if (r3 == null) goto L17;
        r3.destroy();
    L17:
        this.adOptionsView.destroy();
        NativeAdPresenter r4 = this.presenter;
        if (r4 == null) goto L22;
        r4.detach();
        return;
    }
}
