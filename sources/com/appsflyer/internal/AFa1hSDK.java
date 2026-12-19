package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AFa1hSDK implements Runnable {

    @VisibleForTesting
    private static String AFInAppEventParameterName = "https://%ssdk-services.%s/validate-android-signature";
    private static String AFInAppEventType;
    private final WeakReference<Context> AFKeystoreWrapper;
    private final String AFLogger;
    private final String afDebugLog;
    private final String afErrorLog;
    private final String afInfoLog;
    private final String afRDLog;
    private final Map<String, String> afWarnLog;
    private final Intent valueOf;
    private final String values;

    static {
        StringBuilder r0 = new StringBuilder("https://%svalidate.%s/api/v");
        r0.append(AFa1dSDK.AFKeystoreWrapper);
        r0.append("/androidevent?buildnumber=6.11.2&app_id=");
        AFInAppEventType = r0.toString();
    }

    AFa1hSDK(Context r2, String r3, String r4, String r5, String r6, String r7, String r8, Map<String, String> r9, @Nullable Intent r10) {
        this.AFKeystoreWrapper = new WeakReference(r2);
        this.values = r3;
        this.afDebugLog = r4;
        this.afErrorLog = r6;
        this.AFLogger = r7;
        this.afRDLog = r8;
        this.afWarnLog = r9;
        this.afInfoLog = r5;
        this.valueOf = r10;
    }

    private static AFd1gSDK AFInAppEventParameterName(Context r3, @NonNull AFe1bSDK r4) {
        AFa1dSDK.AFInAppEventType().AFInAppEventType(r3);
        AFb1bSDK r5 = AFa1dSDK.AFInAppEventType().AFInAppEventParameterName();
        r4.AFKeystoreWrapper(r5.AFInAppEventParameterName().values.AFKeystoreWrapper("appsFlyerCount", 0));
        AFd1gSDK r0 = new AFd1gSDK(r4, r5);
        AFd1xSDK r6 = r5.afWarnLog();
        r6.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r6, r0));
        return r0;
    }

    static /* synthetic */ String AFInAppEventType(AFa1hSDK r0) {
        return r0.afRDLog;
    }

    private static void AFInAppEventType(boolean r2, String r3, String r4, String r5, String r6) {
        if (AFa1dSDK.AFInAppEventParameterName == null) goto L13;
        StringBuilder r0 = new StringBuilder("Validate callback parameters: ");
        r0.append(r3);
        r0.append(" ");
        r0.append(r4);
        r0.append(" ");
        r0.append(r5);
        AFLogger.afDebugLog(r0.toString());
        if (r2 == false) goto L8;
        AFLogger.afDebugLog("Validate in app purchase success: ".concat(String.valueOf(r6)));
        AFa1dSDK.AFInAppEventParameterName.onValidateInApp();
        return;
    L8:
        AFLogger.afDebugLog("Validate in app purchase failed: ".concat(String.valueOf(r6)));
        AppsFlyerInAppPurchaseValidatorListener r7 = AFa1dSDK.AFInAppEventParameterName;
        if (r6 != null) goto L11;
        r6 = "Failed validating";
    L11:
        r7.onValidateInAppFailure(r6);
        return;
    }

    static /* synthetic */ String AFKeystoreWrapper(AFa1hSDK r0) {
        return r0.AFLogger;
    }

    static /* synthetic */ void AFKeystoreWrapper(boolean r0, String r1, String r2, String r3, String r4) {
        AFInAppEventType(r0, r1, r2, r3, r4);
    }

    static /* synthetic */ String valueOf(AFa1hSDK r0) {
        return r0.afErrorLog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String r1 = this.values;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.length() != 0) goto L8;
        return;
    L8:
        if (AppsFlyerLib.getInstance().isStopped() == false) goto L28;
        return;
    L28:
        Context r2 = this.AFKeystoreWrapper.get();     // Catch: Throwable -> L22
        if (r2 != null) goto L14;
        return;
    L14:
        HashMap r3 = new HashMap();     // Catch: Throwable -> L22
        r3.put("public-key", this.afDebugLog);     // Catch: Throwable -> L22
        r3.put("sig-data", this.afErrorLog);     // Catch: Throwable -> L22
        r3.put("signature", this.afInfoLog);     // Catch: Throwable -> L22
        Object r4 = new HashMap(r3);     // Catch: Throwable -> L22
        Object r5 = this.afWarnLog;     // Catch: Throwable -> L22
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L22
        r6.append(String.format(AFInAppEventType, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));     // Catch: Throwable -> L22
        r6.append(r2.getPackageName());     // Catch: Throwable -> L22
        String r7 = r6.toString();     // Catch: Throwable -> L22
        String r8 = AFa1dSDK.AFInAppEventParameterName(r2).getString("referrer", "");     // Catch: Throwable -> L22
        AFa1qSDK r9 = new AFf1xSDK();     // Catch: Throwable -> L22
        r9.afDebugLog = r8;     // Catch: Throwable -> L22
        AFa1dSDK r10 = AFa1dSDK.AFInAppEventType();     // Catch: Throwable -> L22
        Map<String, Object> r11 = r10.valueOf(r9);     // Catch: Throwable -> L22
        r11.put("price", this.AFLogger);     // Catch: Throwable -> L22
        r11.put("currency", this.afRDLog);     // Catch: Throwable -> L22
        r11.put("receipt_data", r4);     // Catch: Throwable -> L22
        if (r5 == null) goto L17;
        r11.put("extra_prms", r5);     // Catch: Throwable -> L22
    L17:
        r11.putAll(r10.AFInAppEventParameterName().onInstallConversionDataLoadedNative().values());     // Catch: Throwable -> L22
        AFInAppEventParameterName(r2, (AFf1xSDK) r9.AFInAppEventType(r11).AFInAppEventParameterName(r7));     // Catch: Throwable -> L22
        r3.put("dev_key", this.values);     // Catch: Throwable -> L22
        r3.put(HiAnalyticsConstant.BI_KEY_APP_ID, r2.getPackageName());     // Catch: Throwable -> L22
        r3.put("uid", AppsFlyerLib.getInstance().getAppsFlyerUID(r2));     // Catch: Throwable -> L22
        String r12 = AppsFlyerProperties.getInstance().getString("advertiserId");     // Catch: Throwable -> L22
        if (r12 == null) goto L20;
        r3.put("advertiserId", r12);     // Catch: Throwable -> L22
    L20:
        AFe1aSDK r0 = (AFe1aSDK) new AFe1aSDK().AFInAppEventType(r3).AFInAppEventParameterName(String.format(AFInAppEventParameterName, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));     // Catch: Throwable -> L22
        final AFd1gSDK r13 = AFInAppEventParameterName(r2, r0);     // Catch: Throwable -> L22
        r0.valueOf = new AnonymousClass4(this, r13);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        if (AFa1dSDK.AFInAppEventParameterName == null) goto L26;
        AFLogger.afErrorLog("Failed Validate request + ex", th);
        AFInAppEventType(false, this.afErrorLog, this.AFLogger, this.afRDLog, th.getMessage());
    L26:
        AFLogger.afErrorLog(th.getMessage(), th);
    }
}
