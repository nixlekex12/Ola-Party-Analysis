package com.appsflyer.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1xSDK {
    public final int AFInAppEventParameterName;
    public final int AFInAppEventType;
    public final String AFKeystoreWrapper;
    public final long values;

    public AFe1xSDK() {
    }

    public AFe1xSDK(String r1, int r2, int r3, long r4) {
        this.AFKeystoreWrapper = r1;
        this.AFInAppEventType = r2;
        this.AFInAppEventParameterName = r3;
        this.values = r4;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L21:
        return false;
    L8:
        if (AFe1xSDK.class != r8.getClass()) goto L21;
        AFe1xSDK r9 = (AFe1xSDK) r8;
        if (this.AFInAppEventType != r9.AFInAppEventType) goto L21;
        if (this.AFInAppEventParameterName != r9.AFInAppEventParameterName) goto L21;
        if (this.values != r9.values) goto L21;
        String r2 = this.AFKeystoreWrapper;
        if (r2 == null) goto L21;
        if (r2.equals(r9.AFKeystoreWrapper) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        String r0 = this.AFKeystoreWrapper;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L7:
        return (((((r1 * 31) + this.AFInAppEventType) * 31) + this.AFInAppEventParameterName) * 31) + ((int) this.values);
    L5:
        r1 = 0;
        goto L7
    }

    public final String valueOf() {
        JSONObject r0 = new JSONObject();
        r0.put(HiAnalyticsConstant.BI_KEY_SDK_VER, this.AFKeystoreWrapper);     // Catch: JSONException -> L6
        r0.put("min", this.AFInAppEventType);     // Catch: JSONException -> L6
        r0.put("expire", this.AFInAppEventParameterName);     // Catch: JSONException -> L6
        r0.put(RemoteMessageConst.TTL, this.values);     // Catch: JSONException -> L6
    L5:
        return r0.toString();
    }
}
