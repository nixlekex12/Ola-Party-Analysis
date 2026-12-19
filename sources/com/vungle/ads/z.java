package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class z extends BaseAd implements b0 {

    @Metadata
    public static final class a implements com.vungle.ads.internal.presenter.b {
        final /* synthetic */ z this$0;

        a(z r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void a(z r0) {
            m162onAdStart$lambda0(r0);
        }

        public static /* synthetic */ void b(z r0) {
            m158onAdEnd$lambda2(r0);
        }

        public static /* synthetic */ void c(z r0) {
            m160onAdLeftApplication$lambda5(r0);
        }

        public static /* synthetic */ void d(z r0) {
            m157onAdClick$lambda3(r0);
        }

        public static /* synthetic */ void e(z r0) {
            m161onAdRewarded$lambda4(r0);
        }

        public static /* synthetic */ void f(z r0, VungleError r1) {
            m163onFailure$lambda6(r0, r1);
        }

        public static /* synthetic */ void g(z r0) {
            m159onAdImpression$lambda1(r0);
        }

        /* JADX INFO: renamed from: onAdClick$lambda-3, reason: not valid java name */
        private static final void m157onAdClick$lambda3(z r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdClicked(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdEnd$lambda-2, reason: not valid java name */
        private static final void m158onAdEnd$lambda2(z r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdEnd(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdImpression$lambda-1, reason: not valid java name */
        private static final void m159onAdImpression$lambda1(z r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdImpression(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdLeftApplication$lambda-5, reason: not valid java name */
        private static final void m160onAdLeftApplication$lambda5(z r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdLeftApplication(r1);
            return;
        }

        /* JADX INFO: renamed from: onAdRewarded$lambda-4, reason: not valid java name */
        private static final void m161onAdRewarded$lambda4(z r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            r r0 = r2.getAdListener();
            if ((r0 instanceof y0) == false) goto L5;
            y0 r1 = (y0) r0;
        L6:
            if (r1 == null) goto L9;
            r1.onAdRewarded(r2);
            return;
        L9:
            return;
        L5:
            r1 = null;
            goto L6
        }

        /* JADX INFO: renamed from: onAdStart$lambda-0, reason: not valid java name */
        private static final void m162onAdStart$lambda0(z r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r0 = r1.getAdListener();
            if (r0 == null) goto L6;
            r0.onAdStart(r1);
            return;
        }

        /* JADX INFO: renamed from: onFailure$lambda-6, reason: not valid java name */
        private static final void m163onFailure$lambda6(z r1, VungleError r2) {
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
            final z r0 = this.this$0;
            r10.runOnUiThread(new u(r0));
            this.this$0.getDisplayToClickMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getDisplayToClickMetric$vungle_ads_release(), this.this$0.getPlacementId(), this.this$0.getCreativeId(), this.this$0.getEventId(), null, 16, null);
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdEnd(@Nullable String r3) {
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final z r0 = this.this$0;
            r4.runOnUiThread(new v(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdImpression(@Nullable String r9) {
            com.vungle.ads.internal.util.s r10 = com.vungle.ads.internal.util.s.INSTANCE;
            final z r0 = this.this$0;
            r10.runOnUiThread(new t(r0));
            this.this$0.getShowToDisplayMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getShowToDisplayMetric$vungle_ads_release(), this.this$0.getPlacementId(), this.this$0.getCreativeId(), this.this$0.getEventId(), null, 16, null);
            this.this$0.getDisplayToClickMetric$vungle_ads_release().markStart();
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdLeftApplication(@Nullable String r3) {
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final z r0 = this.this$0;
            r4.runOnUiThread(new x(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdRewarded(@Nullable String r3) {
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final z r0 = this.this$0;
            r4.runOnUiThread(new s(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdStart(@Nullable String r3) {
            this.this$0.getSignalManager$vungle_ads_release().increaseSessionDepthCounter();
            com.vungle.ads.internal.util.s r4 = com.vungle.ads.internal.util.s.INSTANCE;
            final z r0 = this.this$0;
            r4.runOnUiThread(new w(r0));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onFailure(@NotNull final VungleError r4) {
            Intrinsics.checkNotNullParameter(r4, "error");
            com.vungle.ads.internal.util.s r0 = com.vungle.ads.internal.util.s.INSTANCE;
            final z r1 = this.this$0;
            r0.runOnUiThread(new y(r1, r4));
        }
    }

    public z(@NotNull Context r2, @NotNull String r3, @NotNull AdConfig r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        Intrinsics.checkNotNullParameter(r4, "adConfig");
        super(r2, r3, r4);
    }

    @Override // com.vungle.ads.BaseAd, com.vungle.ads.a
    public void load(@Nullable String r3) {
        setSignaledAd$vungle_ads_release(getSignalManager$vungle_ads_release().getSignaledAd(getPlacementId()));
        super.load(r3);
    }

    @Override // com.vungle.ads.BaseAd
    public void onAdLoaded$vungle_ads_release(@NotNull com.vungle.ads.internal.model.a r3) {
        Intrinsics.checkNotNullParameter(r3, "advertisement");
        super.onAdLoaded$vungle_ads_release(r3);
        com.vungle.ads.internal.signals.b r4 = getSignaledAd$vungle_ads_release();
        if (r4 == null) goto L7;
        r4.setAdAvailabilityCallbackTime(System.currentTimeMillis());
        return;
    }

    @Override // com.vungle.ads.b0
    public void play(@Nullable Context r10) {
        AnalyticsClient r8 = AnalyticsClient.INSTANCE;
        AnalyticsClient.logMetric$vungle_ads_release$default(r8, new z0(Sdk$SDKMetric.SDKMetricType.PLAY_AD_API), getPlacementId(), getCreativeId(), getEventId(), null, 16, null);
        getResponseToShowMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(r8, getResponseToShowMetric$vungle_ads_release(), getPlacementId(), getCreativeId(), getEventId(), null, 16, null);
        getShowToDisplayMetric$vungle_ads_release().markStart();
        com.vungle.ads.internal.signals.b r0 = getSignaledAd$vungle_ads_release();
        if (r0 == null) goto L5;
        r0.setPlayAdTime(System.currentTimeMillis());
        r0.calculateTimeBetweenAdAvailabilityAndPlayAd();
        getSignalManager$vungle_ads_release().registerSignaledAd(r10, r0);
    L5:
        getAdInternal$vungle_ads_release().play(r10, new a(this));
    }
}
