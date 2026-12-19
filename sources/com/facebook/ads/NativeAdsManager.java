package com.facebook.ads;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.NativeAdsManagerApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.util.common.Preconditions;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class NativeAdsManager {
    private final NativeAdsManagerApi mNativeAdsManagerApi;

    @Keep
    public interface Listener {
        void onAdError(AdError r1);

        void onAdsLoaded();
    }

    public NativeAdsManager(Context r3, String r4, int r5) {
        Preconditions.checkNotNull(r3, "Context can not be null");
        if (r5 <= (-1)) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkIsTrue(r0, "Number of requested ads should be not be negative");
        this.mNativeAdsManagerApi = DynamicLoaderFactory.makeLoader(r3).createNativeAdsManagerApi(r3, r4, r5);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void disableAutoRefresh() {
        this.mNativeAdsManagerApi.disableAutoRefresh();
    }

    public int getUniqueNativeAdCount() {
        return this.mNativeAdsManagerApi.getUniqueNativeAdCount();
    }

    public boolean isLoaded() {
        return this.mNativeAdsManagerApi.isLoaded();
    }

    public void loadAds() {
        this.mNativeAdsManagerApi.loadAds();
    }

    public void loadAds(NativeAdBase.MediaCacheFlag r2) {
        this.mNativeAdsManagerApi.loadAds(r2);
    }

    @Nullable
    public NativeAd nextNativeAd() {
        return this.mNativeAdsManagerApi.nextNativeAd();
    }

    @Nullable
    public NativeAd nextNativeAd(NativeAdListener r2) {
        return this.mNativeAdsManagerApi.nextNativeAd(r2);
    }

    public void setExtraHints(String r2) {
        this.mNativeAdsManagerApi.setExtraHints(r2);
    }

    public void setListener(Listener r2) {
        this.mNativeAdsManagerApi.setListener(r2);
    }
}
