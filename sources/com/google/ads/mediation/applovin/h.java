package com.google.ads.mediation.applovin;

import android.content.Context;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public h() {
    }

    public AppLovinSdk a(AppLovinSdkSettings r1, Context r2) {
        return AppLovinSdk.getInstance(r1, r2);
    }

    public AppLovinSdk b(String r1, AppLovinSdkSettings r2, Context r3) {
        return AppLovinSdk.getInstance(r1, r2, r3);
    }

    @NonNull
    public AppLovinSdkSettings c(@NonNull Context r2) {
        if (AppLovinMediationAdapter.appLovinSdkSettings != null) goto L6;
        AppLovinMediationAdapter.appLovinSdkSettings = new AppLovinSdkSettings(r2);
    L6:
        return AppLovinMediationAdapter.appLovinSdkSettings;
    }

    public String d() {
        return AppLovinSdk.VERSION;
    }
}
