package com.facebook.ads.internal.api;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeAdViewAttributes;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface NativeAdViewApi {
    View render(Context r1, NativeAd r2);

    @Deprecated
    View render(Context r1, NativeAd r2, NativeAdView.Type r3);

    @Deprecated
    View render(Context r1, NativeAd r2, NativeAdView.Type r3, @Nullable NativeAdViewAttributes r4);

    View render(Context r1, NativeAd r2, @Nullable NativeAdViewAttributes r3);
}
