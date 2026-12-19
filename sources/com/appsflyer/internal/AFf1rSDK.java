package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFf1rSDK extends AFf1pSDK {
    public AFf1rSDK(String r1, String r2, Runnable r3) {
        super(r1, r2, r3);
    }

    protected static boolean AFKeystoreWrapper(@NonNull Context r2) {
        if (AFa1dSDK.AFInAppEventType().AFKeystoreWrapper(AFa1dSDK.AFInAppEventParameterName(r2), false) <= 0) goto L6;
        AFLogger.afRDLog("Install referrer will not load, the counter > 1, ");
        return false;
    L6:
        return true;
    }
}
