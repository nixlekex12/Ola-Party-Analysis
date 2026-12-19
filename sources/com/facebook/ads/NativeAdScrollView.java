package com.facebook.ads;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.NativeAdScrollViewApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class NativeAdScrollView extends LinearLayout {
    public static final int DEFAULT_INSET = 20;
    public static final int DEFAULT_MAX_ADS = 10;
    private final NativeAdScrollViewApi mNativeAdScrollViewApi;

    @Keep
    public interface AdViewProvider {
        View createView(NativeAd r1, int r2);

        void destroyView(NativeAd r1, View r2);
    }

    public NativeAdScrollView(Context r9, NativeAdsManager r10, int r11) {
        this(r9, r10, null, r11, null, null, 10);
    }

    public NativeAdScrollView(Context r9, NativeAdsManager r10, int r11, NativeAdViewAttributes r12) {
        this(r9, r10, null, r11, null, r12, 10);
    }

    public NativeAdScrollView(Context r9, NativeAdsManager r10, int r11, NativeAdViewAttributes r12, int r13) {
        this(r9, r10, null, r11, null, r12, r13);
    }

    public NativeAdScrollView(Context r9, NativeAdsManager r10, AdViewProvider r11) {
        this(r9, r10, r11, 0, null, null, 10);
    }

    public NativeAdScrollView(Context r9, NativeAdsManager r10, AdViewProvider r11, int r12) {
        this(r9, r10, r11, 0, null, null, r12);
    }

    private NativeAdScrollView(Context r10, NativeAdsManager r11, @Nullable AdViewProvider r12, int r13, @Nullable NativeAdView.Type r14, @Nullable NativeAdViewAttributes r15, int r16) {
        super(r10);
        this.mNativeAdScrollViewApi = DynamicLoaderFactory.makeLoader(r10).createNativeAdScrollViewApi(this, r10, r11, r12, r13, r14, r15, r16);
    }

    @Deprecated
    public NativeAdScrollView(Context r9, NativeAdsManager r10, NativeAdView.Type r11) {
        this(r9, r10, null, 0, r11, null, 10);
    }

    @Deprecated
    public NativeAdScrollView(Context r9, NativeAdsManager r10, NativeAdView.Type r11, NativeAdViewAttributes r12) {
        this(r9, r10, null, 0, r11, r12, 10);
    }

    @Deprecated
    public NativeAdScrollView(Context r9, NativeAdsManager r10, NativeAdView.Type r11, NativeAdViewAttributes r12, int r13) {
        this(r9, r10, null, 0, r11, r12, r13);
    }

    public void setInset(int r2) {
        this.mNativeAdScrollViewApi.setInset(r2);
    }
}
