package com.yy.base;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public final class h {
    private static String a;
    private static String b;
    private static String c;

    static {
    }

    public static void a(@NonNull Activity r0) {
        b(r0.getWindow());
    }

    public static void b(@NonNull Window r7) {
        InputMethodManager r0 = (InputMethodManager) b.a().getSystemService("input_method");
        if (r0 != null) goto L5;
        return;
    L5:
        String[] r2 = {"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"};
        int r3 = 0;
    L6:
        if (r3 >= 4) goto L18;
        Field r4 = InputMethodManager.class.getDeclaredField(r2[r3]);     // Catch: Throwable -> L19
        if (r4.isAccessible() == true) goto L11;
        r4.setAccessible(true);     // Catch: Throwable -> L19
    L11:
        Object r5 = r4.get(r0);     // Catch: Throwable -> L19
        if ((r5 instanceof View) == false) goto L17;
        if (((View) r5).getRootView() != r7.getDecorView().getRootView()) goto L17;
        r4.set(r0, null);     // Catch: Throwable -> L19
    L17:
        r3 = r3 + 1;
        goto L6
    }

    public static String c() {
        String r0 = c;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (b != null) goto L8;
        b = e(b.a());
    L8:
        String r1 = d(b);
        c = r1;
        return r1;
    }

    private static String d(String r3) {
        if (i(r3) == false) goto L13;
        return "";
    L13:
        PackageManager r0 = b.a().getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L10
        PackageInfo r4 = r0.getPackageInfo(r3, 0);     // Catch: PackageManager.NameNotFoundException -> L10
        if (r4 == null) goto L15;
        return r4.applicationInfo.loadLabel(r0).toString();
    L15:
        return "";
    L10:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static String e(Context r1) {
        String r0 = b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r2 = r1.getPackageName();
        b = r2;
        return r2;
    }

    public static String f(Context r1) {
        String r0 = a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r2 = g(r1);
        a = r2;
        return r2;
    }

    private static String g(Context r8) {
    L8:
        th = move-exception;
        Log.e("FrameworkUtil", "getProcessNameInternal", th);
    L10:
        int r1 = Process.myPid();
        if (r8 == null) goto L68;
        if (r1 <= 0) goto L68;
        ActivityManager r9 = (ActivityManager) r8.getSystemService("activity");
        FileInputStream r4 = null;
        if (r9 == null) goto L30;
        List<ActivityManager.RunningAppProcessInfo> r10 = r9.getRunningAppProcesses();
        if (r10 == null) goto L30;
        Iterator<ActivityManager.RunningAppProcessInfo> r11 = r10.iterator();     // Catch: Exception -> L24
    L20:
        if (r11.hasNext() == false) goto L26;
        ActivityManager.RunningAppProcessInfo r5 = r11.next();     // Catch: Exception -> L24
        if (r5.pid != r1) goto L20;
    L27:
        if (r5 == null) goto L30;
        return r5.processName;
    L26:
        r5 = null;
    L24:
        e = move-exception;
        Log.e("FrameworkUtil", "getProcessNameInternal exception:" + e.getMessage());
    L30:
        byte[] r12 = new byte[TJ.FLAG_FORCESSE3];
        FileInputStream r6 = new FileInputStream("/proc/" + r1 + "/cmdline");     // Catch: Throwable -> L52 Exception -> L54
        int r2 = r6.read(r12);     // Catch: Throwable -> L48 Exception -> L50
        if (r2 <= 0) goto L46;
        int r7 = 0;
    L35:
        if (r7 >= r2) goto L40;
        if (r12[r7] <= 0) goto L38;
        r7 = r7 + 1;     // Catch: Throwable -> L48 Exception -> L50
        goto L35
    L38:
        r2 = r7;
    L40:
        String r13 = new String(r12, 0, r2, Charset.forName("UTF-8"));     // Catch: Throwable -> L48 Exception -> L50
        r6.close();     // Catch: Exception -> L43
    L45:
        return r13;
    L43:
        e = move-exception;
        Log.e("FrameworkUtil", e.getMessage());
        goto L45
    L46:
        r6.close();     // Catch: Exception -> L59
    L71:
    L61:
        return "";
    L50:
        e = e;
        r4 = r6;
    L55:
        Log.e("FrameworkUtil", "getProcessNameInternal exception:" + e.getMessage());     // Catch: Throwable -> L52
        if (r4 == null) goto L61;
        r4.close();     // Catch: Exception -> L59
    L48:
        th = th;
        r4 = r6;
    L62:
        if (r4 != null) goto L78;
    L67:
        throw th;
    L78:
        r4.close();     // Catch: Exception -> L65
    L65:
        e = move-exception;
        Log.e("FrameworkUtil", e.getMessage());
    L54:
        e = e;
    L52:
        th = th;
    L59:
        e = move-exception;
        Log.e("FrameworkUtil", e.getMessage());
    L68:
        return "";
    L4:
        if (Build.VERSION.SDK_INT < 28) goto L10;
        String r3 = androidx.work.impl.utils.h.a();     // Catch: Throwable -> L8
        if (TextUtils.isEmpty(r3) == true) goto L10;
        return r3;
    }

    public static boolean h(Context r2) {
        String r0 = r2.getPackageName();
        String r3 = f(r2);
        if (r3 != null) goto L5;
    L6:
        r3 = "";
    L8:
        return r0.equals(r3);
    L5:
        if (r3.length() != 0) goto L8;
        goto L6
    }

    private static boolean i(String r5) {
        if (r5 != null) goto L5;
        return true;
    L5:
        int r1 = r5.length();
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L11;
        if (Character.isWhitespace(r5.charAt(r3)) == false) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }
}
