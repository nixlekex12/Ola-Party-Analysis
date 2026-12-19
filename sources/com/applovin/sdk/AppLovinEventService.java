package com.applovin.sdk;

import android.content.Intent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinEventService {
    Map<String, Object> getSuperProperties();

    void setSuperProperty(Object r1, String r2);

    void trackCheckout(String r1, Map<String, String> r2);

    void trackEvent(String r1);

    void trackEvent(String r1, Map<String, String> r2);

    void trackInAppPurchase(Intent r1, Map<String, String> r2);
}
