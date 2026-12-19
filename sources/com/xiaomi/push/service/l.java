package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class l {
    public static ComponentName a(Context r2, Intent r3) {
        if (r3 == null) goto L12;
        ResolveInfo r4 = r2.getPackageManager().resolveActivity(r3, 65536);     // Catch: Exception -> L9
        if (r4 == null) goto L13;
        ActivityInfo r5 = r4.activityInfo;     // Catch: Exception -> L9
        return new ComponentName(r5.packageName, r5.name);
    L13:
        return null;
    L14:
        return null;
    L12:
        return null;
    }

    public static boolean a(Context r1, ComponentName r2) {
        new Intent().setComponent(r2);     // Catch: Exception -> L5
        r1.getPackageManager().getActivityInfo(r2, TJ.FLAG_FORCESSE3);     // Catch: Exception -> L5
        return true;
    L5:
        return false;
    }
}
