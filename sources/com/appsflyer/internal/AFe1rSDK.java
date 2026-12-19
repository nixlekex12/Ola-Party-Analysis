package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1rSDK extends AFd1jSDK<Map<String, Object>> {
    private static final List<String> afInfoLog = null;
    private final AFb1dSDK AFLogger$LogLevel;
    private final AFb1fSDK AFVersionDeclaration;

    @Nullable
    private Map<String, Object> afErrorLogForExcManagerOnly;
    private final AFe1fSDK afWarnLog;
    private final AFc1nSDK getLevel;

    @Nullable
    private String onInstallConversionDataLoadedNative;

    static {
        afInfoLog = Arrays.asList(new String[]{"googleplay", "playstore", "googleplaystore"});
    }

    public AFe1rSDK(@NonNull AFb1bSDK r5) {
        super(AFd1tSDK.afDebugLog, new AFd1tSDK[]{AFd1tSDK.valueOf}, r5, "GCD-FETCH");
        this.getLevel = r5.valueOf();
        this.AFVersionDeclaration = r5.afErrorLog();
        this.afWarnLog = r5.afRDLog();
        this.AFLogger$LogLevel = r5.AFInAppEventParameterName();
        this.values.add(AFd1tSDK.values);
        this.values.add(AFd1tSDK.getLevel);
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final boolean AFInAppEventParameterName() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final void AFKeystoreWrapper() {
        super.AFKeystoreWrapper();
        Map<String, Object> r0 = this.afErrorLogForExcManagerOnly;
        String r1 = this.onInstallConversionDataLoadedNative;
        if (r0 == null) goto L6;
        AFe1kSDK.valueOf(r0);
        return;
    L6:
        if (r1 != null) goto L8;
    L11:
        AFe1kSDK.AFInAppEventType("Unknown error");
        return;
    L8:
        if (r1.isEmpty() == true) goto L11;
        AFe1kSDK.AFInAppEventType(r1);
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    public final boolean afDebugLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    @Nullable
    public final AppsFlyerRequestListener afErrorLog() {
        return null;
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    @NonNull
    public final AFc1bSDK valueOf() throws Exception {
        if (this.afDebugLog.valueOf() == true) goto L67;
        AFc1bSDK r4 = AFc1bSDK.values;
        int r6 = 0;
    L6:
        if (r6 > 2) goto L66;
        if (r6 < 2) goto L10;
        boolean r7 = true;
    L11:
        this.afWarnLog.afErrorLogForExcManagerOnly = System.currentTimeMillis();
        AFc1bSDK r8 = super.valueOf();     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        ResponseNetwork r9 = this.AFLogger;     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        if (r9 == null) goto L57;
        int r10 = r9.getStatusCode();     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        if (r10 != 403) goto L18;
    L21:
        boolean r11 = true;
    L23:
        if (r9.isSuccessful() == true) goto L33;
        if (r10 == 404) goto L33;
        if (r7 == true) goto L30;
        if (r11 == true) goto L57;
    L30:
        this.onInstallConversionDataLoadedNative = "Error connection to server: ".concat(String.valueOf(r10));     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        AFc1bSDK r0 = AFc1bSDK.values;     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
    L31:
        this.afWarnLog.valueOf(r6);
        AFLogger.afDebugLog("[GCD-A03] Server retrieving attempt finished");
        return r0;
    L33:
        Map<String, Object> r12 = (Map) r9.getBody();     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        int r13 = r9.getStatusCode();     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        Boolean r14 = (Boolean) r12.get("iscache");     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        if (r13 != 404) goto L36;
        r12.remove("error_reason");     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        r12.remove("status_code");     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        r12.put("af_status", "Organic");     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        r12.put("af_message", "organic install");     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
    L36:
        if (r14 == null) goto L41;
        if (r14.booleanValue() == true) goto L41;
        this.AFVersionDeclaration.AFKeystoreWrapper("appsflyerConversionDataCacheExpiration", System.currentTimeMillis());     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
    L41:
        if (r12.containsKey("af_siteid") == true) goto L43;
    L47:
        r12.put("is_first_launch", Boolean.FALSE);     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        this.AFVersionDeclaration.valueOf("attributionId", new JSONObject(r12).toString());     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        if (this.AFVersionDeclaration.AFInAppEventParameterName("sixtyDayConversionData") == true) goto L50;
        r12.put("is_first_launch", Boolean.TRUE);     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
    L50:
        this.afErrorLogForExcManagerOnly = r12;     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        r0 = AFc1bSDK.AFInAppEventType;     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        goto L31
    L43:
        if (r12.containsKey("af_channel") == false) goto L46;
        StringBuilder r5 = new StringBuilder("[Invite] Detected App-Invite via channel: ");     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        r5.append(r12.get("af_channel"));     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        String r15 = r5.toString();     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
    L45:
        AFLogger.afDebugLog(r15);     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        goto L47
    L46:
        r15 = String.format("[CrossPromotion] App was installed via %s's Cross Promotion", new Object[]{r12.get("af_siteid")});     // Catch: Throwable -> L52 Exception -> L54 AFd1qSDK -> L61
        goto L45
    L18:
        if (r10 >= 500) goto L21;
        r11 = false;
    L57:
        this.afWarnLog.valueOf(r6);
        AFLogger.afDebugLog("[GCD-A03] Server retrieving attempt finished");
        r4 = r8;
        r6 = r6 + 1;
    L52:
        th = move-exception;
        this.afWarnLog.valueOf(r6);
        AFLogger.afDebugLog("[GCD-A03] Server retrieving attempt finished");
        throw th;
    L54:
        e = move-exception;
        StringBuilder r16 = new StringBuilder("[GCD] Error: ");     // Catch: Throwable -> L52
        r16.append(e.getMessage());     // Catch: Throwable -> L52
        AFLogger.afErrorLog(r16.toString(), e);     // Catch: Throwable -> L52
        r8 = AFc1bSDK.values;     // Catch: Throwable -> L52
        if (r7 == false) goto L57;
        this.onInstallConversionDataLoadedNative = e.getMessage();     // Catch: Throwable -> L52
        throw e;     // Catch: Throwable -> L52
    L61:
        e = move-exception;
        AFLogger.afDebugLog("[GCD-E05] AppsFlyer dev key is missing");     // Catch: Throwable -> L52
        this.onInstallConversionDataLoadedNative = "AppsFlyer dev key is missing";     // Catch: Throwable -> L52
        throw e;     // Catch: Throwable -> L52
    L10:
        r7 = false;
        goto L11
    L66:
        return r4;
    L67:
        AFLogger.afDebugLog("[GCD-E03] 'isStopTracking' enabled");
        this.onInstallConversionDataLoadedNative = "'isStopTracking' enabled";
        throw new AFd1rSDK();
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    public final AFc1rSDK<Map<String, Object>> valueOf(@NonNull String r4) {
        String r0 = AFa1dSDK.values(this.AFVersionDeclaration, this.AFLogger$LogLevel.values());
        if (r0 != null) goto L5;
    L10:
        String r1 = "";
    L11:
        AFc1rSDK<Map<String, Object>> r5 = this.getLevel.values(r1, r4);
        StringBuilder r2 = new StringBuilder("[GCD-B01] URL: ");
        r2.append(r5.valueOf.AFInAppEventParameterName);
        AFc1qSDK.AFInAppEventParameterName(r2.toString());
        return r5;
    L5:
        if (r0.trim().isEmpty() == true) goto L10;
        if (afInfoLog.contains(r0.toLowerCase(Locale.getDefault())) == true) goto L9;
        r1 = "-".concat(r0);
        goto L11
    L9:
        AFLogger.afWarnLog(String.format("[GCD] AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", new Object[]{r0}));
        goto L10
    }
}
