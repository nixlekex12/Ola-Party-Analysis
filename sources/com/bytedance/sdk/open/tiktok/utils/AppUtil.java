package com.bytedance.sdk.open.tiktok.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class AppUtil {
    public AppUtil() {
    }

    public static String buildComponentClassName(String r1, String r2) {
        return r1 + "." + r2;
    }

    public static int getPlatformSDKVersion(Context r2, String r3, String r4) {
        if (r2 != null) goto L5;
    L15:
        return -1;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L15;
        ComponentName r1 = new ComponentName(r3, buildComponentClassName(r3, r4));     // Catch: PackageManager.NameNotFoundException -> L13
        ActivityInfo r5 = r2.getPackageManager().getActivityInfo(r1, TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L13
        if (r5 == null) goto L15;
        Bundle r6 = r5.metaData;     // Catch: PackageManager.NameNotFoundException -> L13
        if (r6 == null) goto L15;
        return r6.getInt("BD_PLATFORM_SDK_VERSION", -1);
    L13:
        e = move-exception;
        e.printStackTrace();
        goto L15
    }
}
