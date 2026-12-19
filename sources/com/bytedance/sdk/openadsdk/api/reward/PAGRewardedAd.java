package com.bytedance.sdk.openadsdk.api.reward;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.common.vG;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PAGRewardedAd implements PAGClientBidding, PangleAd {
    public PAGRewardedAd() {
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGRewardedRequest r2, @NonNull final PAGRewardedAdLoadCallback r3) {
        loadAd(r1, r2, new AnonymousClass1(r3));
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGRewardedRequest r2, @NonNull PAGRewardedAdLoadListener r3) {
        ISDKTypeFactory r0 = vG.pvs(r3);
        if (r0 == null) goto L6;
        r0.createADTypeLoaderFactory(r1).createRewardAdLoader().loadAd(r1, r2, r3);
        return;
    }

    public abstract void setAdInteractionCallback(PAGRewardedAdInteractionCallback r1);

    public abstract void setAdInteractionListener(PAGRewardedAdInteractionListener r1);

    @MainThread
    public abstract void show(@Nullable Activity r1);
}
