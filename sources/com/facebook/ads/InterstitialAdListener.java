package com.facebook.ads;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface InterstitialAdListener extends AdListener {
    void onInterstitialDismissed(Ad r1);

    void onInterstitialDisplayed(Ad r1);
}
