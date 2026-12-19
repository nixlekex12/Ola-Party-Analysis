package com.appsflyer.share;

import android.content.Context;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFa1dSDK;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ShareInviteHelper {
    public ShareInviteHelper() {
    }

    public static LinkGenerator generateInviteUrl(Context r6) {
        AppsFlyerLib r0 = AppsFlyerLib.getInstance();
        String r1 = r0.getAppsFlyerUID(r6);
        String r2 = AppsFlyerProperties.getInstance().getString("oneLinkSlug");
        String r3 = AppsFlyerProperties.getInstance().getString("onelinkDomain");
        AFa1dSDK r4 = (AFa1dSDK) r0;
        String r5 = AFa1dSDK.valueOf();
        LinkGenerator r7 = new LinkGenerator("af_app_invites").setBaseURL(r2, r3, r6.getPackageName()).setReferrerUID(r1).setReferrerCustomerId(r5).addParameter("af_siteid", r6.getPackageName());
        String r8 = AppsFlyerProperties.getInstance().getString("onelinkScheme");
        if (r8 != null) goto L5;
    L7:
        return r7;
    L5:
        if (r8.length() <= 3) goto L7;
        r7.setBaseDeeplink(r8);
        goto L7
    }

    public static void logInvite(Context r3, String r4, Map<String, String> r5) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        AFLogger.afWarnLog("[Invite] Cannot report App-Invite with null/empty channel");
        return;
    L7:
        if (AppsFlyerProperties.getInstance().getBoolean("waitForCustomerId", false) == false) goto L10;
        AFLogger.afInfoLog("CustomerUserId not set, report Invite is disabled", true);
        return;
    L10:
        LinkGenerator r0 = generateInviteUrl(r3);
        r0.addParameters(r5);
        AFLogger.afDebugLog("[Invite] Reporting App-Invite via channel: ".concat(String.valueOf(r4)));
        StringBuilder r6 = new StringBuilder("[Invite] Generated URL: ");
        r6.append(r0.generateLink());
        AFLogger.afDebugLog(r6.toString());
        String r7 = r0.getMediaSource();
        if ("af_app_invites".equals(r7) == false) goto L14;
        r7 = "af_invite";
    L16:
        HashMap r1 = new HashMap();
        if (r0.getUserParams() == null) goto L19;
        r1.putAll(r0.getUserParams());
    L19:
        r1.put("af_channel", r4);
        AppsFlyerLib.getInstance().logEvent(r3, r7, r1);
        return;
    L14:
        if ("af_user_share".equals(r7) == false) goto L16;
        r7 = "af_share";
        goto L16
    }
}
