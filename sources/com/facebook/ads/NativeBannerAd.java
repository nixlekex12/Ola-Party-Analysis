package com.facebook.ads;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeBannerAdApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.util.common.Preconditions;
import com.facebook.infer.annotation.Nullsafe;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@UiThread
@Nullsafe(Nullsafe.Mode.LOCAL)
public class NativeBannerAd extends NativeAdBase {
    private final NativeBannerAdApi mNativeBannerAdApi;

    @VisibleForTesting
    public NativeBannerAd(Context r1, NativeAdBaseApi r2) {
        super(r2);
        this.mNativeBannerAdApi = DynamicLoaderFactory.makeLoader(r1).createNativeBannerAdApi(this, this.mNativeAdBaseApi);
    }

    public NativeBannerAd(Context r1, String r2) {
        super(r1, r2);
        this.mNativeBannerAdApi = DynamicLoaderFactory.makeLoader(r1).createNativeBannerAdApi(this, this.mNativeAdBaseApi);
    }

    public void registerViewForInteraction(View r2, ImageView r3) {
        Preconditions.checkIsOnMainThread();
        this.mNativeBannerAdApi.registerViewForInteraction(r2, r3);
    }

    public void registerViewForInteraction(View r2, ImageView r3, @Nullable List<View> r4) {
        Preconditions.checkIsOnMainThread();
        this.mNativeBannerAdApi.registerViewForInteraction(r2, r3, r4);
    }

    public void registerViewForInteraction(View r2, MediaView r3) {
        Preconditions.checkIsOnMainThread();
        this.mNativeBannerAdApi.registerViewForInteraction(r2, r3);
    }

    public void registerViewForInteraction(View r2, MediaView r3, @Nullable List<View> r4) {
        Preconditions.checkIsOnMainThread();
        this.mNativeBannerAdApi.registerViewForInteraction(r2, r3, r4);
    }
}
