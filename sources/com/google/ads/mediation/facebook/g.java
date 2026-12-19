package com.google.ads.mediation.facebook;

import android.content.Context;
import com.facebook.ads.AdView;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.MediaView;
import com.facebook.ads.RewardedVideoAd;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    public g() {
    }

    public InterstitialAd a(Context r2, String r3) {
        return new InterstitialAd(r2, r3);
    }

    public MediaView b(Context r2) {
        return new MediaView(r2);
    }

    public AdView c(Context r2, String r3, String r4) throws Exception {
        return new AdView(r2, r3, r4);
    }

    public RewardedVideoAd d(Context r2, String r3) {
        return new RewardedVideoAd(r2, r3);
    }
}
