package com.tradplus.crosspro.network.base;

import android.content.Context;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.util.BaseTimeOutAdapter;
import com.tradplus.ads.common.LifecycleListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CPCustomEventInterstitial extends BaseTimeOutAdapter {
    private CustomEventBidingCallback customEventBidingCallback;

    public interface CustomEventBidingCallback {
        void onBidingInfo(String r1);
    }

    public interface CustomEventInterstitialListener {
        void onInterstitialClicked();

        void onInterstitialDismissed();

        void onInterstitialFailed(TPError r1);

        void onInterstitialLoad();

        void onInterstitialLoaded();

        void onInterstitialRewarded(String r1, int r2);

        void onInterstitialShown();

        void onLeaveApplication();
    }

    public CPCustomEventInterstitial() {
    }

    public CustomEventBidingCallback getCustomEventBidingCallback() {
        return this.customEventBidingCallback;
    }

    protected abstract LifecycleListener getLifecycleListener();

    protected abstract boolean isReadyInterstitial();

    protected abstract void loadInterstitial(Context r1, CustomEventInterstitialListener r2, Map<String, Object> r3, Map<String, String> r4);

    protected abstract void onInvalidate();

    public void setCustomEventBidingCallback(CustomEventBidingCallback r1) {
        this.customEventBidingCallback = r1;
    }

    protected abstract void showInterstitial();
}
