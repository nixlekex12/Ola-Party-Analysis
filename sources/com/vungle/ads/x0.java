package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.ui.AdActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class x0 extends c0 implements com.vungle.ads.internal.presenter.o {

    @Nullable
    private String alertBodyText;

    @Nullable
    private String alertCloseButtonText;

    @Nullable
    private String alertContinueButtonText;

    @Nullable
    private String alertTitleText;

    @Nullable
    private String userId;

    public x0(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.vungle.ads.internal.presenter.o
    @Nullable
    public String getAlertBodyText() {
        return this.alertBodyText;
    }

    @Nullable
    public final String getAlertBodyText$vungle_ads_release() {
        return this.alertBodyText;
    }

    @Override // com.vungle.ads.internal.presenter.o
    @Nullable
    public String getAlertCloseButtonText() {
        return this.alertCloseButtonText;
    }

    @Nullable
    public final String getAlertCloseButtonText$vungle_ads_release() {
        return this.alertCloseButtonText;
    }

    @Override // com.vungle.ads.internal.presenter.o
    @Nullable
    public String getAlertContinueButtonText() {
        return this.alertContinueButtonText;
    }

    @Nullable
    public final String getAlertContinueButtonText$vungle_ads_release() {
        return this.alertContinueButtonText;
    }

    @Override // com.vungle.ads.internal.presenter.o
    @Nullable
    public String getAlertTitleText() {
        return this.alertTitleText;
    }

    @Nullable
    public final String getAlertTitleText$vungle_ads_release() {
        return this.alertTitleText;
    }

    @Override // com.vungle.ads.internal.presenter.o
    @Nullable
    public String getUserId() {
        return this.userId;
    }

    @Nullable
    public final String getUserId$vungle_ads_release() {
        return this.userId;
    }

    @Override // com.vungle.ads.internal.AdInternal
    public boolean isValidAdTypeForPlacement(@NotNull com.vungle.ads.internal.model.i r2) {
        Intrinsics.checkNotNullParameter(r2, "placement");
        return r2.isRewardedVideo();
    }

    @Override // com.vungle.ads.internal.AdInternal
    public void renderAd$vungle_ads_release(@Nullable com.vungle.ads.internal.presenter.b r2, @NotNull com.vungle.ads.internal.model.i r3, @NotNull com.vungle.ads.internal.model.a r4) {
        Intrinsics.checkNotNullParameter(r3, "placement");
        Intrinsics.checkNotNullParameter(r4, "advertisement");
        AdActivity.Companion.setPresenterDelegate$vungle_ads_release(this);
        super.renderAd$vungle_ads_release(r2, r3, r4);
    }

    public final void setAlertBodyText$vungle_ads_release(@Nullable String r1) {
        this.alertBodyText = r1;
    }

    public final void setAlertCloseButtonText$vungle_ads_release(@Nullable String r1) {
        this.alertCloseButtonText = r1;
    }

    public final void setAlertContinueButtonText$vungle_ads_release(@Nullable String r1) {
        this.alertContinueButtonText = r1;
    }

    public final void setAlertTitleText$vungle_ads_release(@Nullable String r1) {
        this.alertTitleText = r1;
    }

    public final void setUserId$vungle_ads_release(@Nullable String r1) {
        this.userId = r1;
    }
}
