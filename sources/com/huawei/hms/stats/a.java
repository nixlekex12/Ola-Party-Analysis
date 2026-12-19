package com.huawei.hms.stats;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.support.log.HMSLog;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static int a;
    public static final Object b = null;

    static {
        b = new Object();
    }

    public static boolean a(Context r5) {
        if (r5 != null) goto L6;
        HMSLog.e("AnalyticsSwitchHolder", "In getBiIsReportSetting, context is null.");
        return false;
    L6:
        PackageManager r3 = r5.getPackageManager();
        if (r3 != null) goto L19;
    L17:
        HMSLog.i("AnalyticsSwitchHolder", "In getBiIsReportSetting, configuration not found for bi report setting.");
        return false;
    L19:
        ApplicationInfo r6 = r3.getPackageInfo(r5.getPackageName(), TJ.FLAG_FORCESSE3).applicationInfo;     // Catch: RuntimeException -> L14 PackageManager.NameNotFoundException -> L16
        if (r6 == null) goto L17;
        Bundle r7 = r6.metaData;     // Catch: RuntimeException -> L14 PackageManager.NameNotFoundException -> L16
        if (r7 == null) goto L17;
        return r7.getBoolean("com.huawei.hms.client.bireport.setting");
    L16:
        HMSLog.e("AnalyticsSwitchHolder", "In getBiIsReportSetting, Failed to read meta data bi report setting.");
    L14:
        e = move-exception;
        HMSLog.e("AnalyticsSwitchHolder", "In getBiIsReportSetting, Failed to read meta data bi report setting.", e);
        goto L17
    }

    public static boolean b(Context r5) {
        if (r5 != null) goto L6;
        HMSLog.e("AnalyticsSwitchHolder", "In getBiSetting, context is null.");
        return false;
    L6:
        PackageManager r3 = r5.getPackageManager();
        if (r3 != null) goto L19;
    L17:
        HMSLog.i("AnalyticsSwitchHolder", "In getBiSetting, configuration not found for bisetting.");
        return false;
    L19:
        ApplicationInfo r6 = r3.getPackageInfo(r5.getPackageName(), TJ.FLAG_FORCESSE3).applicationInfo;     // Catch: RuntimeException -> L14 PackageManager.NameNotFoundException -> L16
        if (r6 == null) goto L17;
        Bundle r7 = r6.metaData;     // Catch: RuntimeException -> L14 PackageManager.NameNotFoundException -> L16
        if (r7 == null) goto L17;
        return r7.getBoolean("com.huawei.hms.client.bi.setting");
    L16:
        HMSLog.e("AnalyticsSwitchHolder", "In getBiSetting, Failed to read meta data bisetting.");
    L14:
        e = move-exception;
        HMSLog.e("AnalyticsSwitchHolder", "In getBiSetting, Failed to read meta data bisetting.", e);
        goto L17
    }

    public static boolean c(Context r6) {
        Object r0 = b;
        monitor-enter(r0);
        boolean r2 = true;
        if (a != 0) goto L32;
        if (r6 != null) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L37
        return true;
    L10:
        if (a(r6) == false) goto L14;
        HMSLog.i("AnalyticsSwitchHolder", "Builder->biReportSetting :true");     // Catch: Throwable -> L37
    L12:
        a = 1;     // Catch: Throwable -> L37
        goto L32
    L14:
        if (b(r6) == false) goto L20;
        HMSLog.i("AnalyticsSwitchHolder", "Builder->biSetting :true");     // Catch: Throwable -> L37
    L16:
        a = 2;     // Catch: Throwable -> L37
        goto L32
    L20:
        if ("CN".equalsIgnoreCase(GrsApp.getInstance().getIssueCountryCode(r6)) == true) goto L12;
        HMSLog.i("AnalyticsSwitchHolder", "not ChinaROM");     // Catch: Throwable -> L37
        int r7 = Settings.Secure.getInt(r6.getContentResolver(), "hw_app_analytics_state");     // Catch: Settings.SettingNotFoundException -> L30 Throwable -> L37
        HMSLog.i("AnalyticsSwitchHolder", "hw_app_analytics_state value is " + r7);     // Catch: Settings.SettingNotFoundException -> L30 Throwable -> L37
        if (r7 != 1) goto L28;
        a = 1;     // Catch: Settings.SettingNotFoundException -> L30 Throwable -> L37
    L40:
    L28:
        a = 2;     // Catch: Settings.SettingNotFoundException -> L30 Throwable -> L37
    L30:
        HMSLog.i("AnalyticsSwitchHolder", "Get OOBE failed");     // Catch: Throwable -> L37
    L32:
        if (a != 1) goto L35;
        r2 = false;
    L35:
        monitor-exit(r0);     // Catch: Throwable -> L37
        return r2;
    L37:
        th = move-exception;
        throw th;
    }
}
