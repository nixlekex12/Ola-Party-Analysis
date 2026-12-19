package com.appsflyer.internal;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFd1oSDK extends AFd1jSDK<String> {

    @Nullable
    private final PurchaseHandler.PurchaseValidationCallback AFLogger$LogLevel;
    private final AFb1dSDK afInfoLog;

    @NonNull
    private final Map<String, Object> afWarnLog;
    private final AFb1fSDK getLevel;

    public AFd1oSDK(@NonNull AFd1tSDK r3, @NonNull AFd1tSDK[] r4, @NonNull AFb1bSDK r5, @Nullable String r6, Map<String, Object> r7, @Nullable PurchaseHandler.PurchaseValidationCallback r8) {
        super(r3, r4, r5, r6);
        AFb1dSDK r9 = r5.AFInAppEventParameterName();
        this.afInfoLog = r9;
        AFb1fSDK r10 = r5.afErrorLog();
        this.getLevel = r10;
        HashMap r11 = new HashMap(new HashMap(r7));
        r11.put(HiAnalyticsConstant.BI_KEY_APP_ID, r9.AFKeystoreWrapper.valueOf.getPackageName());
        String r12 = AFb1dSDK.AFInAppEventType();
        if (r12 == null) goto L5;
        r11.put("cuid", r12);
    L5:
        Context r13 = r9.AFKeystoreWrapper.valueOf;
        r11.put("app_version_name", AFa1cSDK.values(r13, r13.getPackageName()));
        HashMap r14 = new HashMap();
        AFc1uSDK.AFa1ySDK r15 = AFa1fSDK.AFInAppEventType(r9.AFKeystoreWrapper.valueOf, new HashMap());
        String r0 = null;
        if (r15 == null) goto L8;
        String r16 = r15.values;
    L10:
        if (AFb1tSDK.valueOf(r16) == true) goto L12;
        r14.put("advertising_id", r16);
    L12:
        AFc1uSDK.AFa1ySDK r17 = AFa1fSDK.AFKeystoreWrapper(r9.AFKeystoreWrapper.valueOf.getContentResolver());
        if (r17 == null) goto L15;
        String r18 = r17.values;
    L17:
        if (AFb1tSDK.valueOf(r18) == true) goto L19;
        r14.put("oaid", r18);
    L19:
        AFc1uSDK.AFa1ySDK r19 = AFa1fSDK.AFKeystoreWrapper(r9.AFKeystoreWrapper.valueOf.getContentResolver());
        if (r19 == null) goto L23;
        r0 = r19.values;
    L23:
        if (AFb1tSDK.valueOf(r0) == true) goto L26;
        r14.put("amazon_aid", r0);
    L26:
        if (AppsFlyerProperties.getInstance().getBoolean("deviceTrackingDisabled", false) == true) goto L30;
        String r20 = this.afDebugLog.AFInAppEventType(r10);
        if (AFb1tSDK.valueOf(r20) == true) goto L30;
        r14.put("imei", r20);
    L30:
        r14.put("appsflyer_id", AFb1xSDK.values(new WeakReference(r9.AFKeystoreWrapper.valueOf)));
        StringBuilder r21 = new StringBuilder();
        r21.append(Build.VERSION.SDK_INT);
        r14.put("os_version", r21.toString());
        r14.put(HianalyticsBaseData.SDK_VERSION, AFa1dSDK.AFKeystoreWrapper);
        r11.put("device_data", r14);
        this.afWarnLog = r11;
        this.AFLogger$LogLevel = r8;
        return;
    L15:
        r18 = null;
        goto L17
    L8:
        r16 = null;
        goto L10
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final void AFKeystoreWrapper() {
        super.AFKeystoreWrapper();
        Throwable r0 = AFLogger();
        if (r0 == null) goto L7;
        PurchaseHandler.PurchaseValidationCallback r1 = this.AFLogger$LogLevel;
        if (r1 == null) goto L7;
        r1.onFailure(r0);
    L7:
        ResponseNetwork<String> r2 = this.AFLogger;
        if (r2 == null) goto L13;
        PurchaseHandler.PurchaseValidationCallback r3 = this.AFLogger$LogLevel;
        if (r3 == null) goto L14;
        r3.onResponse(r2);
        return;
    L14:
        return;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final boolean afDebugLog() {
        return true;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    @Nullable
    protected final AppsFlyerRequestListener afErrorLog() {
        return null;
    }

    @NonNull
    protected final Map<String, Object> getLevel() {
        return this.afWarnLog;
    }
}
