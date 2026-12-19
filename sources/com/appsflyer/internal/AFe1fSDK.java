package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1fSDK {
    public final Map<String, Object> AFInAppEventParameterName;
    public final Map<String, Object> AFInAppEventType;
    public final Map<String, Object> AFKeystoreWrapper;
    public long AFLogger;
    public final long[] afDebugLog;
    public long afErrorLog;
    public long afErrorLogForExcManagerOnly;
    public final long[] afInfoLog;
    public final long[] afRDLog;
    public long afWarnLog;
    public final AFb1fSDK valueOf;
    public long values;

    public AFe1fSDK(AFb1fSDK r8) {
        ConcurrentHashMap r0 = new ConcurrentHashMap();
        this.AFInAppEventType = r0;
        ConcurrentHashMap r1 = new ConcurrentHashMap();
        this.AFKeystoreWrapper = r1;
        ConcurrentHashMap r2 = new ConcurrentHashMap();
        this.AFInAppEventParameterName = r2;
        this.values = 0;
        this.afErrorLog = 0;
        this.afDebugLog = new long[2];
        this.afRDLog = new long[2];
        this.afInfoLog = new long[2];
        this.AFLogger = 0;
        this.afErrorLogForExcManagerOnly = 0;
        this.valueOf = r8;
        r0.putAll(values("first_launch"));
        r1.putAll(values("ddl"));
        r2.putAll(values("gcd"));
        this.afWarnLog = r8.AFInAppEventType("prev_session_dur", 0);
    }

    private Map<String, Object> values(String r4) {
        Map<String, Object> r0 = Collections.emptyMap();
        String r5 = this.valueOf.AFInAppEventParameterName(r4, null);
        if (r5 == null) goto L11;
        return AFa1tSDK.AFInAppEventParameterName(new JSONObject(r5));
    L6:
        e = move-exception;
        AFLogger.afErrorLog("Error while parsing cached json data", e, true);
        return r0;
    L11:
        return r0;
    }

    public final void AFInAppEventType() {
        this.afErrorLog = System.currentTimeMillis();
        if (values() == false) goto L10;
        long r0 = this.values;
        if (r0 == 0) goto L8;
        this.AFInAppEventType.put("init_to_fg", Long.valueOf(this.afErrorLog - r0));
        JSONObject r1 = new JSONObject(this.AFInAppEventType);
        this.valueOf.valueOf("first_launch", r1.toString());
        return;
    L8:
        AFLogger.afInfoLog("Metrics: init ts is missing");
        return;
    }

    public final void AFInAppEventType(DeepLinkResult r3, long r4) {
        this.AFKeystoreWrapper.put("status", r3.getStatus().toString());
        this.AFKeystoreWrapper.put("timeout_value", Long.valueOf(r4));
        JSONObject r5 = new JSONObject(this.AFKeystoreWrapper);
        this.valueOf.valueOf("ddl", r5.toString());
    }

    public final void valueOf(int r8) {
        long r0 = System.currentTimeMillis();
        long r2 = this.afErrorLogForExcManagerOnly;
        if (r2 == 0) goto L5;
        this.AFInAppEventParameterName.put("net", Long.valueOf(r0 - r2));
    L6:
        this.AFInAppEventParameterName.put("retries", Integer.valueOf(r8));
        JSONObject r1 = new JSONObject(this.AFInAppEventParameterName);
        this.valueOf.valueOf("gcd", r1.toString());
        return;
    L5:
        AFLogger.afInfoLog("Metrics: gcdStart ts is missing");
        goto L6
    }

    public final void values(int r7) {
        long r0 = System.currentTimeMillis();
        this.AFLogger = r0;
        if (r7 != 1) goto L10;
        long r2 = this.afErrorLog;
        if (r2 == 0) goto L8;
        this.AFInAppEventType.put("from_fg", Long.valueOf(r0 - r2));
        JSONObject r1 = new JSONObject(this.AFInAppEventType);
        this.valueOf.valueOf("first_launch", r1.toString());
        return;
    L8:
        AFLogger.afInfoLog("Metrics: fg ts is missing");
        return;
    }

    public final void values(AFe1nSDK r3) {
        if (values() == false) goto L6;
        this.AFInAppEventType.put("start_with", r3.toString());
        JSONObject r0 = new JSONObject(this.AFInAppEventType);
        this.valueOf.valueOf("first_launch", r0.toString());
        return;
    }

    public final boolean values() {
        if (this.valueOf.AFKeystoreWrapper("appsFlyerCount", 0) != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
