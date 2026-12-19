package com.yy.hiidostatis.inner.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class m {
    private static final Handler a = null;
    private static final Map<String, b> b = null;

    static class a extends Handler {
        a(Looper r1) {
            super(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r2) {
            Runnable r0 = r2.getCallback();
            if (r0 == null) goto L5;
            r0.run();
            m.a((b) r2.obj);
            return;
        L5:
            super.handleMessage(r2);
        }
    }

    private static final class b {
        int a;
        final String b;

        private b(String r1) {
            this.b = r1;
        }

        /* synthetic */ b(String r1, a r2) {
            this(r1);
        }
    }

    static {
        a = new a(Looper.getMainLooper());
        b = new HashMap();
    }

    static /* synthetic */ void a(b r0) {
        b(r0);
    }

    private static void b(b r3) {
        Map<String, b> r0 = b;
        monitor-enter(r0);
        int r1 = r3.a - 1;     // Catch: Throwable -> L11
        r3.a = r1;     // Catch: Throwable -> L11
        if (r1 != 0) goto L9;
        String r2 = r3.b;     // Catch: Throwable -> L11
        b r4 = r0.remove(r2);     // Catch: Throwable -> L11
        if (r4 == r3) goto L9;
        r0.put(r2, r4);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private static b c(String r3) {
        Map<String, b> r0 = b;
        monitor-enter(r0);
        b r1 = r0.get(r3);     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        r1 = new b(r3, null);     // Catch: Throwable -> L10
        r0.put(r3, r1);     // Catch: Throwable -> L10
    L7:
        r1.a++;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    public static void d(Runnable r2) {
        e(r2, 0);
    }

    public static void e(Runnable r1, long r2) {
        f("", r1, r2);
    }

    public static void f(String r2, Runnable r3, long r4) {
        if ("".equals(r2) == false) goto L6;
        a.postDelayed(r3, r4);
        return;
    L6:
        long r0 = SystemClock.uptimeMillis() + r4;
        a.postAtTime(r3, c(r2), r0);
    }
}
