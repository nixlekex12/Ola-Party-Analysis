package com.yy.socialplatform.platform.google.ad;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends AdListener {

    @NotNull
    private final String a;

    @Nullable
    private com.yy.socialplatformbase.callback.c b;

    @Nullable
    private com.yy.socialplatformbase.callback.a c;

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "placementId");
        this.a = r2;
    }

    @Nullable
    public final com.yy.socialplatformbase.callback.a a() {
        return this.c;
    }

    public final void b(@Nullable com.yy.socialplatformbase.callback.a r1) {
        this.c = r1;
    }

    public final void c(@Nullable com.yy.socialplatformbase.callback.c r1) {
        this.b = r1;
    }

    @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
    public void onAdClicked() {
        super.onAdClicked();
        com.yy.socialplatformbase.callback.c r0 = this.b;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdClosed() {
        super.onAdClosed();
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdFailedToLoad(@NotNull LoadAdError r4) {
        Intrinsics.checkNotNullParameter(r4, "p0");
        super.onAdFailedToLoad(r4);
        com.yy.base.logger.m.d("FTAdvGoogle.GoogleNativeAdManager", "onAdFailedToLoad: " + this.a + ", code " + r4.getCode() + ", " + r4.getMessage(), new Object[0]);
        com.yy.socialplatformbase.callback.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.onError(r4.getCode(), r4.getMessage());
        return;
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdImpression() {
        super.onAdImpression();
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", "onAdImpression: " + this.a, new Object[0]);
        com.yy.socialplatformbase.callback.c r0 = this.b;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdLoaded() {
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", "onAdLoaded: " + this.a, new Object[0]);
        super.onAdLoaded();
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdOpened() {
        super.onAdOpened();
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleNativeAdManager", "onAdOpened: " + this.a, new Object[0]);
    }
}
