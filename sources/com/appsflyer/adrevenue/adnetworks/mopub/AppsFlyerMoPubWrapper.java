package com.appsflyer.adrevenue.adnetworks.mopub;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.adrevenue.adnetworks.AFPayload;
import com.appsflyer.adrevenue.adnetworks.AFWrapper;
import com.appsflyer.adrevenue.adnetworks.AppsFlyerAdNetworkEventType;
import com.appsflyer.adrevenue.adnetworks.AppsFlyerAdRevenueWrapperType;
import com.appsflyer.adrevenue.internal.AFChainMap;
import com.mopub.network.ImpressionData;
import com.mopub.network.ImpressionListener;
import com.mopub.network.ImpressionsEmitter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AppsFlyerMoPubWrapper extends AFWrapper implements ImpressionListener {
    private static AppsFlyerMoPubWrapper instance;

    private AppsFlyerMoPubWrapper() {
    }

    public static AppsFlyerMoPubWrapper instance() {
        if (instance != null) goto L6;
        instance = new AppsFlyerMoPubWrapper();
    L6:
        return instance;
    }

    private void trackEvent(AppsFlyerAdNetworkEventType r4, AppsFlyerMoPubEventActionNames r5, Map<AFPayload, Object> r6, @Nullable String r7) {
        HashMap r0 = new HashMap();
        Iterator<Map.Entry<AFPayload, Object>> r8 = r6.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        Map.Entry<AFPayload, Object> r1 = r8.next();
        r0.put(r1.getKey().toString(), r1.getValue());
        goto L4
    L6:
        AFWrapper.event(AppsFlyerAdRevenueWrapperType.MOPUB, r4, r0, r5.toString(), String.valueOf(r7));
    }

    private void trackImpressionLevelData(@NonNull String r3, @Nullable ImpressionData r4) {
        AFChainMap r5 = new AFChainMap().place(AFPayload.AdUnitId, r3);
        if (r4 == null) goto L5;
        r5.place(AFPayload.impressionLevelData, r4.getJsonRepresentation());
    L5:
        trackEvent(AppsFlyerAdNetworkEventType.IMPRESSION_LEVEL_DATA, AppsFlyerMoPubEventActionNames.ImpressionLevelData, r5, null);
    }

    public void onImpression(@NonNull String r1, @Nullable ImpressionData r2) {
        trackImpressionLevelData(r1, r2);
    }

    public void recordImpressionData() {
        ImpressionsEmitter.addListener(this);
    }
}
