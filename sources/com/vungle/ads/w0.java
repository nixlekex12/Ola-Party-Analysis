package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.AdInternal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class w0 extends z {
    public w0(@NotNull Context r2, @NotNull String r3, @NotNull AdConfig r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        Intrinsics.checkNotNullParameter(r4, "adConfig");
        super(r2, r3, r4);
    }

    public /* synthetic */ w0(Context r1, String r2, AdConfig r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = new AdConfig();
    L5:
        this(r1, r2, r3);
    }

    private final x0 getRewardedAdInternal() {
        AdInternal r0 = getAdInternal$vungle_ads_release();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.vungle.ads.RewardedAdInternal");
        return (x0) r0;
    }

    @Override // com.vungle.ads.BaseAd
    public /* bridge */ /* synthetic */ AdInternal constructAdInternal$vungle_ads_release(Context r1) {
        return constructAdInternal$vungle_ads_release(r1);
    }

    @Override // com.vungle.ads.BaseAd
    @NotNull
    public x0 constructAdInternal$vungle_ads_release(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new x0(r2);
    }

    public final void setAlertBodyText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bodyText");
        getRewardedAdInternal().setAlertBodyText$vungle_ads_release(r2);
    }

    public final void setAlertCloseButtonText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "closeButtonText");
        getRewardedAdInternal().setAlertCloseButtonText$vungle_ads_release(r2);
    }

    public final void setAlertContinueButtonText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "continueButtonText");
        getRewardedAdInternal().setAlertContinueButtonText$vungle_ads_release(r2);
    }

    public final void setAlertTitleText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "titleText");
        getRewardedAdInternal().setAlertTitleText$vungle_ads_release(r2);
    }

    public final void setUserId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "userId");
        getRewardedAdInternal().setUserId$vungle_ads_release(r2);
    }
}
