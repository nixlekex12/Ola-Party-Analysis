package com.appsflyer.internal;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1uSDK {
    public AFf1zSDK AFInAppEventParameterName;
    public final AFb1fSDK AFKeystoreWrapper;
    public long valueOf;
    public long values;

    public AFb1uSDK() {
    }

    public AFb1uSDK(AFb1fSDK r6) {
        this.AFKeystoreWrapper = r6;
        this.AFInAppEventParameterName = AFInAppEventType();
        this.values = r6.AFInAppEventType("af_rc_timestamp", 0);
        this.valueOf = r6.AFInAppEventType("af_rc_max_age", 0);
    }

    @Nullable
    static JSONObject AFInAppEventParameterName(String r5) {
        JSONObject r6 = AFa1tSDK.AFKeystoreWrapper(r5);
        if (r6 != null) goto L22;
    L21:
        return r6;
    L22:
        boolean r0 = AppsFlyerProperties.getInstance().getBoolean("disableProxy", false);     // Catch: Throwable -> L19
        boolean r1 = r6.optBoolean("monitor", false);     // Catch: Throwable -> L19
        AFb1ySDK r2 = AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel();     // Catch: Throwable -> L19
        if (r1 == false) goto L8;
        if (r0 == true) goto L8;
        r2.values();     // Catch: Throwable -> L19
    L10:
        if (r6.has("ol_id") == false) goto L21;
        String r3 = r6.optString("ol_scheme", null);     // Catch: Throwable -> L19
        String r4 = r6.optString("ol_domain", null);     // Catch: Throwable -> L19
        String r7 = r6.optString("ol_ver", null);     // Catch: Throwable -> L19
        if (r3 == null) goto L14;
        AppsFlyerProperties.getInstance().set("onelinkScheme", r3);     // Catch: Throwable -> L19
    L14:
        if (r4 == null) goto L16;
        AppsFlyerProperties.getInstance().set("onelinkDomain", r4);     // Catch: Throwable -> L19
    L16:
        if (r7 == null) goto L21;
        AppsFlyerProperties.getInstance().set("onelinkVersion", r7);     // Catch: Throwable -> L19
    L8:
        r2.AFInAppEventType();     // Catch: Throwable -> L19
        r2.AFKeystoreWrapper();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        StringBuilder r8 = new StringBuilder("Error in handleResponse: ");
        r8.append(th.getMessage());
        AFLogger.afErrorLogForExcManagerOnly(r8.toString(), th);
        AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel().AFInAppEventType();
        AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel().AFKeystoreWrapper();
        goto L21
    }

    @Nullable
    private AFf1zSDK AFInAppEventType() {
        String r0 = this.AFKeystoreWrapper.AFInAppEventParameterName("af_remote_config", null);
        if (r0 != null) goto L11;
        AFLogger.afDebugLog("CFG: No configuration found in cache");
        return null;
    L11:
        return new AFf1zSDK(new String(Base64.decode(r0, 2), Charset.defaultCharset()));
    L8:
        e = move-exception;
        AFLogger.afErrorLog("CFG: Error reading malformed configuration from cache, requires fetching from remote again", e, true);
        return null;
    }
}
