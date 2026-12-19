package com.yy.pushsvc.util;

import android.app.ActivityManager;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.yy.pushsvc.YYPush;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public class AppPackageUtil {
    static Map<String, String> propertyMap;

    static {
        propertyMap = new ConcurrentHashMap();
    }

    public AppPackageUtil() {
    }

    public static synchronized String getAppVersionCode() {
        monitor-enter(AppPackageUtil.class);
        Context r1 = YYPush.getInstance().getContext();     // Catch: Throwable -> L7 Exception -> L9
        String r2 = r1.getPackageManager().getPackageInfo(r1.getPackageName(), 0).versionCode + "";     // Catch: Throwable -> L7 Exception -> L9
        monitor-exit(AppPackageUtil.class);
        return r2;
    L9:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L7
        return "";
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized String getAppVersionName() {
        monitor-enter(AppPackageUtil.class);
        Context r1 = YYPush.getInstance().getContext();     // Catch: Throwable -> L7 Exception -> L9
        String r2 = r1.getPackageManager().getPackageInfo(r1.getPackageName(), 0).versionName;     // Catch: Throwable -> L7 Exception -> L9
        monitor-exit(AppPackageUtil.class);
        return r2;
    L9:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L7
        return "";
    L7:
        th = move-exception;
        throw th;
    }

    public static String getCurrentProcessName(Context r4) {
        int r1 = Process.myPid();     // Catch: Exception -> L13
        ActivityManager r5 = (ActivityManager) r4.getSystemService("activity");     // Catch: Exception -> L13
        if (r5 == null) goto L12;
        Iterator<ActivityManager.RunningAppProcessInfo> r6 = r5.getRunningAppProcesses().iterator();     // Catch: Exception -> L13
    L7:
        if (r6.hasNext() == false) goto L12;
        ActivityManager.RunningAppProcessInfo r2 = r6.next();     // Catch: Exception -> L13
        if (r2.pid != r1) goto L7;
        return r2.processName;
    L12:
        return "";
    L13:
        e = move-exception;
        PushLog.inst().log("AppPackageUtil.getCurrentProcessName error: " + StringUtil.exception2String(e));
        return "";
    }

    public static String getEmuiVersion() {
        Class<?>[] r1 = {String.class};
        Object[] r0 = {"ro.build.version.emui"};
        Class<?> r2 = Class.forName("android.os.SystemProperties");     // Catch: Throwable -> L6
        String r3 = (String) r2.getDeclaredMethod("get", r1).invoke(r2, r0);     // Catch: Throwable -> L6
        PushLog.inst().log("AppPackageUtil.getEmuiVersion version:" + r3);     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(r3) == true) goto L12;
        return r3;
    L12:
        return "";
    L6:
        th = move-exception;
        PushLog.inst().log("AppPackageUtil.getEmuiVersion exception:" + Log.getStackTraceString(th));
        return "";
    }

    public static String getMac(Context r4) {
        WifiManager r5 = (WifiManager) r4.getApplicationContext().getSystemService("wifi");     // Catch: Exception -> L15
        if (r5 == null) goto L14;
        WifiInfo r6 = r5.getConnectionInfo();     // Catch: Exception -> L15
        if (r6 == null) goto L14;
        String r7 = r6.getMacAddress();     // Catch: Exception -> L15
        if (r7 == null) goto L14;
        String r8 = URLEncoder.encode(r7, "UTF-8");     // Catch: Exception -> L12
        if (r8 == null) goto L14;
        return r8;
    L12:
        e = move-exception;
        PushLog.inst().log("AppPackageUtil.getMac error: " + StringUtil.exception2String(e));     // Catch: Exception -> L15
    L14:
        return "YY_FAKE_MAC";
    L15:
        e = move-exception;
        PushLog.inst().log("AppPackageUtil.getMac error: " + StringUtil.exception2String(e));
        return "YY_FAKE_MAC";
    }

    public static String getSystemProperty(String r8) {
        String r1 = "";
        BufferedReader r2 = null;
        Map<String, String> r3 = propertyMap;     // Catch: Throwable -> L22
        if (r3 != null) goto L6;
    L14:
        BufferedReader r4 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + r8).getInputStream()), Segment.SHARE_MINIMUM);     // Catch: Throwable -> L22
        r1 = r4.readLine();     // Catch: Throwable -> L20
        r4.close();     // Catch: Throwable -> L20
        propertyMap.put(r8, r1);     // Catch: Throwable -> L20
        r4.close();     // Catch: Throwable -> L18
        return r1;
    L18:
        th = move-exception;
        PushLog.inst().log("AppPackageUtilException while closing InputStream " + Log.getStackTraceString(th));
        return r1;
    L20:
        th = move-exception;
        String r5 = r1;
        Throwable th = th;
        r2 = r4;
    L41:
        PushLog.inst().log("AppPackageUtilUnable to read sysprop " + r8 + Log.getStackTraceString(th));     // Catch: Throwable -> L32
        if (r2 == null) goto L31;
        r2.close();     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        PushLog.inst().log("AppPackageUtilException while closing InputStream " + Log.getStackTraceString(th));
    L31:
        return r5;
    L32:
        th = move-exception;
        if (r2 != null) goto L47;
    L38:
        throw th;
    L47:
        r2.close();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        PushLog.inst().log("AppPackageUtilException while closing InputStream " + Log.getStackTraceString(th));
        goto L38
    L6:
        if (r3.containsKey(r8) == false) goto L14;
        r5 = propertyMap.get(r8);     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r5) == true) goto L11;
        return r5;
    L11:
        r1 = r5;
    L12:
        th = th;
    L22:
        th = move-exception;
        r5 = r1;
        th = th;
        goto L41
    }

    public static boolean isGtServiceProcess(Context r2) {
        return (r2.getPackageName() + ":pushservice").equals(getCurrentProcessName(r2));
    }

    public static boolean isLimitRegisterJiGuangPushSdk() {
        if (SystemUtil.isXiaoMi() == false) goto L5;
    L9:
        PushLog.inst().log("AppPackageUtil.isLimitRegisterJiGuangPushSdk xiaomi and huawei dont register jiguang");
        return true;
    L5:
        if (SystemUtil.isHuaWei() == true) goto L9;
        return false;
    }
}
