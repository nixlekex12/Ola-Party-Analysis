package com.bytedance.sdk.component.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.work.impl.utils.h;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class cR {
    private static String pvs;

    private static String icD() {
        Method r1 = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);     // Catch: Throwable -> L8
        r1.setAccessible(true);     // Catch: Throwable -> L8
        Object r2 = r1.invoke(null, new Object[0]);     // Catch: Throwable -> L8
        if ((r2 instanceof String) == false) goto L11;
        return (String) r2;
    L11:
        return null;
    L12:
        return null;
    }

    public static String icD(Context r1) {
        if (TextUtils.isEmpty(pvs) == false) goto L5;
        String r0 = pvs();
        pvs = r0;
        if (TextUtils.isEmpty(r0) == false) goto L9;
        String r2 = icD();
        pvs = r2;
        if (TextUtils.isEmpty(r2) == false) goto L13;
        String r3 = vG(r1);
        pvs = r3;
        return r3;
    L13:
        return pvs;
    L9:
        return pvs;
    L5:
        return pvs;
    }

    private static String pvs() {
        if (Build.VERSION.SDK_INT >= 28) goto L9;
        return null;
    L9:
        return h.a();
    L11:
        return null;
    }

    public static boolean pvs(Context r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.getApplicationContext() != null) goto L7;
        return false;
    L7:
        return TextUtils.equals(r1.getApplicationContext().getPackageName(), icD(r1));
    }

    private static String vG(Context r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r1 = Process.myPid();
        ActivityManager r5 = (ActivityManager) r4.getSystemService("activity");
        if (r5 == null) goto L16;
        List<ActivityManager.RunningAppProcessInfo> r6 = r5.getRunningAppProcesses();
        if (r6 == null) goto L16;
        Iterator<ActivityManager.RunningAppProcessInfo> r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L16;
        ActivityManager.RunningAppProcessInfo r2 = r7.next();
        if (r2.pid != r1) goto L11;
        return r2.processName;
    L16:
        return null;
    }
}
