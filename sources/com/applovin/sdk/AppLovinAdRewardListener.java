package com.applovin.sdk;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinAdRewardListener {
    void userOverQuota(AppLovinAd r1, Map<String, String> r2);

    void userRewardRejected(AppLovinAd r1, Map<String, String> r2);

    void userRewardVerified(AppLovinAd r1, Map<String, String> r2);

    void validationRequestFailed(AppLovinAd r1, int r2);
}
