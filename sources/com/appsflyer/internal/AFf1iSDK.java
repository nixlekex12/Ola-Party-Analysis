package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.miui.referrer.api.GetAppsReferrerClient;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1iSDK extends AFf1rSDK {
    public AFf1iSDK(Runnable r3) {
        super("store", "xiaomi", r3);
    }

    private static boolean AFInAppEventParameterName(@NonNull Context r2) {
        if (AFf1rSDK.AFKeystoreWrapper(r2) == true) goto L14;
        return false;
    L14:
        Class.forName("com.miui.referrer.api.GetAppsReferrerClient");     // Catch: Throwable -> L9 ClassNotFoundException -> L12
        AFLogger.afDebugLog("Xiaomi Install Referrer is allowed");
        return true;
    L12:
        StringBuilder r3 = new StringBuilder("Class ");
        r3.append("com.miui.referrer.api.GetAppsReferrerClient");
        r3.append(" not found");
        AFLogger.afRDLog(r3.toString());
        return false;
    L9:
        th = move-exception;
        AFLogger.afErrorLog("An error occurred while trying to access GetAppsReferrerClient", th);
        return false;
    }

    @Override // com.appsflyer.internal.AFf1pSDK
    public final void values(final Context r3) {
        if (AFInAppEventParameterName(r3) == true) goto L5;
        return;
    L5:
        this.afDebugLog = System.currentTimeMillis();
        this.AFLogger = AFf1pSDK.AFa1vSDK.valueOf;
        addObserver(new AFf1pSDK.AnonymousClass1(this));
        final GetAppsReferrerClient r0 = GetAppsReferrerClient.Companion.newBuilder(r3).build();
        r0.startConnection(new AnonymousClass4(this, r3, r0));
    }
}
