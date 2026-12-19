package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    public static class a extends Exception {
        public a(String r1) {
            super(r1);
        }
    }

    public static Object a(Class r3, String r4, Class[] r5, Object[] r6) {
        if (r3 == null) goto L28;
        if (r5 != null) goto L9;
        if (r6 == null) goto L29;
        throw new a("paramsType is null, but params is not null");
    L29:
    L21:
        y.f("hmsSdk", "invokeStaticFun(): cls.getMethod(),No Such Method !");
    L22:
        return null;
    L30:
        return r3.getMethod(r4, r5).invoke(null, r6);
    L19:
        String r7 = "invokeStaticFun(): method invoke Exception!";
    L17:
        y.f("hmsSdk", r7);     // Catch: NoSuchMethodException -> L21
    L18:
        r7 = "invokeStaticFun(): Illegal Argument!";
    L16:
        r7 = "invokeStaticFun(): Invocation Target Exception!";
        goto L17
    L9:
        if (r6 == null) goto L26;
        if (r5.length == r6.length) goto L29;
        throw new a("paramsType len:" + r5.length + " should equal params.len:" + r6.length);
    L26:
        throw new a("paramsType or params should be same");
    L28:
        throw new a("class is null in invokeStaticFun");
    }

    public static Object a(String r1, String r2, Class[] r3, Object[] r4) {
        return a(Class.forName(r1), r2, r3, r4);
    L5:
        String r5 = "invokeStaticFun(): Static function call Exception ";
    L7:
        y.f("hmsSdk", r5);
        return null;
    L6:
        r5 = "invokeStaticFun() Not found class!";
        goto L7
    }

    public static String a() {
        return a("ro.build.version.emui", "");
    }

    @SuppressLint({"HardwareIds"})
    public static String a(Context r1) {
        if (r1 != null) goto L6;
        return "";
    L6:
        return Settings.Secure.getString(r1.getContentResolver(), "android_id");
    }

    public static String a(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return r3;
    L5:
        String r0 = a("android.os.SystemProperties", r2, r3);
        if (TextUtils.isEmpty(r0) == true) goto L8;
        return r0;
    L8:
        return a("com.huawei.android.os.SystemPropertiesEx", r2, r3);
    }

    public static String a(String r5, String r6, String r7) {
        Object r8 = a(r5, "get", new Class[]{String.class, String.class}, new Object[]{r6, r7});
        if (r8 != null) goto L5;
        return r7;
    L5:
        return (String) r8;
    }

    public static String b() {
        String r0 = a("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id", "");
        y.c("hmsSdk", "SystemPropertiesEx: get rom_ver: " + r0);
        if (TextUtils.isEmpty(r0) == false) goto L6;
        String r1 = Build.DISPLAY;
        y.c("hmsSdk", "SystemProperties: get rom_ver: " + r1);
        return r1;
    L6:
        return r0;
    }

    public static String b(Context r3) {
        ApplicationInfo r4 = r3.getPackageManager().getApplicationInfo(r3.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L14
        if (r4 == null) goto L18;
        Bundle r5 = r4.metaData;     // Catch: PackageManager.NameNotFoundException -> L14
        if (r5 == null) goto L19;
        Object r6 = r5.get("CHANNEL");     // Catch: PackageManager.NameNotFoundException -> L14
        if (r6 == null) goto L20;
        String r7 = r6.toString();     // Catch: PackageManager.NameNotFoundException -> L14
        if (r7.length() <= 256) goto L21;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L21:
        return r7;
    L20:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L19:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L18:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L14:
        y.f("hmsSdk", "getChannel(): The packageName is not correct!");
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    }

    public static String c(Context r0) {
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.getPackageName();
    }

    public static String d(Context r3) {
        if (r3 != null) goto L9;
        return "";
    L9:
        return r3.getPackageManager().getPackageInfo(c(r3), 16384).versionName;
    L7:
        y.f("hmsSdk", "getVersion(): The package name is not correct!");
        return "";
    }
}
