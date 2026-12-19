package com.bytedance.sdk.openadsdk.api.open;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.common.vG;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PAGAppOpenAd implements PAGClientBidding, PangleAd {
    public PAGAppOpenAd() {
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGAppOpenRequest r2, @NonNull final PAGAppOpenAdLoadCallback r3) {
        loadAd(r1, r2, new AnonymousClass1(r3));
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGAppOpenRequest r2, @NonNull PAGAppOpenAdLoadListener r3) {
        ISDKTypeFactory r0 = vG.pvs(r3);
        if (r0 == null) goto L6;
        r0.createADTypeLoaderFactory(r1).createOpenAdLoader().loadAd(r1, r2, r3);
        return;
    }

    public abstract void setAdInteractionCallback(PAGAppOpenAdInteractionCallback r1);

    public abstract void setAdInteractionListener(PAGAppOpenAdInteractionListener r1);

    @MainThread
    public abstract void show(@Nullable Activity r1);
}
