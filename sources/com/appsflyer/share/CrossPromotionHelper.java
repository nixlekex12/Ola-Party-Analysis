package com.appsflyer.share;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFa1dSDK;
import com.appsflyer.internal.AFb1bSDK;
import com.appsflyer.internal.AFd1nSDK;
import com.appsflyer.internal.AFd1xSDK;
import com.appsflyer.internal.AFg1xSDK;
import com.appsflyer.internal.AFg1zSDK;
import com.facebook.ads.AdSDKNotificationListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CrossPromotionHelper {
    private static String AFKeystoreWrapper = "https://%simpression.%s";

    static {
    }

    public CrossPromotionHelper() {
    }

    @NonNull
    private static LinkGenerator AFKeystoreWrapper(@NonNull Context r2, String r3, String r4, Map<String, String> r5, String r6) {
        LinkGenerator r0 = new LinkGenerator("af_cross_promotion");
        r0.valueOf = r6;
        r0.AFInAppEventType = r3;
        r0.addParameter("af_siteid", r2.getPackageName());
        if (r4 == null) goto L5;
        r0.setCampaign(r4);
    L5:
        if (r5 == null) goto L7;
        r0.addParameters(r5);
    L7:
        String r7 = AppsFlyerProperties.getInstance().getString("advertiserId");
        if (r7 == null) goto L10;
        r0.addParameter("advertising_id", r7);
    L10:
        return r0;
    }

    public static void logAndOpenStore(@NonNull Context r1, String r2, String r3) {
        logAndOpenStore(r1, r2, r3, null);
    }

    public static void logAndOpenStore(@NonNull Context r5, String r6, String r7, Map<String, String> r8) {
        LinkGenerator r9 = AFKeystoreWrapper(r5, r6, r7, r8, String.format(AFg1xSDK.AFInAppEventType, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));
        if (AppsFlyerProperties.getInstance().getBoolean("waitForCustomerId", false) == false) goto L7;
        AFLogger.afInfoLog("CustomerUserId not set, track And Open Store is disabled", true);
        return;
    L7:
        if (AppsFlyerLib.getInstance().isStopped() == false) goto L10;
        AFLogger.afInfoLog("SDK is stopped, track And Open Store is disabled", true);
        return;
    L10:
        if (r8 != null) goto L12;
        r8 = new HashMap();
    L12:
        r8.put("af_campaign", r7);
        AppsFlyerLib.getInstance().logEvent(r5, "af_cross_promotion", r8);
        valueOf(r9.generateLink(), r5, new AFg1zSDK(r5));
    }

    public static void logCrossPromoteImpression(@NonNull Context r1, String r2, String r3) {
        logCrossPromoteImpression(r1, r2, r3, null);
    }

    public static void logCrossPromoteImpression(@NonNull Context r5, String r6, String r7, Map<String, String> r8) {
        if (AppsFlyerProperties.getInstance().getBoolean("waitForCustomerId", false) == false) goto L7;
        AFLogger.afInfoLog("CustomerUserId not set, Promote Impression is disabled", true);
        return;
    L7:
        if (AppsFlyerLib.getInstance().isStopped() == false) goto L10;
        AFLogger.afInfoLog("SDK is stopped, Promote Impression is disabled", true);
        return;
    L10:
        valueOf(AFKeystoreWrapper(r5, r6, r7, r8, String.format(AFKeystoreWrapper, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()})).generateLink(), r5, null);
    }

    public static void setUrl(Map<String, String> r6) {
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L21;
        Map.Entry<String, String> r0 = r7.next();
        String r1 = r0.getValue();
        String r2 = r0.getKey();
        byte r3 = -1;
        int r4 = r2.hashCode();
        if (r4 == 96801) goto L14;
        if (r4 == 120623625) goto L11;
    L16:
        if (r3 != 0) goto L17;
        AFg1xSDK.AFInAppEventType = r1;
        goto L4
    L17:
        if (r3 != 1) goto L4;
        AFKeystoreWrapper = r1;
        goto L4
    L11:
        if (r2.equals(AdSDKNotificationListener.IMPRESSION_EVENT) == false) goto L16;
        r3 = 1;
        goto L16
    L14:
        if (r2.equals("app") == false) goto L16;
        r3 = 0;
        goto L16
    }

    private static void valueOf(@NonNull String r1, @NonNull Context r2, @Nullable AFg1zSDK r3) {
        AFa1dSDK r0 = AFa1dSDK.AFInAppEventType();
        r0.AFInAppEventType(r2);
        AFb1bSDK r4 = r0.AFInAppEventParameterName();
        AFd1nSDK r5 = new AFd1nSDK(r4, r1, r3);
        AFd1xSDK r6 = r4.afWarnLog();
        r6.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r6, r5));
    }
}
