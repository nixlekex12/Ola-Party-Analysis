package com.applovin.adview;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinInterstitialAdDialog {
    void setAdClickListener(AppLovinAdClickListener r1);

    void setAdDisplayListener(AppLovinAdDisplayListener r1);

    void setAdLoadListener(AppLovinAdLoadListener r1);

    void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener r1);

    void setExtraInfo(@NonNull String r1, @Nullable Object r2);

    void show();

    void showAndRender(AppLovinAd r1);

    void showAndRender(AppLovinAd r1, ViewGroup r2, Lifecycle r3);
}
