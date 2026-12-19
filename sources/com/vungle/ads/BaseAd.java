package com.vungle.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class BaseAd implements com.vungle.ads.a {

    @NotNull
    private final AdConfig adConfig;

    @NotNull
    private final kotlin.j adInternal$delegate;

    @Nullable
    private r adListener;

    @NotNull
    private final Context context;

    @Nullable
    private String creativeId;

    @NotNull
    private final v0 displayToClickMetric;

    @Nullable
    private String eventId;

    @NotNull
    private final String placementId;

    @NotNull
    private final a1 requestToResponseMetric;

    @NotNull
    private final a1 responseToShowMetric;

    @NotNull
    private final a1 showToDisplayMetric;

    @NotNull
    private final kotlin.j signalManager$delegate;

    @Nullable
    private com.vungle.ads.internal.signals.b signaledAd;

    @Metadata
    public static final class a implements com.vungle.ads.internal.load.a {
        final /* synthetic */ String $adMarkup;
        final /* synthetic */ BaseAd this$0;

        a(BaseAd r1, String r2) {
            this.this$0 = r1;
            this.$adMarkup = r2;
        }

        @Override // com.vungle.ads.internal.load.a
        public void onFailure(@NotNull VungleError r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            BaseAd r0 = this.this$0;
            r0.onLoadFailure$vungle_ads_release(r0, r2);
        }

        @Override // com.vungle.ads.internal.load.a
        public void onSuccess(@NotNull com.vungle.ads.internal.model.a r2) {
            Intrinsics.checkNotNullParameter(r2, "advertisement");
            this.this$0.onAdLoaded$vungle_ads_release(r2);
            BaseAd r3 = this.this$0;
            r3.onLoadSuccess$vungle_ads_release(r3, this.$adMarkup);
        }
    }

    public BaseAd(@NotNull final Context r2, @NotNull String r3, @NotNull AdConfig r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        Intrinsics.checkNotNullParameter(r4, "adConfig");
        this.context = r2;
        this.placementId = r3;
        this.adConfig = r4;
        this.adInternal$delegate = kotlin.k.b(new BaseAd$adInternal$2(this));
        ServiceLocator.Companion r5 = ServiceLocator.Companion;
        this.signalManager$delegate = kotlin.k.a(LazyThreadSafetyMode.SYNCHRONIZED, new BaseAd$special$$inlined$inject$1(r2));
        this.requestToResponseMetric = new a1(Sdk$SDKMetric.SDKMetricType.AD_REQUEST_TO_RESPONSE_DURATION_MS);
        this.responseToShowMetric = new a1(Sdk$SDKMetric.SDKMetricType.AD_RESPONSE_TO_SHOW_DURATION_MS);
        this.showToDisplayMetric = new a1(Sdk$SDKMetric.SDKMetricType.AD_SHOW_TO_DISPLAY_DURATION_MS);
        this.displayToClickMetric = new v0(Sdk$SDKMetric.SDKMetricType.AD_DISPLAY_TO_CLICK_DURATION_MS);
    }

    public static /* synthetic */ void a(BaseAd r0, VungleError r1) {
        m46onLoadFailure$lambda1(r0, r1);
    }

    public static /* synthetic */ void b(BaseAd r0) {
        m47onLoadSuccess$lambda0(r0);
    }

    @VisibleForTesting
    public static /* synthetic */ void getRequestToResponseMetric$vungle_ads_release$annotations() {
    }

    private final void onLoadEnd() {
        this.requestToResponseMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.requestToResponseMetric, this.placementId, this.creativeId, this.eventId, null, 16, null);
        this.responseToShowMetric.markStart();
    }

    /* JADX INFO: renamed from: onLoadFailure$lambda-1, reason: not valid java name */
    private static final void m46onLoadFailure$lambda1(BaseAd r1, VungleError r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$vungleError");
        r r0 = r1.adListener;
        if (r0 == null) goto L6;
        r0.onAdFailedToLoad(r1, r2);
        return;
    }

    /* JADX INFO: renamed from: onLoadSuccess$lambda-0, reason: not valid java name */
    private static final void m47onLoadSuccess$lambda0(BaseAd r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r r0 = r1.adListener;
        if (r0 == null) goto L6;
        r0.onAdLoaded(r1);
        return;
    }

    @Override // com.vungle.ads.a
    @NotNull
    public Boolean canPlayAd() {
        boolean r1 = false;
        if (AdInternal.canPlayAd$default(getAdInternal$vungle_ads_release(), false, 1, null) != null) goto L6;
        r1 = true;
    L6:
        return Boolean.valueOf(r1);
    }

    @NotNull
    public abstract AdInternal constructAdInternal$vungle_ads_release(@NotNull Context r1);

    @NotNull
    public final AdConfig getAdConfig() {
        return this.adConfig;
    }

    @NotNull
    public final AdInternal getAdInternal$vungle_ads_release() {
        return (AdInternal) this.adInternal$delegate.getValue();
    }

    @Nullable
    public final r getAdListener() {
        return this.adListener;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final String getCreativeId() {
        return this.creativeId;
    }

    @NotNull
    public final v0 getDisplayToClickMetric$vungle_ads_release() {
        return this.displayToClickMetric;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    public final a1 getRequestToResponseMetric$vungle_ads_release() {
        return this.requestToResponseMetric;
    }

    @NotNull
    public final a1 getResponseToShowMetric$vungle_ads_release() {
        return this.responseToShowMetric;
    }

    @NotNull
    public final a1 getShowToDisplayMetric$vungle_ads_release() {
        return this.showToDisplayMetric;
    }

    @NotNull
    public final SignalManager getSignalManager$vungle_ads_release() {
        return (SignalManager) this.signalManager$delegate.getValue();
    }

    @Nullable
    public final com.vungle.ads.internal.signals.b getSignaledAd$vungle_ads_release() {
        return this.signaledAd;
    }

    @Override // com.vungle.ads.a
    public void load(@Nullable String r4) {
        this.requestToResponseMetric.markStart();
        getAdInternal$vungle_ads_release().loadAd(this.placementId, r4, new a(this, r4));
    }

    public void onAdLoaded$vungle_ads_release(@NotNull com.vungle.ads.internal.model.a r2) {
        Intrinsics.checkNotNullParameter(r2, "advertisement");
        r2.setAdConfig(this.adConfig);
        this.creativeId = r2.getCreativeId();
        String r3 = r2.eventId();
        this.eventId = r3;
        com.vungle.ads.internal.signals.b r0 = this.signaledAd;
        if (r0 == null) goto L7;
        r0.setEventId(r3);
        return;
    }

    public void onLoadFailure$vungle_ads_release(@NotNull BaseAd r2, @NotNull final VungleError r3) {
        Intrinsics.checkNotNullParameter(r2, "baseAd");
        Intrinsics.checkNotNullParameter(r3, "vungleError");
        com.vungle.ads.internal.util.s.INSTANCE.runOnUiThread(new p(this, r3));
        onLoadEnd();
    }

    public void onLoadSuccess$vungle_ads_release(@NotNull BaseAd r1, @Nullable String r2) {
        Intrinsics.checkNotNullParameter(r1, "baseAd");
        com.vungle.ads.internal.util.s.INSTANCE.runOnUiThread(new q(this));
        onLoadEnd();
    }

    public final void setAdListener(@Nullable r r1) {
        this.adListener = r1;
    }

    public final void setSignaledAd$vungle_ads_release(@Nullable com.vungle.ads.internal.signals.b r1) {
        this.signaledAd = r1;
    }
}
