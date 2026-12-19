package com.huawei.hms.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidException;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.common.util.AGCUtils;
import com.huawei.hms.support.log.HMSLog;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class Util {
    private static final String AVAILABLE_LOADED = "availableLoaded";
    private static final Object LOCK_OBJECT = null;
    private static final String META_HMSVERSION_NAME = "com.huawei.hms.version";
    private static final String SERVICE_ACTION = "com.huawei.hms.core.internal";
    private static final String TAG = "Util";
    private static boolean availableInit;
    private static boolean isAvailableAvailable;
    private static String serviceAction;

    static {
        LOCK_OBJECT = new Object();
    }

    public Util() {
    }

    public static int compareHmsVersion(String r6, String r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return -1;
    L6:
        if (TextUtils.isEmpty(r7) == false) goto L9;
        return 1;
    L9:
        if (StringUtil.checkVersion(r6) == true) goto L11;
    L34:
        return 0;
    L11:
        if (StringUtil.checkVersion(r7) == false) goto L34;
        String[] r8 = r6.split("\\.");
        String[] r9 = r7.split("\\.");
        if (2 >= r8.length) goto L34;
        if (2 >= r9.length) goto L34;
        if (Integer.parseInt(r8[0]) <= Integer.parseInt(r9[0])) goto L20;
        return 1;
    L20:
        if (Integer.parseInt(r8[0]) >= Integer.parseInt(r9[0])) goto L23;
        return -1;
    L23:
        if (Integer.parseInt(r8[1]) <= Integer.parseInt(r9[1])) goto L26;
        return 1;
    L26:
        if (Integer.parseInt(r8[1]) >= Integer.parseInt(r9[1])) goto L29;
        return -1;
    L29:
        if (Integer.parseInt(r8[2]) <= Integer.parseInt(r9[2])) goto L32;
        return 1;
    L32:
        if (Integer.parseInt(r8[2]) >= Integer.parseInt(r9[2])) goto L34;
        return -1;
    }

    public static Activity getActiveActivity(Activity r0, Context r1) {
        return UIUtil.getActiveActivity(r0, r1);
    }

    public static String getAppId(Context r0) {
        return AGCUtils.getAppId(r0);
    }

    public static String getAppName(Context r4, String r5) {
        if (r4 != null) goto L7;
        String r6 = "In getAppName, context is null.";
    L5:
        HMSLog.e(TAG, r6);
        return "";
    L7:
        PackageManager r2 = r4.getPackageManager();
        if (r2 != null) goto L19;
        r6 = "In getAppName, Failed to get 'PackageManager' instance.";
        goto L5
    L19:
    L18:
        r6 = "In getAppName, Failed to get app name.";
        goto L5
    L11:
        if (TextUtils.isEmpty(r5) == false) goto L13;
        r5 = r4.getPackageName();     // Catch: Throwable -> L18
    L13:
        CharSequence r7 = r2.getApplicationLabel(r2.getApplicationInfo(r5, TJ.FLAG_FORCESSE3));     // Catch: Throwable -> L18
        if (r7 == null) goto L21;
        return r7.toString();
    L21:
        return "";
    }

    public static String getCpId(Context r0) {
        return AGCUtils.getCpId(r0);
    }

    public static int getHmsVersion(Context r5) {
        PackageManager r1 = r5.getPackageManager();
        if (r1 != null) goto L23;
        HMSLog.e(TAG, "In getHmsVersion, Failed to get 'PackageManager' instance.");
        return 0;
    L23:
        ApplicationInfo r6 = r1.getPackageInfo(r5.getPackageName(), TJ.FLAG_FORCESSE3).applicationInfo;     // Catch: RuntimeException -> L18 AndroidException -> L21
        if (r6 == null) goto L16;
        Bundle r7 = r6.metaData;     // Catch: RuntimeException -> L18 AndroidException -> L21
        if (r7 == null) goto L16;
        Object r8 = r7.get(META_HMSVERSION_NAME);     // Catch: RuntimeException -> L18 AndroidException -> L21
        if (r8 == null) goto L16;
        String r9 = String.valueOf(r8);     // Catch: RuntimeException -> L18 AndroidException -> L21
        if (TextUtils.isEmpty(r9) == true) goto L16;
        return StringUtil.convertVersion2Integer(r9);
    L16:
        HMSLog.i(TAG, "In getHmsVersion, Failed to read meta data for the HMS VERSION.");     // Catch: RuntimeException -> L18 AndroidException -> L21
        return 0;
    L21:
        HMSLog.e(TAG, "In getHmsVersion, Failed to read meta data for the HMS VERSION.");
        return 0;
    L18:
        e = move-exception;
        HMSLog.e(TAG, "In getHmsVersion, Failed to read meta data for the HMS VERSION.", e);
        return 0;
    }

    public static String getNetType(Context r0) {
        return SystemUtils.getNetType(r0);
    }

    public static String getProcessName(Context r0, int r1) {
        return UIUtil.getProcessName(r0, r1);
    }

    @Deprecated
    public static String getProductCountry() {
        String r0 = getSystemProperties("ro.product.locale.region", "");
        if (TextUtils.isEmpty(r0) == true) goto L5;
        return r0;
    L5:
        String r1 = getSystemProperties("ro.product.locale", "");
        if (TextUtils.isEmpty(r1) == true) goto L11;
        int r2 = r1.lastIndexOf("-");
        if (r2 == (-1)) goto L11;
        return r1.substring(r2 + 1);
    L11:
        String r3 = SystemUtils.getLocalCountry();
        if (TextUtils.isEmpty(r3) == false) goto L14;
        return "";
    L14:
        return r3;
    }

    public static String getServiceActionMetadata(Context r3) {
        String r0 = serviceAction;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intent r1 = new Intent("com.huawei.hms.core.internal");
        r1.setPackage(r3.getPackageName());
        if (r3.getPackageManager().resolveService(r1, TJ.FLAG_FORCESSE3) == null) goto L9;
        serviceAction = "com.huawei.hms.core.internal";
        return "com.huawei.hms.core.internal";
    L9:
        serviceAction = "";
        return "";
    }

    public static String getSystemProperties(String r0, String r1) {
        return SystemUtils.getSystemProperties(r0, r1);
    }

    public static Activity getValidActivity(Activity r1, Activity r2) {
        if (r1 != null) goto L4;
    L5:
        if (r2 != null) goto L7;
    L10:
        return null;
    L7:
        if (r2.isFinishing() == true) goto L10;
        return r2;
    L4:
        if (r1.isFinishing() == true) goto L5;
        return r1;
    }

    public static boolean isAvailableLibExist(Context r5) {
        Object r0 = LOCK_OBJECT;
        monitor-enter(r0);
    L27:
        th = move-exception;
        throw th;
    L5:
        if (availableInit == true) goto L24;
        boolean r1 = false;
        PackageManager r2 = r5.getPackageManager();     // Catch: Throwable -> L27
        if (r2 != null) goto L32;
        HMSLog.e(TAG, "In isAvailableLibExist, Failed to get 'PackageManager' instance.");     // Catch: Throwable -> L27
    L19:
        r1 = true;
    L23:
        isAvailableAvailable = r1;     // Catch: Throwable -> L27
        availableInit = true;     // Catch: Throwable -> L27
        goto L24
    L32:
        ApplicationInfo r6 = r2.getPackageInfo(r5.getPackageName(), TJ.FLAG_FORCESSE3).applicationInfo;     // Catch: RuntimeException -> L20 AndroidException -> L22 Throwable -> L27
        if (r6 == null) goto L23;
        Bundle r7 = r6.metaData;     // Catch: RuntimeException -> L20 AndroidException -> L22 Throwable -> L27
        if (r7 == null) goto L23;
        Object r8 = r7.get(AVAILABLE_LOADED);     // Catch: RuntimeException -> L20 AndroidException -> L22 Throwable -> L27
        if (r8 == null) goto L23;
        if (String.valueOf(r8).equalsIgnoreCase("yes") == false) goto L23;
        HMSLog.i(TAG, "available exist: true");     // Catch: RuntimeException -> L20 AndroidException -> L22 Throwable -> L27
    L22:
        HMSLog.e(TAG, "In isAvailableLibExist, Failed to read meta data for the availableLoaded.");     // Catch: Throwable -> L27
    L20:
        e = move-exception;
        HMSLog.e(TAG, "In isAvailableLibExist, Failed to read meta data for the availableLoaded.", e);     // Catch: Throwable -> L27
    L24:
        monitor-exit(r0);     // Catch: Throwable -> L27
        HMSLog.i(TAG, "available exist: " + isAvailableAvailable);
        return isAvailableAvailable;
    }

    public static boolean isChinaROM() {
        return SystemUtils.isChinaROM();
    }

    public static boolean isEMUI() {
        return SystemUtils.isEMUI();
    }

    public static void unBindServiceCatchException(Context r3, ServiceConnection r4) {
        HMSLog.i(TAG, "Trying to unbind service from " + r4);     // Catch: Exception -> L5
        r3.unbindService(r4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        HMSLog.e(TAG, "On unBindServiceException:" + e.getMessage());
    }
}
