package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.common.vG;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PAGNativeAd implements PAGClientBidding, PangleAd {
    public PAGNativeAd() {
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGNativeRequest r2, @NonNull final PAGNativeAdLoadCallback r3) {
        loadAd(r1, r2, new AnonymousClass1(r3));
    }

    public static void loadAd(@NonNull String r1, @NonNull PAGNativeRequest r2, @NonNull PAGNativeAdLoadListener r3) {
        ISDKTypeFactory r0 = vG.pvs(r3);
        if (r0 == null) goto L6;
        r0.createADTypeLoaderFactory(r1).createNativeAdLoader().loadAd(r1, r2, r3);
        return;
    }

    public abstract PAGNativeAdData getNativeAdData();

    public abstract void registerViewForInteraction(@NonNull ViewGroup r1, @NonNull List<View> r2, @Nullable List<View> r3, @Nullable View r4, PAGNativeAdInteractionCallback r5);

    public abstract void registerViewForInteraction(@NonNull ViewGroup r1, @NonNull List<View> r2, @Nullable List<View> r3, @Nullable View r4, PAGNativeAdInteractionListener r5);

    public abstract void showPrivacyActivity();
}
