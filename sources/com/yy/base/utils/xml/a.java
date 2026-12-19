package com.yy.base.utils.xml;

import android.app.ActivityManager;
import android.os.Looper;
import com.yy.base.utils.q1;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static long a;
    private static HashMap<String, SimpleDateFormat> b;
    private static int c;

    static {
        b = new HashMap();
        c = -1;
    }

    public static SimpleDateFormat a(String r2) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L9;
        SimpleDateFormat r0 = b.get(r2);
        if (r0 != null) goto L10;
        SimpleDateFormat r1 = new SimpleDateFormat(r2);
        b.put(r2, r1);
        return r1;
    L10:
        return r0;
    L9:
        return new SimpleDateFormat(r2);
    }

    public static SimpleDateFormat b(String r4) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L9;
        HashMap<String, SimpleDateFormat> r0 = b;
        StringBuilder r1 = new StringBuilder();
        r1.append(r4);
        Locale r2 = Locale.US;
        r1.append(r2);
        SimpleDateFormat r3 = r0.get(r1.toString());
        if (r3 != null) goto L10;
        SimpleDateFormat r5 = new SimpleDateFormat(r4, r2);
        b.put(r4 + r2, r5);
        return r5;
    L10:
        return r3;
    L9:
        return new SimpleDateFormat(r4, Locale.US);
    }

    public static int c() {
        int r1 = c;
        if (r1 <= 0) goto L12;
        return r1;
    L12:
        ActivityManager.MemoryInfo r2 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L8
        q1.b(com.yy.base.b.a()).getMemoryInfo(r2);     // Catch: Throwable -> L8
        c = (int) (r2.totalMem >>> 20);     // Catch: Throwable -> L8
        com.yy.base.a.l("CommonUtils", "getTotalMemory() " + c, new Object[0]);     // Catch: Throwable -> L8
    L11:
        return c;
    L8:
        th = move-exception;
        com.yy.base.a.c("CommonUtils", "getTotalMemory()" + th.toString(), new Object[0]);
        goto L11
    }

    public static boolean d() {
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean e(long r5) {
        long r0 = System.currentTimeMillis();
        if ((r0 - a) >= r5) goto L6;
        return true;
    L6:
        a = r0;
        return false;
    }
}
