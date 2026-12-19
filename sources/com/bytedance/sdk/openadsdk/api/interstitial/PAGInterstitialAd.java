package com.bytedance.sdk.openadsdk.api.interstitial;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.common.vG;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PAGInterstitialAd implements PAGClientBidding, PangleAd {
    public PAGInterstitialAd() {
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGInterstitialRequest r2, @NonNull final PAGInterstitialAdLoadCallback r3) {
        loadAd(r1, r2, new AnonymousClass1(r3));
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGInterstitialRequest r2, @NonNull PAGInterstitialAdLoadListener r3) {
        ISDKTypeFactory r0 = vG.pvs(r3);
        if (r0 == null) goto L6;
        r0.createADTypeLoaderFactory(r1).createInterstitialAdLoader().loadAd(r1, r2, r3);
        return;
    }

    public abstract void setAdInteractionCallback(PAGInterstitialAdInteractionCallback r1);

    public abstract void setAdInteractionListener(PAGInterstitialAdInteractionListener r1);

    @MainThread
    public abstract void show(@Nullable Activity r1);
}
