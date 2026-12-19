package com.huawei.hms.push;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s {
    public static final Object a = null;
    public static int b = -1;

    static {
        a = new Object();
    }

    public static boolean a() {
        Class<?> r1 = Class.forName("huawei.cust.HwCfgFilePolicy");     // Catch: InvocationTargetException -> L16 IllegalAccessException -> L17 IllegalArgumentException -> L18 NoSuchMethodException -> L19 NoSuchFieldException -> L20 SecurityException -> L21 ClassNotFoundException -> L22
        int r3 = ((Integer) r1.getDeclaredField("CUST_TYPE_CONFIG").get(r1)).intValue();     // Catch: InvocationTargetException -> L16 IllegalAccessException -> L17 IllegalArgumentException -> L18 NoSuchMethodException -> L19 NoSuchFieldException -> L20 SecurityException -> L21 ClassNotFoundException -> L22
        Method r4 = r1.getDeclaredMethod("getCfgFile", new Class[]{String.class, Integer.TYPE});     // Catch: InvocationTargetException -> L16 IllegalAccessException -> L17 IllegalArgumentException -> L18 NoSuchMethodException -> L19 NoSuchFieldException -> L20 SecurityException -> L21 ClassNotFoundException -> L22
        Object[] r5 = new Object[2];     // Catch: InvocationTargetException -> L16 IllegalAccessException -> L17 IllegalArgumentException -> L18 NoSuchMethodException -> L19 NoSuchFieldException -> L20 SecurityException -> L21 ClassNotFoundException -> L22
        r5[0] = "jars/hwpush.jar";     // Catch: InvocationTargetException -> L16 IllegalAccessException -> L17 IllegalArgumentException -> L18 NoSuchMethodException -> L19 NoSuchFieldException -> L20 SecurityException -> L21 ClassNotFoundException -> L22
        r5[1] = Integer.valueOf(r3);     // Catch: InvocationTargetException -> L16 IllegalAccessException -> L17 IllegalArgumentException -> L18 NoSuchMethodException -> L19 NoSuchFieldException -> L20 SecurityException -> L21 ClassNotFoundException -> L22
        File r2 = (File) r4.invoke(r1, r5);     // Catch: InvocationTargetException -> L16 IllegalAccessException -> L17 IllegalArgumentException -> L18 NoSuchMethodException -> L19 NoSuchFieldException -> L20 SecurityException -> L21 ClassNotFoundException -> L22
        if (r2 != null) goto L12;
    L24:
        return false;
    L12:
        if (r2.exists() == false) goto L24;
        HMSLog.d("CommFun", "get push cust File path success.");     // Catch: InvocationTargetException -> L16 IllegalAccessException -> L17 IllegalArgumentException -> L18 NoSuchMethodException -> L19 NoSuchFieldException -> L20 SecurityException -> L21 ClassNotFoundException -> L22
        return true;
    L22:
        String r6 = "HwCfgFilePolicy ClassNotFoundException";
    L23:
        HMSLog.e("CommFun", r6);
    L17:
        r6 = "check cust exist push IllegalAccessException.";
    L18:
        r6 = "check cust exist push IllegalArgumentException.";
    L20:
        r6 = "check cust exist push NoSuchFieldException.";
    L19:
        r6 = "check cust exist push NoSuchMethodException.";
    L21:
        r6 = "check cust exist push SecurityException.";
    L16:
        r6 = "check cust exist push InvocationTargetException.";
        goto L23
    }

    public static boolean a(Context r5) {
        HMSLog.d("CommFun", "existFrameworkPush:" + b);
        File r3 = new File("/system/framework/hwpush.jar");     // Catch: Exception -> L13
        if (a() == false) goto L8;
    L6:
        HMSLog.d("CommFun", "push jarFile is exist");     // Catch: Exception -> L13
        return true;
    L8:
        if (r3.isFile() == true) goto L6;
        return false;
    L13:
        e = move-exception;
        HMSLog.e("CommFun", "get Apk version faild ,Exception e= " + e.toString());
        return false;
    }

    public static boolean a(JSONObject r0, JSONObject r1, String r2) {
        if (r0 != null) goto L4;
    L8:
        return true;
    L4:
        if (TextUtils.isEmpty(r2) == false) goto L7;
        if (r1 == null) goto L8;
    L7:
        return false;
    }

    public static long b(Context r2) {
    L6:
        HMSLog.e("CommFun", "get nc versionCode error");
        return -1;
    L4:
        return r2.getPackageManager().getPackageInfo("com.huawei.android.pushagent", 16384).versionCode;
    }

    public static boolean b() {
        if (HwBuildEx.VERSION.EMUI_SDK_INT < 21) goto L5;
        return true;
    L5:
        return false;
    }

    public static String c(Context r1) {
        return AGConnectServicesConfig.fromContext(r1).getString("client/project_id");
    }

    public static boolean c() {
        if (HwBuildEx.VERSION.EMUI_SDK_INT >= 19) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean d(Context r5) {
        HMSLog.d("CommFun", "existFrameworkPush:" + b);
        Object r0 = a;
        monitor-enter(r0);
        int r1 = b;     // Catch: Throwable -> L19
        boolean r2 = false;
        if ((-1) == r1) goto L11;
        if (1 != r1) goto L8;
        r2 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return r2;
    L11:
        if (a(r5) == false) goto L13;
        b = 1;     // Catch: Throwable -> L19
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L19
        if (1 != b) goto L23;
        return true;
    L23:
        return false;
    L13:
        b = 0;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
