package com.appsflyer.internal;

import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1kSDK {

    @Nullable
    public final AFe1xSDK AFInAppEventType;

    @Nullable
    public final AFe1lSDK valueOf;

    public AFe1kSDK() {
    }

    public AFe1kSDK(JSONObject r13) {
        AFe1lSDK r5 = null;
        if (r13.has("exc_mngr") == true) goto L17;
    L7:
        AFe1xSDK r0 = null;
    L9:
        if (r13.has("meta_data") == true) goto L15;
    L12:
        this.AFInAppEventType = r0;
        this.valueOf = r5;
        return;
    L15:
        JSONObject r14 = r13.getJSONArray("meta_data").optJSONObject(0).optJSONObject(RemoteMessageConst.DATA);     // Catch: Throwable -> L14
        Objects.requireNonNull(r14);     // Catch: Throwable -> L14
        JSONObject r1 = r14;     // Catch: Throwable -> L14
        r5 = new AFe1lSDK(r14.optJSONObject("v1").optDouble("send_rate", 1.0d));     // Catch: Throwable -> L14
        goto L12
    L17:
        JSONObject r2 = r13.getJSONArray("exc_mngr").optJSONObject(0).optJSONObject(RemoteMessageConst.DATA);     // Catch: Throwable -> L6
        Objects.requireNonNull(r2);     // Catch: Throwable -> L6
        JSONObject r3 = r2;     // Catch: Throwable -> L6
        JSONObject r4 = r2.optJSONObject("v1");     // Catch: Throwable -> L6
        r0 = new AFe1xSDK(r4.getString(HiAnalyticsConstant.BI_KEY_SDK_VER), r4.optInt("min", -1), r4.optInt("expire", -1), r4.optLong(RemoteMessageConst.TTL, -1));     // Catch: Throwable -> L6
        goto L9
    }

    static void AFInAppEventType(String r3) {
        AppsFlyerConversionListener r0 = AFa1dSDK.AFInAppEventType().AFInAppEventType;
        if (r0 == null) goto L6;
        AFLogger.afDebugLog("[GCD-A02] Calling onConversionFailure with:\n".concat(String.valueOf(r3)));
        r0.onConversionDataFail(r3);
        return;
    }

    static void valueOf(Map<String, Object> r3) {
        AppsFlyerConversionListener r0 = AFa1dSDK.AFInAppEventType().AFInAppEventType;
        if (r0 == null) goto L6;
        StringBuilder r1 = new StringBuilder("[GCD-A02] Calling onConversionDataSuccess with:\n");
        r1.append(r3.toString());
        AFLogger.afDebugLog(r1.toString());
        r0.onConversionDataSuccess(r3);
        return;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (AFe1kSDK.class != r5.getClass()) goto L19;
        AFe1kSDK r6 = (AFe1kSDK) r5;
        AFe1xSDK r2 = this.AFInAppEventType;
        if (r2 == null) goto L19;
        if (r2.equals(r6.AFInAppEventType) == false) goto L19;
        AFe1lSDK r3 = this.valueOf;
        if (r3 == null) goto L19;
        if (r3.equals(r6.valueOf) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        AFe1xSDK r0 = this.AFInAppEventType;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.hashCode();
    }
}
