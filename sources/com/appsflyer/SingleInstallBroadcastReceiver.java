package com.appsflyer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.appsflyer.internal.AFa1dSDK;

/* JADX INFO: loaded from: classes.dex */
public class SingleInstallBroadcastReceiver extends BroadcastReceiver {
    public SingleInstallBroadcastReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r7, Intent r8) {
        if (r8 != null) goto L22;
        return;
    L22:
        String r2 = r8.getStringExtra("referrer");     // Catch: Throwable -> L8
    L10:
        if (r2 != null) goto L12;
    L15:
        String r0 = AppsFlyerProperties.getInstance().getString("referrer_timestamp");
        long r3 = System.currentTimeMillis();
        if (r0 != null) goto L18;
    L20:
        AFLogger.afInfoLog("SingleInstallBroadcastReceiver called");
        AFa1dSDK.AFInAppEventType().valueOf(r7, r8);
        AppsFlyerProperties.getInstance().set("referrer_timestamp", String.valueOf(System.currentTimeMillis()));
        return;
    L18:
        if ((r3 - Long.parseLong(r0)) >= 2000) goto L20;
        return;
    L12:
        if (AFa1dSDK.AFInAppEventParameterName(r7).getString("referrer", null) == null) goto L15;
        AFa1dSDK.AFInAppEventType().AFInAppEventType(r7, r2);
        return;
    L8:
        th = move-exception;
        AFLogger.afErrorLog("error in BroadcastReceiver ", th);
        r2 = null;
        goto L10
    }
}
