package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
@Metadata
public final class g extends BaseAd {

    @NotNull
    private final com.vungle.ads.internal.presenter.c adPlayCallback;

    @NotNull
    private final b1 adSize;

    @Nullable
    private BannerView bannerView;

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[BannerAdSize.values().length];
            r0[BannerAdSize.BANNER.ordinal()] = 1;
            r0[BannerAdSize.BANNER_SHORT.ordinal()] = 2;
            r0[BannerAdSize.BANNER_LEADERBOARD.ordinal()] = 3;
            r0[BannerAdSize.VUNGLE_MREC.ordinal()] = 4;
            $EnumSwitchMapping$0 = r0;
        }
    }

    @Metadata
    public static final class b implements com.vungle.ads.internal.presenter.b {
        final /* synthetic */ String $placementId;
        final /* synthetic */ g this$0;

        b(g r1, String r2) {
            this.this$0 = r1;
            this.$placementId = r2;
        }

        public static /* synthetic */ void a(g r0) {
            m60onAdClick$lambda3(r0);
        }

        public static /* synthetic */ void b(g r0, VungleError r1) {
            m65onFailure$lambda5(r0, r1);
        }

        public static /* synthetic */ void c(g r0) {
            m64onAdStart$lambda0(r0);
        }

        public static /* synthetic */ void d(g r0) {
            m62onAdImpression$lambda1(r0);
        }

        public static /* synthetic */ void e(g r0) {
            m61onAdEnd$lambda2(r0);
        }

        public static /* synthetic */ void f(g r0) {
            m63onAdLeftApplication$lambda4(r0);
        }

        /* JADX INFO: renamed from: onAdClick$lambda-3, reason: not valid java name */
        private static final void m60onAdClick$lambda3(g r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdClicked(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdEnd$lambda-2, reason: not valid java name */
        private static final void m61onAdEnd$lambda2(g r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdEnd(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdImpression$lambda-1, reason: not valid java name */
        private static final void m62onAdImpression$lambda1(g r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdImpression(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdLeftApplication$lambda-4, reason: not valid java name */
        private static final void m63onAdLeftApplication$lambda4(g r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdLeftApplication(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdStart$lambda-0, reason: not valid java name */
        private static final void m64onAdStart$lambda0(g r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdStart(r1);
            return;
        }

        /* JADX INFO: renamed from: onFailure$lambda-5, reason: not valid java name */
        private static final void m65onFailure$lambda5(g r1, VungleError r2) {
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
            final g r0 = this.this$0;
            r10.runOnUiThread(new h(r0));
            this.this$0.getDisplayToClickMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getDisplayToClickMetric$vungle_ads_release(), this.$placementId, this.this$0.getCreativeId(), this.this$0.getEventId(), null, 16, null);
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdEnd(@Nullable String r3) {
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final g r0 = this.this$0;
            r4.runOnUiThread(new j(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdImpression(@Nullable String r9) {
            com.vungle.ads.internal.util.s r10 = com.vungle.ads.internal.util.s.INSTANCE;
            final g r0 = this.this$0;
            r10.runOnUiThread(new k(r0));
            this.this$0.getShowToDisplayMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getShowToDisplayMetric$vungle_ads_release(), this.$placementId, this.this$0.getCreativeId(), this.this$0.getEventId(), null, 16, null);
            this.this$0.getDisplayToClickMetric$vungle_ads_release().markStart();
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdLeftApplication(@Nullable String r3) {
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final g r0 = this.this$0;
            r4.runOnUiThread(new i(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdRewarded(@Nullable String r1) {
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdStart(@Nullable String r3) {
            this.this$0.getSignalManager$vungle_ads_release().increaseSessionDepthCounter();
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final g r0 = this.this$0;
            r4.runOnUiThread(new m(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onFailure(@NotNull final VungleError r4) {
            Intrinsics.checkNotNullParameter(r4, "error");
            com.vungle.ads.internal.util.s r0 = com.vungle.ads.internal.util.s.INSTANCE;
            final g r1 = this.this$0;
            r0.runOnUiThread(new l(r1, r4));
        }
    }

    @Deprecated
    public g(@NotNull Context r2, @NotNull String r3, @NotNull BannerAdSize r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        Intrinsics.checkNotNullParameter(r4, "adSize");
        b1.a r0 = b1.Companion;
        int r5 = a.$EnumSwitchMapping$0[r4.ordinal()];
        if (r5 != 1) goto L5;
        b1 r6 = b1.BANNER;
    L16:
        this(r2, r3, r6, new AdConfig());
        return;
    L5:
        if (r5 != 2) goto L7;
        r6 = b1.BANNER_SHORT;
        goto L16
    L7:
        if (r5 != 3) goto L9;
        r6 = b1.BANNER_LEADERBOARD;
        goto L16
    L9:
        if (r5 != 4) goto L12;
        r6 = b1.MREC;
        goto L16
    L12:
        throw new NoWhenBranchMatchedException();
    }

    public g(@NotNull Context r2, @NotNull String r3, @NotNull b1 r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        Intrinsics.checkNotNullParameter(r4, "adSize");
        this(r2, r3, r4, new AdConfig());
    }

    private g(Context r1, String r2, b1 r3, AdConfig r4) {
        super(r1, r2, r4);
        this.adSize = r3;
        AdInternal r5 = getAdInternal$vungle_ads_release();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        this.adPlayCallback = ((com.vungle.ads.internal.a) r5).wrapCallback$vungle_ads_release(new b(this, r2));
    }

    public static /* synthetic */ void c(g r0, VungleError r1) {
        m59getBannerView$lambda1(r0, r1);
    }

    /* JADX INFO: renamed from: getBannerView$lambda-1, reason: not valid java name */
    private static final void m59getBannerView$lambda1(g r1, VungleError r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r r0 = r1.getAdListener();
        if (r0 == null) goto L6;
        r0.onAdFailedToPlay(r1, r2);
        return;
    }

    @Override // com.vungle.ads.BaseAd
    public /* bridge */ /* synthetic */ AdInternal constructAdInternal$vungle_ads_release(Context r1) {
        return constructAdInternal$vungle_ads_release(r1);
    }

    @Override // com.vungle.ads.BaseAd
    @NotNull
    public com.vungle.ads.internal.a constructAdInternal$vungle_ads_release(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        return new com.vungle.ads.internal.a(r3, this.adSize);
    }

    public final void finishAd() {
        BannerView r0 = this.bannerView;
        if (r0 == null) goto L6;
        r0.finishAdInternal(true);
        return;
    }

    @NotNull
    public final b1 getAdViewSize() {
        AdInternal r0 = getAdInternal$vungle_ads_release();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        b1 r1 = ((com.vungle.ads.internal.a) r0).getUpdatedAdSize$vungle_ads_release();
        if (r1 == null) goto L5;
        return r1;
    L5:
        return this.adSize;
    }

    @Nullable
    public final BannerView getBannerView() {
        AnalyticsClient r0 = AnalyticsClient.INSTANCE;
        AnalyticsClient.logMetric$vungle_ads_release$default(r0, new z0(Sdk$SDKMetric.SDKMetricType.PLAY_AD_API), getPlacementId(), getCreativeId(), getEventId(), null, 16, null);
        BannerView r1 = this.bannerView;
        if (r1 == null) goto L5;
        return r1;
    L5:
        final VungleError r2 = getAdInternal$vungle_ads_release().canPlayAd(true);
        if (r2 != null) goto L8;
        com.vungle.ads.internal.model.a r6 = getAdInternal$vungle_ads_release().getAdvertisement();
        if (r6 != null) goto L15;
        return null;
    L15:
        com.vungle.ads.internal.model.i r5 = getAdInternal$vungle_ads_release().getPlacement();
        if (r5 != null) goto L18;
        return null;
    L18:
        getAdInternal$vungle_ads_release().cancelDownload$vungle_ads_release();
        this.bannerView = new BannerView(getContext(), r5, r6, getAdViewSize(), getAdConfig(), this.adPlayCallback, getAdInternal$vungle_ads_release().getBidPayload());     // Catch: Throwable -> L22 InstantiationException -> L24
        getResponseToShowMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(r0, getResponseToShowMetric$vungle_ads_release(), getPlacementId(), getCreativeId(), getEventId(), null, 16, null);
        getShowToDisplayMetric$vungle_ads_release().markStart();
        return this.bannerView;
    L22:
        th = move-exception;
        getResponseToShowMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, getResponseToShowMetric$vungle_ads_release(), getPlacementId(), getCreativeId(), getEventId(), null, 16, null);
        throw th;
    L24:
        e = move-exception;
        com.vungle.ads.internal.util.o.Companion.e("BannerAd", "Can not create banner view: " + e.getMessage(), e);     // Catch: Throwable -> L22
        getResponseToShowMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, getResponseToShowMetric$vungle_ads_release(), getPlacementId(), getCreativeId(), getEventId(), null, 16, null);
        return null;
    L8:
        if (getAdInternal$vungle_ads_release().isErrorTerminal$vungle_ads_release(r2.getCode()) == false) goto L10;
        getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
    L10:
        com.vungle.ads.internal.util.s.INSTANCE.runOnUiThread(new f(this, r2));
        return null;
    }
}
