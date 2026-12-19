package com.huawei.hms.framework.common;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class Utils {
    private static final String TAG = "Utils";

    public Utils() {
    }

    public static long getCurrentTime(boolean r2) {
        if (r2 == false) goto L6;
        return SystemClock.elapsedRealtime();
    L6:
        return System.currentTimeMillis();
    }

    public static boolean is64Bit(Context r6) {
        boolean r1 = false;
        if (r6 != null) goto L7;
        Logger.e(TAG, "Null context, please check it.");
        return false;
    L7:
        if (r6.getApplicationContext() != null) goto L9;
        Context r3 = r6;
    L11:
        if (Build.VERSION.SDK_INT < 23) goto L27;
        return com.facebook.soloader.r.a();
    L27:
        return r3.getPackageManager().getApplicationInfo(r3.getPackageName(), TJ.FLAG_FORCESSE3).nativeLibraryDir.contains("64");
    L16:
        Logger.e(TAG, "Get application info failed: name not found, try to get baseContext.");
        if ((r6 instanceof ContextWrapper) == false) goto L26;
        Context r7 = ((ContextWrapper) r6).getBaseContext();
        if (r7 != null) goto L29;
        Logger.w(TAG, "Get baseContext failed: null. Return default: is64-bit.");
        return true;
    L29:
        r1 = r7.getPackageManager().getApplicationInfo(r7.getPackageName(), TJ.FLAG_FORCESSE3).nativeLibraryDir.contains("64");     // Catch: PackageManager.NameNotFoundException -> L24
    L24:
        Logger.e(TAG, "Get baseContext application info failed: name not found");
        r1 = true;
    L26:
        return r1;
    L9:
        r3 = r6.getApplicationContext();
        goto L11
    }
}
