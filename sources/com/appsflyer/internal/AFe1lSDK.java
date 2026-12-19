package com.appsflyer.internal;

import android.content.Context;
import android.os.Build;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1lSDK {
    public final double values;

    public AFe1lSDK() {
    }

    public AFe1lSDK(double r1) {
        this.values = r1;
    }

    public static boolean AFInAppEventType(Context r2) {
        if (Build.VERSION.SDK_INT < 26) goto L12;
        return s.a(r2.getPackageManager());
    L12:
        r2.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");     // Catch: ClassNotFoundException -> L9
        return true;
    L9:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("InstantAppsRuntime not found", e, true);
        return false;
    }
}
