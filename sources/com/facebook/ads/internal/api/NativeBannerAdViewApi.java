package com.facebook.ads.internal.api;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.NativeAdViewAttributes;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.NativeBannerAdView;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface NativeBannerAdViewApi {
    View render(Context r1, NativeBannerAd r2, NativeBannerAdView.Type r3);

    View render(Context r1, NativeBannerAd r2, NativeBannerAdView.Type r3, @Nullable NativeAdViewAttributes r4);
}
