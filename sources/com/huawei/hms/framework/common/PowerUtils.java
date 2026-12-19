package com.huawei.hms.framework.common;

import android.annotation.SuppressLint;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.PowerManager;
import com.applovin.impl.sdk.m1;

/* JADX INFO: loaded from: classes4.dex */
public class PowerUtils {
    private static final String TAG = "PowerUtils";

    public static final class PowerMode {
        static int POWER_MODE_DEFAULT_RETURN_VALUE = 0;
        static int POWER_SAVER_MODE = 4;
        static String SMART_MODE_STATUS = "SmartModeStatus";

        static {
        }

        public PowerMode() {
        }
    }

    public PowerUtils() {
    }

    public static boolean isAppIdleMode(Context r6) {
        if (r6 == null) goto L16;
        String r2 = r6.getPackageName();
        UsageStatsManager r3 = null;
        int r4 = Build.VERSION.SDK_INT;
        if (r4 < 22) goto L10;
        Object r7 = r6.getSystemService("usagestats");
        if ((r7 instanceof UsageStatsManager) == false) goto L9;
        r3 = (UsageStatsManager) r7;
        goto L10
    L9:
        return false;
    L10:
        if (r3 != null) goto L12;
        Logger.i(TAG, "isAppIdleMode statsManager is null!");
        return false;
    L12:
        if (r4 >= 23) goto L19;
        return false;
    L19:
        return t.a(r3, r2);
    L16:
        Logger.i(TAG, "isAppIdleMode Context is null!");
        return false;
    }

    public static boolean isDozeIdleMode(Context r4) {
        if (r4 == null) goto L19;
        Object r5 = ContextCompat.getSystemService(r4, "power");
        if ((r5 instanceof PowerManager) == false) goto L7;
        PowerManager r6 = (PowerManager) r5;
    L8:
        if (r6 != null) goto L10;
        String r7 = "isDozeIdleMode powerManager is null!";
    L16:
        Logger.i(TAG, r7);
        return false;
    L10:
        if (Build.VERSION.SDK_INT >= 23) goto L21;
        r7 = "isDozeIdleMode is version control state!";
        goto L16
    L21:
        return s.a(r6);
    L13:
        e = move-exception;
        Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
        return false;
    L7:
        r6 = null;
        goto L8
    L19:
        Logger.i(TAG, "isDozeIdleMode Context is null!");
        return false;
    }

    public static boolean isInteractive(Context r2) {
        if (r2 == null) goto L10;
        Object r3 = ContextCompat.getSystemService(r2, "power");
        if ((r3 instanceof PowerManager) == false) goto L10;
        return ((PowerManager) r3).isInteractive();
    L8:
        e = move-exception;
        Logger.i(TAG, "getActiveNetworkInfo failed, exception:" + e.getClass().getSimpleName() + e.getMessage());
    L10:
        return false;
    }

    public static boolean isWhilteList(Context r3) {
        if (r3 == null) goto L15;
        Object r0 = ContextCompat.getSystemService(r3, "power");
        if ((r0 instanceof PowerManager) == false) goto L6;
        PowerManager r1 = (PowerManager) r0;
    L7:
        String r4 = r3.getPackageName();
        if (r1 == null) goto L15;
        if (Build.VERSION.SDK_INT < 23) goto L15;
        return u.a(r1, r4);
    L13:
        e = move-exception;
        Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
        goto L15
    L6:
        r1 = null;
    L15:
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static int readDataSaverMode(Context r5) {
        if (r5 == null) goto L20;
        Object r2 = r5.getSystemService("connectivity");
        if ((r2 instanceof ConnectivityManager) == false) goto L7;
        ConnectivityManager r3 = (ConnectivityManager) r2;
    L8:
        if (r3 == null) goto L18;
        int r4 = Build.VERSION.SDK_INT;
        if (ContextCompat.checkSelfPermission(r5, "android.permission.ACCESS_NETWORK_STATE") == false) goto L13;
        return 0;
    L13:
        if (r3.isActiveNetworkMetered() == true) goto L15;
        Logger.v(TAG, "ConnectType is not Mobile Network!");
        return 0;
    L15:
        if (r4 >= 24) goto L23;
        return 0;
    L23:
        return m1.a(r3);
    L18:
        Logger.i(TAG, "readDataSaverMode Context is null!");
        return 0;
    L7:
        r3 = null;
        goto L8
    L20:
        Logger.i(TAG, "readDataSaverMode manager is null!");
        return 0;
    }

    public static int readPowerSaverMode(Context r4) {
        if (r4 == null) goto L17;
        int r1 = SettingUtil.getSystemInt(r4.getContentResolver(), PowerMode.SMART_MODE_STATUS, PowerMode.POWER_MODE_DEFAULT_RETURN_VALUE);
        if (r1 != PowerMode.POWER_MODE_DEFAULT_RETURN_VALUE) goto L20;
        PowerManager r2 = null;
        Object r5 = ContextCompat.getSystemService(r4, "power");
        if ((r5 instanceof PowerManager) == false) goto L9;
        r2 = (PowerManager) r5;
    L9:
        if (r2 == null) goto L21;
    L15:
        e = move-exception;
        Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
        return r1;
    L11:
        if (r2.isPowerSaveMode() == false) goto L13;
        int r6 = PowerMode.POWER_SAVER_MODE;     // Catch: RuntimeException -> L15
    L22:
        return r6;
    L13:
        r6 = PowerMode.POWER_MODE_DEFAULT_RETURN_VALUE;     // Catch: RuntimeException -> L15
        goto L22
    L21:
        return r1;
    L20:
        return r1;
    L17:
        Logger.i(TAG, "readPowerSaverMode Context is null!");
        return 0;
    }
}
