package com.zing.zalo.zalosdk.oauth;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.live.party.R;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.helper.Utils;
import com.zing.zalo.zalosdk.core.log.Log;

/* JADX INFO: loaded from: classes10.dex */
class Utilities {
    Utilities() {
    }

    static boolean a(Context r6) {
        String r1 = AppInfo.getAppId(r6);
        String r2 = AppInfo.getPackageName(r6);
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return false;
    L5:
        PackageManager r7 = r6.getPackageManager();
        Intent r3 = new Intent();
        r3.setPackage(r2);
        r3.setData(Uri.parse("zalo-" + r1 + "://"));
        ComponentName r8 = r3.resolveActivity(r7);
        if (r8 != null) goto L8;
    L11:
        Log.e("ZaloSDK support login via browser from version 2.4.0901");
        Log.e("Please add this activity to your AndroidManifest.xml");
        Log.e("  <activity android:name=\" " + BrowserLoginActivity.class.getName() + " \">");
        Log.e("    <intent-filter>");
        Log.e("      <action android:name=\"android.intent.action.VIEW\" />");
        Log.e("      <category android:name=\"android.intent.category.DEFAULT\" />");
        Log.e("      <category android:name=\"android.intent.category.BROWSABLE\" />");
        Log.e("      <data android:scheme=\"zalo-" + r1 + "\" />");
        Log.e("    </intent-filter>");
        Log.e("  </activity>");
        return false;
    L8:
        if (BrowserLoginActivity.class.getName().equalsIgnoreCase(r8.getClassName()) == false) goto L11;
        return true;
    }

    static boolean b(Context r2) {
        if (Utils.isPermissionGranted(r2, "android.permission.ACCESS_NETWORK_STATE") == true) goto L5;
        return true;
    L5:
        NetworkInfo r3 = ((ConnectivityManager) r2.getSystemService("connectivity")).getActiveNetworkInfo();
        if (r3 != null) goto L8;
        return false;
    L8:
        if (r3.isConnectedOrConnecting() == false) goto L12;
        return true;
    L12:
        return false;
    }

    public static int getVersionCode(Context r1, String r2) {
        PackageInfo r3 = r1.getPackageManager().getPackageInfo(r2, 0);     // Catch: Exception -> L8
        if (r3 == null) goto L6;
        return r3.versionCode;
    L6:
        return -1;
    L11:
        return -1;
    }

    public static void invokeMarketApp(Context r4, String r5) {
        r4.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + r5)));     // Catch: ActivityNotFoundException -> L5
        return;
    L5:
        r4.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + r5)));
    }

    public static boolean isPortait(Context r1) {
        Display r2 = ((WindowManager) r1.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r0 = new DisplayMetrics();
        r2.getMetrics(r0);
        int r3 = r0.widthPixels;
        if (r0.heightPixels <= r3) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isTablet(Context r1) {
        return r1.getResources().getBoolean(R.bool.isTablet);
    }

    public static boolean isZaloInstalled(Context r4) {
        Intent r0 = new Intent("android.intent.action.SEND");
        r0.setComponent(new ComponentName("com.zing.zalo", "com.zing.zalo.ui.TempShareViaActivity"));
        if (r0.resolveActivityInfo(r4.getPackageManager(), 0) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isZaloSupportCallBack(Context r1) {
        if (getVersionCode(r1, "com.zing.zalo") <= 1100123) goto L5;
        return true;
    L5:
        return false;
    }
}
