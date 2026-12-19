package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.VungleError;
import com.vungle.ads.b1;
import com.vungle.ads.internal.util.t;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a extends AdInternal {

    @NotNull
    private final b1 adSize;

    @Nullable
    private b1 updatedAdSize;

    /* JADX INFO: renamed from: com.vungle.ads.internal.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0678a extends com.vungle.ads.internal.presenter.c {
        final /* synthetic */ a this$0;

        C0678a(com.vungle.ads.internal.presenter.b r1, a r2) {
            this.this$0 = r2;
            super(r1);
        }

        @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
        public void onAdEnd(@Nullable String r3) {
            this.this$0.setAdState(AdInternal.AdState.FINISHED);
            super.onAdEnd(r3);
        }

        @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
        public void onAdStart(@Nullable String r3) {
            this.this$0.setAdState(AdInternal.AdState.PLAYING);
            super.onAdStart(r3);
        }

        @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
        public void onFailure(@NotNull VungleError r3) {
            Intrinsics.checkNotNullParameter(r3, "error");
            this.this$0.setAdState(AdInternal.AdState.ERROR);
            super.onFailure(r3);
        }
    }

    public a(@NotNull Context r2, @NotNull b1 r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "adSize");
        super(r2);
        this.adSize = r3;
    }

    @Override // com.vungle.ads.internal.AdInternal
    public void adLoadedAndUpdateConfigure$vungle_ads_release(@NotNull com.vungle.ads.internal.model.a r5) {
        Intrinsics.checkNotNullParameter(r5, "advertisement");
        super.adLoadedAndUpdateConfigure$vungle_ads_release(r5);
        if (this.adSize.isAdaptiveWidth$vungle_ads_release() == false) goto L5;
    L6:
        Pair<Integer, Integer> r0 = t.INSTANCE.getDeviceWidthAndHeightWithOrientation(getContext(), 0);
        int r1 = r0.component1().intValue();
        int r2 = r0.component2().intValue();
        if (this.adSize.isAdaptiveWidth$vungle_ads_release() == false) goto L9;
        int r3 = r5.adWidth();
    L11:
        if (this.adSize.isAdaptiveHeight$vungle_ads_release() == false) goto L13;
        int r6 = r5.adHeight();
    L14:
        int r4 = Math.min(r1, r3);
        int r7 = Math.min(r2, r6);
        if (this.adSize.isAdaptiveHeight$vungle_ads_release() == true) goto L17;
    L19:
        this.updatedAdSize = new b1(r4, r7);
        return;
    L17:
        if (this.adSize.getHeight() <= 0) goto L19;
        r7 = Math.min(this.adSize.getHeight(), r7);
        goto L19
    L13:
        r6 = this.adSize.getHeight();
        goto L14
    L9:
        r3 = this.adSize.getWidth();
        goto L11
    L5:
        if (this.adSize.isAdaptiveHeight$vungle_ads_release() == true) goto L6;
    }

    @Override // com.vungle.ads.internal.AdInternal
    @NotNull
    public b1 getAdSizeForAdRequest() {
        return this.adSize;
    }

    @Nullable
    public final b1 getUpdatedAdSize$vungle_ads_release() {
        return this.updatedAdSize;
    }

    @Override // com.vungle.ads.internal.AdInternal
    public boolean isValidAdSize(@Nullable b1 r10) {
        if (r10 == null) goto L4;
        boolean r0 = r10.isValidSize$vungle_ads_release();
    L5:
        if (r0 == true) goto L14;
        AnalyticsClient r1 = AnalyticsClient.INSTANCE;
        String r3 = "Invalidate size " + r10 + " for banner ad";
        com.vungle.ads.internal.model.i r11 = getPlacement();
        String r4 = null;
        if (r11 == null) goto L9;
        String r12 = r11.getReferenceId();
    L10:
        com.vungle.ads.internal.model.a r6 = getAdvertisement();
        if (r6 == null) goto L13;
        r4 = r6.eventId();
    L13:
        AnalyticsClient.logError$vungle_ads_release$default(r1, 500, r3, r12, null, r4, 8, null);
        goto L14
    L9:
        r12 = null;
    L14:
        return r0;
    L4:
        r0 = false;
        goto L5
    }

    @Override // com.vungle.ads.internal.AdInternal
    public boolean isValidAdTypeForPlacement(@NotNull com.vungle.ads.internal.model.i r2) {
        Intrinsics.checkNotNullParameter(r2, "placement");
        if (r2.isBanner() == false) goto L5;
    L10:
        return true;
    L5:
        if (r2.isMREC() == true) goto L10;
        if (r2.isInline() == true) goto L10;
        return false;
    }

    public final void setUpdatedAdSize$vungle_ads_release(@Nullable b1 r1) {
        this.updatedAdSize = r1;
    }

    @NotNull
    public final com.vungle.ads.internal.presenter.c wrapCallback$vungle_ads_release(@NotNull com.vungle.ads.internal.presenter.b r2) {
        Intrinsics.checkNotNullParameter(r2, "adPlayCallback");
        return new C0678a(r2, this);
    }
}
