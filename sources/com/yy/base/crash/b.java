package com.yy.base.crash;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r1;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static a a;
    private static final ConcurrentHashMap<String, Long> b = null;

    public interface a {
        boolean a(String r1, Throwable r2);
    }

    static {
        b = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a(Object r0) {
        c(r0);
    }

    private static String b(Object r2) {
        if (r2 != null) goto L5;
        return "null";
    L5:
        String r0 = r2.getClass().getName();
        if ((r2 instanceof View) == true) goto L8;
        return r0;
    L8:
        return r0 + "(" + ((View) r2).getId() + ")";
    }

    private static /* synthetic */ void c(Object r1) {
    L12:
        e = move-exception;
        m.e("CrashMonitor", e);
        return;
    L3:
        if ((r1 instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) r1).invalidate();     // Catch: Exception -> L12
        ViewGroup r2 = (ViewGroup) r1;     // Catch: Exception -> L12
    L5:
        r2.requestLayout();     // Catch: Exception -> L12
        return;
    L7:
        if ((r1 instanceof View) == true) goto L9;
        return;
    L9:
        if ((((View) r1).getParent() instanceof ViewGroup) == false) goto L19;
        ((ViewGroup) ((View) r1).getParent()).invalidate();     // Catch: Exception -> L12
        r2 = (ViewGroup) ((View) r1).getParent();     // Catch: Exception -> L12
        goto L5
    }

    public static void d(a r0) {
        a = r0;
    }

    public static boolean e(Object r1, String r2, Runnable r3) {
        if (r3 != null) goto L10;
        return false;
    L10:
        r3.run();     // Catch: Throwable -> L7
        return false;
    L7:
        th = move-exception;
        return f(r1, r2, th);
    }

    public static boolean f(final Object r5, String r6, Throwable r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return false;
    L6:
        m.t(r5, r7);
        if (r7 != null) goto L9;
    L13:
        a r1 = a;
        if (r1 != null) goto L16;
    L17:
        r1.b("Crash by className: " + b(r5) + ". id: " + r6, r7);
    L18:
        ConcurrentHashMap<String, Long> r8 = b;
        Long r2 = r8.get(r6);
        long r3 = System.currentTimeMillis();
        r8.put(r6, Long.valueOf(r3));
        if (r2 != null) goto L21;
    L22:
        u.W(new com.yy.base.crash.a(r5));
    L23:
        return true;
    L21:
        if (Math.abs(r3 - r2.longValue()) <= 20000) goto L23;
    L16:
        if (r1.a(r6, r7) == true) goto L18;
    L9:
        if (r7.getMessage() == null) goto L13;
        if (r7.getMessage().contains("Canvas: trying to use a recycled bitmap") == false) goto L13;
        return true;
    }
}
