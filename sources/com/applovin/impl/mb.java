package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: loaded from: classes.dex */
public interface mb extends AppLovinAdLoadListener {
    void failedToReceiveAdV2(AppLovinError r1);
}
