package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1oSDK extends AFd1wSDK<Void> {
    private final AFb1fSDK afDebugLog;

    @Nullable
    private final Throwable afErrorLog;

    @Nullable
    private final AFc1fSDK<String> afInfoLog;

    public AFe1oSDK(AFd1eSDK r5, AFb1fSDK r6) {
        super(AFd1tSDK.afDebugLog, new AFd1tSDK[]{AFd1tSDK.valueOf}, "GCD-CHECK");
        this.afErrorLog = r5.AFLogger();
        this.afInfoLog = r5.AFLogger;
        this.afDebugLog = r6;
    }

    @Nullable
    private Map<String, Object> afErrorLog() {
        String r0 = this.afDebugLog.AFInAppEventParameterName("attributionId", null);
        if (r0 != null) goto L10;
        return null;
    L10:
        new AFc1iSDK();     // Catch: JSONException -> L7
        return AFc1iSDK.values(r0);
    L7:
        e = move-exception;
        StringBuilder r1 = new StringBuilder("[GCD] Failed to parse GCD response: ");
        r1.append(e.getMessage());
        AFLogger.afErrorLog(r1.toString(), e);
        return null;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final boolean AFInAppEventParameterName() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final long AFInAppEventType() {
        return 1000;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    @NonNull
    public final AFc1bSDK valueOf() throws Exception {
        AFLogger.afDebugLog("[GCD-A01] Loading conversion data. Counter: ".concat(String.valueOf(this.afDebugLog.AFKeystoreWrapper("appsFlyerCount", 0))));
        long r5 = this.afDebugLog.AFInAppEventType("appsflyerConversionDataCacheExpiration", 0);
        if (r5 != 0) goto L5;
    L7:
        Map<String, Object> r1 = afErrorLog();
        if (r1 != null) goto L33;
    L28:
        e = move-exception;
        StringBuilder r2 = new StringBuilder("[GCD] Error executing conversion data callback: ");
        r2.append(e.getLocalizedMessage());
        AFLogger.afErrorLog(r2.toString(), e);
    L31:
        return AFc1bSDK.values;
    L19:
        if (this.afErrorLog == null) goto L22;
        StringBuilder r0 = new StringBuilder("Launch exception: ");     // Catch: Exception -> L28
        r0.append(this.afErrorLog.getMessage());     // Catch: Exception -> L28
        AFe1kSDK.AFInAppEventType(r0.toString());     // Catch: Exception -> L28
        return AFc1bSDK.AFInAppEventType;
    L22:
        AFc1fSDK<String> r3 = this.afInfoLog;     // Catch: Exception -> L28
        if (r3 == null) goto L31;
        if (r3.isSuccessful() == true) goto L31;
        StringBuilder r4 = new StringBuilder("Launch status code: ");     // Catch: Exception -> L28
        r4.append(this.afInfoLog.getStatusCode());     // Catch: Exception -> L28
        AFe1kSDK.AFInAppEventType(r4.toString());     // Catch: Exception -> L28
        return AFc1bSDK.AFInAppEventType;
    L33:
    L14:
        e = move-exception;
        StringBuilder r6 = new StringBuilder("[GCD] Error executing conversion data callback: ");
        r6.append(e.getLocalizedMessage());
        AFLogger.afErrorLog(r6.toString(), e);
    L17:
        return AFc1bSDK.AFInAppEventType;
    L10:
        if (r1.containsKey("is_first_launch") == true) goto L12;
        r1.put("is_first_launch", Boolean.FALSE);     // Catch: Exception -> L14
    L12:
        AFe1kSDK.valueOf(r1);     // Catch: Exception -> L14
        goto L17
    L5:
        if ((System.currentTimeMillis() - r5) <= 5184000000L) goto L7;
        AFLogger.afDebugLog("[GCD-E02] Cached conversion data expired");
        this.afDebugLog.AFKeystoreWrapper("sixtyDayConversionData", true);
        this.afDebugLog.valueOf("attributionId", null);
        this.afDebugLog.AFKeystoreWrapper("appsflyerConversionDataCacheExpiration", 0);
        goto L7
    }
}
