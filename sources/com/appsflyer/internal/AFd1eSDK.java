package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1eSDK extends AFd1gSDK {

    @NonNull
    private final AFe1fSDK AFLogger$LogLevel;

    @NonNull
    private final AFf1kSDK AFVersionDeclaration;

    @NonNull
    private final AFc1tSDK AppsFlyer2dXConversionCallback;

    @NonNull
    private final AFb1fSDK afWarnLog;
    public Map<String, Object> getLevel;

    @NonNull
    private final AppsFlyerProperties init;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1eSDK$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] AFKeystoreWrapper = null;

        static {
            int[] r0 = new int[AFf1pSDK.AFa1vSDK.values().length];
            AFKeystoreWrapper = r0;
            r0[AFf1pSDK.AFa1vSDK.AFInAppEventParameterName.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            AFKeystoreWrapper[AFf1pSDK.AFa1vSDK.valueOf.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public AFd1eSDK(@NonNull AFa1qSDK r1, @NonNull AFb1bSDK r2) {
        super(r1, r2);
        this.AFVersionDeclaration = r2.afErrorLogForExcManagerOnly();
        this.afWarnLog = r2.afErrorLog();
        this.AFLogger$LogLevel = r2.afRDLog();
        this.AppsFlyer2dXConversionCallback = r2.AFLogger();
        this.init = AppsFlyerProperties.getInstance();
        AFd1tSDK r3 = AFd1tSDK.afRDLog;
        this.values.add(r3);
        AFd1tSDK r4 = AFd1tSDK.AFLogger;
        this.values.add(r4);
    }

    @Override // com.appsflyer.internal.AFd1gSDK
    protected final void AFInAppEventParameterName(AFa1qSDK r12) {
        super.AFInAppEventParameterName(r12);
        int r0 = r12.afInfoLog;
        this.AFLogger$LogLevel.values(r0);
        Map r1 = (Map) r12.valueOf().get("meta");
        if (r1 != null) goto L5;
        r1 = new HashMap();
        r12.valueOf().put("meta", r1);
    L5:
        AFf1wSDK r3 = this.AppsFlyer2dXConversionCallback.AFInAppEventParameterName();
        if (r3 == null) goto L29;
        HashMap r4 = new HashMap();
        r4.put("cdn_token", r3.AFInAppEventParameterName);
        String r5 = r3.valueOf;
        if (r5 == null) goto L10;
        r4.put("c_ver", r5);
    L10:
        long r6 = r3.AFKeystoreWrapper;
        if (r6 <= 0) goto L13;
        r4.put("latency", Long.valueOf(r6));
    L13:
        long r7 = r3.AFInAppEventType;
        if (r7 <= 0) goto L16;
        r4.put("delay", Long.valueOf(r7));
    L16:
        int r8 = r3.values;
        if (r8 <= 0) goto L20;
        r4.put("res_code", Integer.valueOf(r8));
    L20:
        if (r3.afRDLog == null) goto L22;
        StringBuilder r9 = new StringBuilder();
        r9.append(r3.afRDLog.getClass().getSimpleName());
        r9.append(": ");
        r9.append(r3.afRDLog.getMessage());
        r4.put("error", r9.toString());
    L22:
        AFf1uSDK r10 = r3.AFLogger;
        if (r10 == null) goto L25;
        r4.put("sig", r10.toString());
    L25:
        String r11 = r3.afDebugLog;
        if (r11 == null) goto L28;
        r4.put("cdn_cache_status", r11);
    L28:
        r1.put("rc", r4);
    L29:
        int r13 = 0;
        if (r0 == 1) goto L38;
        if (r0 != 2) goto L47;
        HashMap r14 = new HashMap(this.AFLogger$LogLevel.AFInAppEventType);
        if (r14.isEmpty() == true) goto L36;
        r1.put("first_launch", r14);
    L36:
        this.AFLogger$LogLevel.valueOf.valueOf("first_launch");
    L47:
        if (r1.isEmpty() == false) goto L49;
        r12.valueOf().remove("meta");
    L49:
        if (r0 > 2) goto L76;
        ArrayList r2 = new ArrayList();
        AFf1pSDK[] r15 = this.AFVersionDeclaration.AFInAppEventParameterName();
        int r16 = r15.length;
    L51:
        if (r13 >= r16) goto L64;
        AFf1pSDK r17 = r15[r13];
        boolean r18 = r17 instanceof AFf1nSDK;
        int r19 = AnonymousClass1.AFKeystoreWrapper[r17.AFLogger.ordinal()];
        if (r19 == 1) goto L59;
        if (r19 != 2) goto L62;
        if (r0 != 2) goto L62;
        if (r18 == true) goto L62;
        HashMap r20 = new HashMap();
        r20.put("source", r17.AFKeystoreWrapper);
        r20.put("response", "TIMEOUT");
        r20.put("type", r17.afInfoLog);
        r2.add(r20);
    L62:
        r13 = r13 + 1;
        goto L51
    L59:
        if (r18 == false) goto L61;
        r12.values("rfr", ((AFf1nSDK) r17).values);
        this.afWarnLog.AFKeystoreWrapper("newGPReferrerSent", true);
    L61:
        r2.add(r17.AFInAppEventParameterName);
        goto L62
    L64:
        if (r2.isEmpty() == true) goto L66;
        r12.values("referrers", r2);
    L66:
        Object r21 = this.getLevel;
        if (r21 == null) goto L77;
        r12.values("fb_ddl", r21);
        return;
    L77:
        return;
    L76:
        return;
    L38:
        if (this.init.getBoolean("waitForCustomerId", false) == false) goto L40;
        r12.valueOf().put("wait_cid", Boolean.toString(true));
    L40:
        HashMap r22 = new HashMap(this.AFLogger$LogLevel.AFKeystoreWrapper);
        this.AFLogger$LogLevel.valueOf.valueOf("ddl");
        if (r22.isEmpty() == true) goto L43;
        r1.put("ddl", r22);
    L43:
        HashMap r23 = new HashMap(this.AFLogger$LogLevel.AFInAppEventType);
        if (r23.isEmpty() == true) goto L47;
        r1.put("first_launch", r23);
        goto L47
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final void AFKeystoreWrapper() {
        super.AFKeystoreWrapper();
        AFe1fSDK r0 = this.AFLogger$LogLevel;
        int r1 = this.afInfoLog.afInfoLog;
        long r2 = System.currentTimeMillis();
        if (r1 != 1) goto L10;
        long r4 = r0.AFLogger;
        if (r4 == 0) goto L8;
        r0.AFInAppEventType.put("net", Long.valueOf(r2 - r4));
        JSONObject r3 = new JSONObject(r0.AFInAppEventType);
        r0.valueOf.valueOf("first_launch", r3.toString());
        return;
    L8:
        AFLogger.afInfoLog("Metrics: launch start ts is missing");
        return;
    }
}
