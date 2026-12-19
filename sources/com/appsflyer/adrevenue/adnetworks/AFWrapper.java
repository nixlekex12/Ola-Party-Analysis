package com.appsflyer.adrevenue.adnetworks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.adrevenue.AFProxyManager;
import com.appsflyer.adrevenue.data.model.AppsFlyerAdEvent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AFWrapper {
    public AFWrapper() {
    }

    protected static void event(AppsFlyerAdRevenueWrapperType r7, @NonNull AppsFlyerAdNetworkEventType r8, @NonNull Map<String, Object> r9, @NonNull String r10, @Nullable String r11) {
        AFProxyManager.send(new AppsFlyerAdEvent(r7, r10, r8, r9, r11));
    }
}
