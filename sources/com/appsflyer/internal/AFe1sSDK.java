package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.FirebaseMessagingServiceListener;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1sSDK {

    @VisibleForTesting
    public static String AFInAppEventType;
    public final AFb1fSDK valueOf;

    static {
        StringBuilder r0 = new StringBuilder("https://%sregister.%s/api/v");
        r0.append(AFa1dSDK.valueOf);
        AFInAppEventType = r0.toString();
    }

    public AFe1sSDK(@NonNull Context r2) {
        this.valueOf = AFa1dSDK.AFInAppEventType().valueOf(r2);
    }

    public static boolean AFInAppEventType(@NonNull SharedPreferences r2) {
        return r2.getBoolean("sentRegisterRequestToAF", false);
    }

    public static boolean valueOf(Context r5) {
        if (AppsFlyerLib.getInstance().isStopped() == false) goto L13;
        return false;
    L13:
        Class.forName("com.google.firebase.messaging.FirebaseMessagingService");     // Catch: Throwable -> L9 ClassNotFoundException -> L12
        if (AFa1cSDK.valueOf(r5, new Intent("com.google.firebase.MESSAGING_EVENT", null, r5, FirebaseMessagingServiceListener.class)) == false) goto L11;
        return true;
    L9:
        th = move-exception;
        AFLogger.afErrorLog("An error occurred while trying to verify manifest declarations: ", th);
    L11:
        return false;
    }

    public static void values(String r3) {
        AFb1bSDK r0 = AFa1dSDK.AFInAppEventType().AFInAppEventParameterName();
        AFd1cSDK r1 = new AFd1cSDK(r3, r0);
        AFd1xSDK r4 = r0.afWarnLog();
        r4.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r4, r1));
    }

    @Nullable
    public final AFb1qSDK AFKeystoreWrapper() {
        String r0 = this.valueOf.AFInAppEventParameterName("afUninstallToken", null);
        long r3 = this.valueOf.AFInAppEventType("afUninstallToken_received_time", 0);
        boolean r7 = this.valueOf.AFInAppEventParameterName("afUninstallToken_queued");
        this.valueOf.AFKeystoreWrapper("afUninstallToken_queued", false);
        if (r0 != null) goto L8;
        String r9 = AppsFlyerProperties.getInstance().getString("afUninstallToken");
        if (r9 == null) goto L8;
        String[] r1 = r9.split(",");
        r0 = r1[r1.length - 1];
    L8:
        if (r3 != 0) goto L16;
        String r2 = AppsFlyerProperties.getInstance().getString("afUninstallToken");
        if (r2 == null) goto L16;
        String[] r4 = r2.split(",");
        if (r4.length < 2) goto L16;
        r3 = Long.parseLong(r4[r4.length - 2]);     // Catch: NumberFormatException -> L15
    L16:
        if (r0 != null) goto L18;
        return null;
    L18:
        return new AFb1qSDK(r0, r3, r7);
    }
}
