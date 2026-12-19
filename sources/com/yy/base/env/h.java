package com.yy.base.env;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import dalvik.system.PathClassLoader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h {
    public static String a(Context r2, String r3) {
        if (r2 != null) goto L6;
        return null;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return null;
    L9:
        return ((PathClassLoader) r2.getClassLoader()).findLibrary(r3);
    }

    public static String b(String r1) {
        return n0.d(a(com.yy.base.g.b, r1));
    }

    public static String c(Application r3) {
        if (p1.G(com.yy.base.g.n) == true) goto L5;
    L12:
        th = move-exception;
        Log.e("IApplicationRoute", "getProcessNameFromProc", th);
    L29:
        BufferedReader r1 = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));     // Catch: Exception -> L16
        String r0 = r1.readLine().trim();     // Catch: Exception -> L16
        r1.close();     // Catch: Exception -> L16
        com.yy.base.g.n = r0;     // Catch: Exception -> L16
        return r0;
    L16:
        int r2 = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> r4 = q1.b(r3).getRunningAppProcesses();
        if (r4 == null) goto L27;
        Iterator<ActivityManager.RunningAppProcessInfo> r5 = r4.iterator();
    L20:
        if (r5.hasNext() == false) goto L39;
        ActivityManager.RunningAppProcessInfo r6 = r5.next();
        if (r6.pid != r2) goto L20;
        if (p1.G(r6.processName) == false) goto L20;
        String r7 = r6.processName;
        com.yy.base.g.n = r7;
        return r7;
    L39:
        return "";
    L27:
        return "";
    L7:
        if (Build.VERSION.SDK_INT < 28) goto L29;
        String r8 = androidx.work.impl.utils.h.a();     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r8) == true) goto L29;
        com.yy.base.g.n = r8;     // Catch: Throwable -> L12
        return r8;
    L5:
        return com.yy.base.g.n;
    }
}
