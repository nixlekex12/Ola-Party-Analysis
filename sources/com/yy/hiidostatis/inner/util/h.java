package com.yy.hiidostatis.inner.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class h {
    private static String a;

    static {
    }

    public h() {
    }

    public static String a(Context r4) {
        String r0 = a;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (r4 != null) goto L23;
        return null;
    L23:
        int r1 = Process.myPid();     // Catch: Throwable -> L20
        ActivityManager r5 = (ActivityManager) r4.getSystemService("activity");     // Catch: Throwable -> L20
        if (r5 != null) goto L11;
        return null;
    L11:
        List<ActivityManager.RunningAppProcessInfo> r6 = r5.getRunningAppProcesses();     // Catch: Throwable -> L20
        if (r6 == null) goto L22;
        Iterator<ActivityManager.RunningAppProcessInfo> r7 = r6.iterator();     // Catch: Throwable -> L20
    L15:
        if (r7.hasNext() == false) goto L22;
        ActivityManager.RunningAppProcessInfo r2 = r7.next();     // Catch: Throwable -> L20
        if (r2.pid != r1) goto L15;
        String r8 = r2.processName;     // Catch: Throwable -> L20
        a = r8;     // Catch: Throwable -> L20
        return r8;
    L22:
        return null;
    L20:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(h.class, "getCurProcessName exceptioon: %s", new Object[]{th});
        goto L22
    }

    public static String b(Context r5, String r6) {
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(h.class, "fileName[%s] instead of it,exception on getFileNameBindProcess: %s ", new Object[]{r6, th});
        return r6;
    L4:
        if (d(r5) == true) goto L12;
        return String.format("%s_%s", new Object[]{r6, Integer.valueOf(com.yy.hiidostatis.inner.util.cipher.c.h(a(r5)).hashCode())});
    L12:
        return r6;
    }

    public static boolean c(Context r5) {
        List<ActivityManager.RunningAppProcessInfo> r2 = ((ActivityManager) r5.getSystemService("activity")).getRunningAppProcesses();     // Catch: Throwable -> L15
        String r6 = r5.getPackageName();     // Catch: Throwable -> L15
        Iterator<ActivityManager.RunningAppProcessInfo> r3 = r2.iterator();     // Catch: Throwable -> L15
    L5:
        if (r3.hasNext() == false) goto L14;
        ActivityManager.RunningAppProcessInfo r4 = r3.next();     // Catch: Throwable -> L15
        if (r4.processName.equals(r6) == false) goto L5;
        if (r4.importance == 400) goto L23;
        return false;
    L23:
        return true;
    L14:
        return false;
    L15:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(h.class, "isBackground exceptioon: %s", new Object[]{th});
        return false;
    }

    public static boolean d(Context r3) {
        if (r3 != null) goto L10;
        return false;
    L10:
        return r3.getApplicationInfo().processName.equals(a(r3));
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(h.class, "isMainProcess exceptioon: %s", new Object[]{th});
        return false;
    }
}
