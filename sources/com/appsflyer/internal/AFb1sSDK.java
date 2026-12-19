package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1sSDK {
    public static Intent AFInAppEventType;
    public Map<String, String> AFInAppEventParameterName;
    public String AFKeystoreWrapper;

    @NonNull
    public final List<String> afDebugLog;
    private final AFb1bSDK afErrorLog;

    @Nullable
    public String[] afInfoLog;
    public long afRDLog;

    @NonNull
    public List<List<String>> valueOf;

    @Nullable
    public DeepLinkListener values;

    public AFb1sSDK(@NonNull AFb1bSDK r2) {
        this.valueOf = new ArrayList();
        this.afDebugLog = new ArrayList();
        this.afErrorLog = r2;
    }

    private static void AFInAppEventParameterName(String r3) {
        AppsFlyerConversionListener r0 = AFa1dSDK.AFInAppEventType().AFInAppEventType;
        if (r0 == null) goto L11;
        AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(r3)));     // Catch: Throwable -> L6
        r0.onAttributionFailure(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        AFLogger.afErrorLog(th.getLocalizedMessage(), th);
        return;
    }

    private boolean AFInAppEventParameterName(Intent r9, Context r10, Map<String, Object> r11) {
        Uri r1 = null;
        if (r9 != null) goto L5;
    L7:
        Uri r2 = null;
    L8:
        Intent r3 = AFInAppEventType;
        if (r3 != null) goto L11;
    L13:
        Uri r0 = null;
    L14:
        if (r9 != null) goto L16;
        AFLogger.afDebugLog("Could not extract deeplink from null intent");
    L36:
        if (r2 != null) goto L38;
        if (r0 != null) goto L45;
        if (r1 != null) goto L52;
        AFLogger.afDebugLog("No deep link detected");
        return false;
    L52:
        if (r9.hasExtra("af_consumed") == true) goto L55;
        r9.putExtra("af_consumed", System.currentTimeMillis());
        valueOf(r10, r11, r1);
        return true;
    L55:
        StringBuilder r12 = new StringBuilder("skipping re-use of previously consumed deep link from push: ");
        r12.append(r1.toString());
        r12.append(" w/af_consumed");
        AFLogger.afInfoLog(r12.toString());
        return false;
    L45:
        if (AFInAppEventType.hasExtra("af_consumed") == true) goto L48;
        AFInAppEventType.putExtra("af_consumed", System.currentTimeMillis());
        valueOf(r10, r11, r0);
        return true;
    L48:
        StringBuilder r13 = new StringBuilder("skipping re-use of previously consumed trampoline deep link: ");
        r13.append(r0.toString());
        r13.append(" w/af_consumed");
        AFLogger.afInfoLog(r13.toString());
        return false;
    L38:
        if (r9.hasExtra("af_consumed") == true) goto L41;
        r9.putExtra("af_consumed", System.currentTimeMillis());
        valueOf(r10, r11, r2);
        return true;
    L41:
        StringBuilder r14 = new StringBuilder("skipping re-use of previously consumed deep link: ");
        r14.append(r2.toString());
        r14.append(" w/af_consumed");
        AFLogger.afInfoLog(r14.toString());
        return false;
    L16:
        Bundle r4 = r9.getExtras();
        if (this.valueOf.isEmpty() == true) goto L36;
        if (r4 == null) goto L36;
        Iterator<List<String>> r5 = this.valueOf.iterator();
    L22:
        if (r5.hasNext() == false) goto L36;
        List<String> r6 = r5.next();
        if (r6 != null) goto L26;
    L25:
        Uri r7 = null;
    L33:
        if (r7 == null) goto L22;
        StringBuilder r8 = new StringBuilder("Found deeplink in push payload at ");
        r8.append(r6.toString());
        AFLogger.afDebugLog(r8.toString());
        AFa1dSDK.values(r11).put("payloadKey", this.valueOf);
        r1 = r7;
        goto L36
    L26:
        Iterator<String> r15 = r6.iterator();
        if (r15.hasNext() == false) goto L25;
        String r16 = r4.getString(r15.next());
        if (r16 == null) goto L25;
        r7 = AFInAppEventType(r16, r15);
        goto L33
    L11:
        if ("android.intent.action.VIEW".equals(r3.getAction()) == false) goto L13;
        r0 = r3.getData();
        goto L14
    L5:
        if ("android.intent.action.VIEW".equals(r9.getAction()) == false) goto L7;
        r2 = r9.getData();
        goto L8
    }

    @Nullable
    private Uri AFInAppEventType(Object r3, Iterator<String> r4) {
    L3:
        if (r3 == JSONObject.NULL) goto L4;
        if (r4.hasNext() == false) goto L7;
        r3 = new JSONObject(r3.toString()).get(r4.next());     // Catch: JSONException -> L17
    L17:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("recursiveSearch error", e);
        return null;
    L7:
        Uri r5 = Uri.parse(r3.toString());
        if (r5 != null) goto L10;
    L14:
        return null;
    L10:
        if (r5.getScheme() == null) goto L14;
        if (r5.getHost() == null) goto L14;
        return r5;
    L4:
        return null;
    }

    private static void valueOf(Map<String, String> r3) {
        AppsFlyerConversionListener r0 = AFa1dSDK.AFInAppEventType().AFInAppEventType;
        if (r0 == null) goto L11;
        StringBuilder r1 = new StringBuilder("Calling onAppOpenAttribution with:\n");     // Catch: Throwable -> L6
        r1.append(r3.toString());     // Catch: Throwable -> L6
        AFLogger.afDebugLog(r1.toString());     // Catch: Throwable -> L6
        r0.onAppOpenAttribution(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        AFLogger.afErrorLog(th.getLocalizedMessage(), th);
        return;
    }

    public final void AFKeystoreWrapper(Map<String, String> r5) {
        if (this.values != null) goto L18;
        valueOf(r5);
        return;
    L18:
        DeepLink r6 = DeepLink.AFKeystoreWrapper(r5);     // Catch: Throwable -> L9 JSONException -> L11
        r6.AFInAppEventParameterName.put("is_deferred", false);     // Catch: Throwable -> L9 JSONException -> L11
        DeepLinkResult r1 = new DeepLinkResult(r6, null);
    L7:
        valueOf(r1);
        return;
    L9:
        th = move-exception;
        valueOf(new DeepLinkResult(null, null));
        throw th;
    L11:
        e = move-exception;
        AFLogger.afErrorLog("[DDL] Error occurred", e, true);     // Catch: Throwable -> L9
        r1 = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
        goto L7
    }

    public final void AFKeystoreWrapper(Map<String, Object> r3, Intent r4, Context r5) {
        AFb1aSDK r0 = (AFb1aSDK) this.afErrorLog;
        if (r5 == null) goto L6;
        AFc1ySDK r1 = r0.AFKeystoreWrapper;
        r1.valueOf = r5.getApplicationContext();
    L6:
        if (AFInAppEventParameterName(r4, r5, r3) == false) goto L8;
    L14:
        this.afErrorLog.afErrorLog().AFKeystoreWrapper("ddl_sent", true);
        return;
    L8:
        if (this.values == null) goto L14;
        if (this.afErrorLog.AFInAppEventParameterName().values.AFKeystoreWrapper("appsFlyerCount", 0) != 0) goto L14;
        if (this.afErrorLog.afErrorLog().AFInAppEventParameterName("ddl_sent") == true) goto L14;
        AFb1rSDK r6 = new AFb1rSDK(this.afErrorLog);
        AFd1xSDK r7 = this.afErrorLog.afWarnLog();
        AFd1lSDK r2 = new AFd1lSDK(r6);
        r7.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r7, r2));
        goto L14
    }

    public final void valueOf(Context r3, Map<String, Object> r4, Uri r5) {
        AFd1iSDK r0 = new AFd1iSDK(r3, r4, r5, this.afDebugLog);
        AFa1dSDK.AFInAppEventType().AFInAppEventType(r3);
        AFd1xSDK r6 = this.afErrorLog.afWarnLog();
        r6.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r6, r0));
        AFInAppEventType = null;
    }

    public final void valueOf(DeepLinkResult r3) {
        if (this.values == null) goto L10;
        StringBuilder r0 = new StringBuilder("[DDL] Calling onDeepLinking with:\n");
        r0.append(r3.toString());
        AFLogger.afDebugLog(r0.toString());
        this.values.onDeepLinking(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        AFLogger.afErrorLog(th.getLocalizedMessage(), th);
        return;
    L10:
        AFLogger.afDebugLog("[DDL] skipping, no callback registered");
    }

    public final void values(String r2, DeepLinkResult.Error r3) {
        if (this.values == null) goto L6;
        AFLogger.afDebugLog("[DDL] Error occurred: ".concat(String.valueOf(r2)));
        valueOf(new DeepLinkResult(null, r3));
        return;
    L6:
        AFInAppEventParameterName(r2);
    }
}
