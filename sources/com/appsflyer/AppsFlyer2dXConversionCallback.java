package com.appsflyer;

import androidx.annotation.NonNull;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.share.LinkGenerator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppsFlyer2dXConversionCallback implements AppsFlyerConversionListener, DeepLinkListener, LinkGenerator.ResponseListener {
    public AppsFlyer2dXConversionCallback() {
    }

    private void AFInAppEventType(String r5, String r6) {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L20
        r0.put("status", "failure");     // Catch: JSONException -> L20
        r0.put(RemoteMessageConst.DATA, r6);     // Catch: JSONException -> L20
        byte r7 = -1;
        int r1 = r5.hashCode();     // Catch: JSONException -> L20
        if (r1 == (-1390007222)) goto L11;
        if (r1 == 1050716216) goto L8;
    L13:
        if (r7 == 0) goto L18;
        if (r7 != 1) goto L24;
        onAttributionFailureNative(r0);     // Catch: JSONException -> L20
        return;
    L24:
        return;
    L18:
        onInstallConversionFailureNative(r0);     // Catch: JSONException -> L20
        return;
    L8:
        if (r5.equals("onInstallConversionFailure") == false) goto L13;
        r7 = 0;
        goto L13
    L11:
        if (r5.equals("onAttributionFailure") == false) goto L13;
        r7 = 1;
    L20:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("2dx error", e);
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public void onAppOpenAttribution(Map<String, String> r1) {
        onAppOpenAttributionNative(r1);
    }

    public native void onAppOpenAttributionNative(Object r1);

    @Override // com.appsflyer.AppsFlyerConversionListener
    public void onAttributionFailure(String r2) {
        AFInAppEventType("onInstallConversionFailure", r2);
    }

    public native void onAttributionFailureNative(Object r1);

    @Override // com.appsflyer.AppsFlyerConversionListener
    public void onConversionDataFail(String r2) {
        AFInAppEventType("onAttributionFailure", r2);
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public void onConversionDataSuccess(Map<String, Object> r1) {
        onInstallConversionDataLoadedNative(r1);
    }

    @Override // com.appsflyer.deeplink.DeepLinkListener
    public void onDeepLinking(@NonNull DeepLinkResult r1) {
        onDeepLinkingNative(r1);
    }

    public native void onDeepLinkingNative(@NonNull DeepLinkResult r1);

    public native void onInstallConversionDataLoadedNative(Object r1);

    public native void onInstallConversionFailureNative(Object r1);

    @Override // com.appsflyer.share.LinkGenerator.ResponseListener
    public void onResponse(String r1) {
        onResponseNative(r1);
    }

    @Override // com.appsflyer.share.LinkGenerator.ResponseListener
    public void onResponseError(String r1) {
        onResponseErrorNative(r1);
    }

    public native void onResponseErrorNative(String r1);

    public native void onResponseNative(String r1);
}
