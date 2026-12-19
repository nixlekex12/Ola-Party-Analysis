package com.yy.base.thread;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.q;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static int a = -1;
    private static int b = 0;
    private static int c = 10;
    private static ConcurrentHashMap<Integer, b> d;
    private static AtomicInteger e;

    static {
        d = new ConcurrentHashMap();
        e = new AtomicInteger(5);
        c();
    }

    private static int a(int r3, @NonNull b r4) {
        m.l("ThreadBus", "addThread id = " + r3, new Object[0]);
        d.put(Integer.valueOf(r3), r4);
        return r3;
    }

    public static boolean b(int r1, Runnable r2) {
        b r3 = h(r1);
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.d() == false) goto L7;
        r2.run();
        return true;
    L7:
        r3.a(r2);
        return true;
    }

    private static void c() {
        if (g.c() == false) goto L7;
        a = q.a;
        int r0 = 10;
    L5:
        b = r0;
        c = 12;
    L9:
        m.l("ThreadBus", "sBusHighPriority = " + a + ", sBusMiddlePriority = " + b + ", sBusLowPriority = " + c, new Object[0]);
        a(1, new a(Looper.getMainLooper()));
        a(2, new a("ThreadBus-Working", a));
        a(3, new a("ThreadBus-Db", b));
        a(4, new a("ThreadBus-Shit", c));
        return;
    L7:
        if (g.e != 2) goto L9;
        a = q.a;
        r0 = 8;
        goto L5
    }

    public static boolean d() {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean e(int r0, Runnable r1) {
        return h(r0).a(r1);
    }

    public static boolean f(int r0, Runnable r1, long r2) {
        return h(r0).c(r1, r2);
    }

    public static void g(int r0, Runnable r1, Object r2) {
        h(r0).b(r1, r2);
    }

    public static b h(int r1) {
        return d.get(Integer.valueOf(r1));
    }
}
