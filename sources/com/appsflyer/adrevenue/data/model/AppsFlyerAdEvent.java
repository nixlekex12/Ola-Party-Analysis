package com.appsflyer.adrevenue.data.model;

import android.text.TextUtils;
import com.appsflyer.adrevenue.AppsFlyerAdRevenue;
import com.appsflyer.adrevenue.adnetworks.AppsFlyerAdNetworkEventType;
import com.appsflyer.adrevenue.adnetworks.AppsFlyerAdRevenueWrapperType;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public class AppsFlyerAdEvent {
    private String adNetworkActionName;
    private AppsFlyerAdNetworkEventType adNetworkEventType;
    private AppsFlyerAdRevenueWrapperType adNetworkName;
    private String error;
    private Map<String, Object> payload;

    public AppsFlyerAdEvent(AppsFlyerAdRevenueWrapperType r1, String r2, AppsFlyerAdNetworkEventType r3, Map<String, Object> r4, String r5) {
        this.adNetworkName = r1;
        this.payload = r4;
        this.adNetworkActionName = r2;
        this.adNetworkEventType = r3;
        this.error = r5;
    }

    public String getAdNetworkActionName() {
        return this.adNetworkActionName;
    }

    public AppsFlyerAdNetworkEventType getAdNetworkEventType() {
        return this.adNetworkEventType;
    }

    public AppsFlyerAdRevenueWrapperType getAdNetworkName() {
        return this.adNetworkName;
    }

    public Map<String, Object> getAdNetworkPayload() {
        return this.payload;
    }

    public String getError() {
        return this.error;
    }

    public boolean hasError() {
        if (TextUtils.isEmpty(this.error) == false) goto L5;
    L7:
        return false;
    L5:
        if (this.error.equals("null") == true) goto L7;
        return true;
    }

    public Map<String, Object> toHashMap() {
        HashMap r0 = new HashMap();
        r0.put("name", this.adNetworkName.toString());
        r0.put("event_type", this.adNetworkEventType.toString());
        r0.put("action_name", this.adNetworkActionName);
        r0.put("payload", this.payload);
        if (hasError() == false) goto L6;
        r0.put("error", this.error);
    L6:
        if (this.adNetworkName == AppsFlyerAdRevenueWrapperType.MOPUB) goto L8;
    L12:
        return r0;
    L8:
        if (this.payload.containsKey("network_name") == true) goto L10;
    L11:
        Logger.getLogger(AppsFlyerAdRevenue.class.getName()).warning("No network name or revenue in payload");
        goto L12
    L10:
        if (this.payload.containsKey("publisher_revenue") == true) goto L12;
        goto L11
    }
}
