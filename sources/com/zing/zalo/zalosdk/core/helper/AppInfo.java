package com.zing.zalo.zalosdk.core.helper;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import com.zing.zalo.zalosdk.core.log.Log;
import java.net.URLEncoder;
import java.security.MessageDigest;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public class AppInfo {
    private static AppInfo __instance;
    private static String applicationHashKey;
    private static String firstRunDate;
    private String appId;
    String appName;
    private String facebookAppId;
    String firstInstallDate;
    String installDate;
    String installerPackageName;
    private boolean isAutoTrackingOpenApp;
    String lastUpdateDate;
    String packageName;
    String preloadChannel;
    int versionCode;
    String versionName;

    private AppInfo(Context r2) {
        this.preloadChannel = "";
        extractBasicAppInfo(r2);
    }

    private void extractBasicAppInfo(Context r5) {
        PackageManager r0 = r5.getPackageManager();     // Catch: Exception -> L9
        String r6 = r5.getPackageName();     // Catch: Exception -> L9
        this.packageName = r6;     // Catch: Exception -> L9
        PackageInfo r7 = r0.getPackageInfo(r6, 4096);     // Catch: Exception -> L9
        ApplicationInfo r1 = r0.getApplicationInfo(this.packageName, TJ.FLAG_FORCESSE3);     // Catch: Exception -> L9
        this.versionName = r7.versionName;     // Catch: Exception -> L9
        this.versionCode = r7.versionCode;     // Catch: Exception -> L9
        this.appName = URLEncoder.encode(String.valueOf(r7.applicationInfo.loadLabel(r0)), "UTF-8");     // Catch: Exception -> L9
        this.installerPackageName = r0.getInstallerPackageName(this.packageName);     // Catch: Exception -> L9
        this.installDate = String.valueOf(r7.firstInstallTime);     // Catch: Exception -> L9
        this.firstInstallDate = String.valueOf(r7.firstInstallTime);     // Catch: Exception -> L9
        this.lastUpdateDate = String.valueOf(r7.lastUpdateTime);     // Catch: Exception -> L9
        Bundle r8 = r1.metaData;     // Catch: Exception -> L9
        String r2 = getStringValue(r8, "com.zing.zalo.zalosdk.appID");     // Catch: Exception -> L9
        this.appId = r2;     // Catch: Exception -> L9
        if (r2 != null) goto L5;
    L6:
        this.appId = getStringValue(r8, "appID");     // Catch: Exception -> L9
    L7:
        this.isAutoTrackingOpenApp = getBooleanValue(r8, "com.zing.zalosdk.configAutoTrackingActivity");     // Catch: Exception -> L9
        this.preloadChannel = getStringValue(r8, "com.zalo.sdk.preloadChannel");     // Catch: Exception -> L9
        this.facebookAppId = getStringValue(r8, "com.facebook.sdk.ApplicationId");     // Catch: Exception -> L9
        return;
    L5:
        if (r2.trim().length() != 0) goto L7;
    L9:
        e = move-exception;
        Log.e("extractBasicAppInfo", e);
    }

    public static String getAppId(Context r0) {
        return getInstance(r0).appId;
    }

    public static Long getAppIdLong(Context r2) {
        return Long.valueOf(Long.parseLong(getInstance(r2).appId));
    L5:
        return 0L;
    }

    public static String getAppName(Context r0) {
        return getInstance(r0).appName;
    }

    public static String getApplicationHashKey(Context r5) {
        String r0 = applicationHashKey;
        if (r0 == null) goto L13;
        return r0;
    L13:
        Signature[] r6 = r5.getPackageManager().getPackageInfo(r5.getPackageName(), 64).signatures;     // Catch: Exception -> L9
        int r1 = r6.length;     // Catch: Exception -> L9
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        Signature r3 = r6[r2];     // Catch: Exception -> L9
        MessageDigest r4 = MessageDigest.getInstance("SHA");     // Catch: Exception -> L9
        r4.update(r3.toByteArray());     // Catch: Exception -> L9
        applicationHashKey = android.util.Base64.encodeToString(r4.digest(), 0).trim();     // Catch: Exception -> L9
        r2 = r2 + 1;
    L12:
        return applicationHashKey;
    L9:
        e = move-exception;
        Log.e("getApplicationHashKey", e);
        goto L12
    }

    private boolean getBooleanValue(Bundle r2, String r3) {
    L6:
        e = move-exception;
        Log.v(e.toString());
        return false;
    L3:
        if (r2.containsKey(r3) == false) goto L12;
        return r2.getBoolean(r3);
    L12:
        return false;
    }

    public static String getFacebookAppId(Context r0) {
        return getInstance(r0).facebookAppId;
    }

    public static String getFirstInstallDate(Context r0) {
        return getInstance(r0).firstInstallDate;
    }

    public static String getFirstRunDate(Context r4) {
        String r0 = firstRunDate;
        if (r0 == null) goto L5;
        return r0;
    L5:
        SharedPreferences r5 = r4.getSharedPreferences("zacPref", 0);
        String r1 = r5.getString("first_run_date", null);
        firstRunDate = r1;
        if (r1 != null) goto L9;
        firstRunDate = String.valueOf(System.currentTimeMillis());
        SharedPreferences.Editor r6 = r5.edit();
        r6.putString("first_run_date", firstRunDate);
        r6.apply();
    L9:
        return firstRunDate;
    }

    public static String getInstallDate(Context r0) {
        return getInstance(r0).installDate;
    }

    public static String getInstallerPackageName(Context r0) {
        return getInstance(r0).installerPackageName;
    }

    public static synchronized AppInfo getInstance(Context r2) {
        monitor-enter(AppInfo.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (__instance != null) goto L7;
        __instance = new AppInfo(r2);     // Catch: Throwable -> L10
    L7:
        AppInfo r3 = __instance;     // Catch: Throwable -> L10
        monitor-exit(AppInfo.class);
        return r3;
    }

    public static String getLastUpdateDate(Context r0) {
        return getInstance(r0).lastUpdateDate;
    }

    public static String getPackageName(Context r0) {
        return getInstance(r0).packageName;
    }

    public static String getPreloadChannel(Context r0) {
        return getInstance(r0).preloadChannel;
    }

    public static String getReferrer(Context r3) {
        return r3.getSharedPreferences("zacCookie", 0).getString("referrer", "");
    L5:
        return "";
    }

    private String getStringValue(Bundle r2, String r3) {
    L6:
        e = move-exception;
        Log.v(e.toString());
    L8:
        String r4 = null;
    L9:
        if (r4 != null) goto L14;
        return "";
    L14:
        return r4;
    L3:
        if (r2.containsKey(r3) == false) goto L8;
        r4 = r2.getString(r3);     // Catch: Exception -> L6
        goto L9
    }

    public static int getVersionCode(Context r0) {
        return getInstance(r0).versionCode;
    }

    public static String getVersionName(Context r0) {
        return getInstance(r0).versionName;
    }

    public static boolean isAutoTrackingOpenApp(Context r0) {
        return getInstance(r0).isAutoTrackingOpenApp;
    }

    public static boolean isPackageExists(Context r1, String r2) {
        r1.getPackageManager().getPackageInfo(r2, TJ.FLAG_FORCESSE3);     // Catch: Exception -> L6
        return true;
    L6:
        return false;
    }

    public static void launchMarketApp(Context r5, String r6) {
        Intent r2 = new Intent("android.intent.action.VIEW");     // Catch: ActivityNotFoundException -> L5
        r2.addFlags(268435456);     // Catch: ActivityNotFoundException -> L5
        r2.setData(Uri.parse("market://details?id=" + r6));     // Catch: ActivityNotFoundException -> L5
        r5.startActivity(r2);     // Catch: ActivityNotFoundException -> L5
        return;
    L5:
        Intent r3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + r6));
        r3.addFlags(268435456);
        r5.startActivity(r3);
    }

    static synchronized void reset() {
        monitor-enter(AppInfo.class);
        __instance = null;     // Catch: Throwable -> L8
        monitor-exit(AppInfo.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
