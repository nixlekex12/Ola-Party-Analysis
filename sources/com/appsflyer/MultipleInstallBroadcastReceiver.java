package com.appsflyer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import com.appsflyer.internal.AFa1dSDK;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MultipleInstallBroadcastReceiver extends BroadcastReceiver {
    public MultipleInstallBroadcastReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r8, Intent r9) {
        if (r9 != null) goto L32;
        return;
    L32:
        String r3 = r9.getStringExtra("referrer");     // Catch: Throwable -> L8
    L10:
        if (r3 != null) goto L12;
    L15:
        AFLogger.afInfoLog("MultipleInstallBroadcastReceiver called");
        AFa1dSDK.AFInAppEventType().valueOf(r8, r9);
        Iterator<ResolveInfo> r1 = r8.getPackageManager().queryBroadcastReceivers(new Intent("com.android.vending.INSTALL_REFERRER"), 0).iterator();
    L17:
        if (r1.hasNext() == false) goto L29;
        ResolveInfo r2 = r1.next();
        String r4 = r9.getAction();
        if (((PackageItemInfo) r2.activityInfo).packageName.equals(r8.getPackageName()) == false) goto L17;
        if ("com.android.vending.INSTALL_REFERRER".equals(r4) == false) goto L17;
        if (getClass().getName().equals(((PackageItemInfo) r2.activityInfo).name) == true) goto L17;
        StringBuilder r5 = new StringBuilder("trigger onReceive: class: ");
        r5.append(((PackageItemInfo) r2.activityInfo).name);
        AFLogger.afInfoLog(r5.toString());
        ((BroadcastReceiver) Class.forName(((PackageItemInfo) r2.activityInfo).name).newInstance()).onReceive(r8, r9);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        StringBuilder r6 = new StringBuilder("error in BroadcastReceiver ");
        r6.append(((PackageItemInfo) r2.activityInfo).name);
        AFLogger.afErrorLog(r6.toString(), th);
        goto L17
    L29:
        return;
    L12:
        if (AFa1dSDK.AFInAppEventParameterName(r8).getString("referrer", null) == null) goto L15;
        AFa1dSDK.AFInAppEventType().AFInAppEventType(r8, r3);
        return;
    L8:
        th = move-exception;
        AFLogger.afErrorLog("error in BroadcastReceiver ", th);
        r3 = null;
        goto L10
    }
}
