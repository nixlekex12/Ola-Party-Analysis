package com.appsflyer;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface AppsFlyerConversionListener {
    void onAppOpenAttribution(Map<String, String> r1);

    void onAttributionFailure(String r1);

    void onConversionDataFail(String r1);

    void onConversionDataSuccess(Map<String, Object> r1);
}
