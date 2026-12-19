package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import com.appsflyer.AppsFlyerLib;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1qSDK extends AFa1qSDK {
    @SuppressLint({"VisibleForTests"})
    public AFe1qSDK(Context r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append(String.format(AFe1sSDK.AFInAppEventType, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));
        r0.append(r6.getPackageName());
        super("Register", r0.toString(), Boolean.FALSE);
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFd1tSDK AFInAppEventType() {
        return AFd1tSDK.afErrorLog;
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final boolean afInfoLog() {
        return false;
    }
}
