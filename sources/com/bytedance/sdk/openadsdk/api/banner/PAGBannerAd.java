package com.bytedance.sdk.openadsdk.api.banner;

import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.common.vG;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PAGBannerAd implements PAGClientBidding, PangleAd {
    public PAGBannerAd() {
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGBannerRequest r2, @NonNull final PAGBannerAdLoadCallback r3) {
        loadAd(r1, r2, new AnonymousClass1(r3));
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGBannerRequest r2, @NonNull PAGBannerAdLoadListener r3) {
        ISDKTypeFactory r0 = vG.pvs(r3);
        if (r0 == null) goto L6;
        r0.createADTypeLoaderFactory(r1).createBannerAdLoader().loadAd(r1, r2, r3);
        return;
    }

    public abstract void destroy();

    public abstract View getBannerView();

    public abstract void setAdInteractionCallback(PAGBannerAdInteractionCallback r1);

    public abstract void setAdInteractionListener(PAGBannerAdInteractionListener r1);
}
