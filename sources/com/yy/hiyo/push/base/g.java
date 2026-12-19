package com.yy.hiyo.push.base;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.r;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes9.dex */
public class g {
    private static volatile c a;
    private static volatile d b;
    private static volatile Class c;
    private static final AtomicLong d = null;

    static {
        d = new AtomicLong(0);
    }

    private g() {
    }

    public static /* synthetic */ void a() {
        f();
    }

    public static void b() {
        u.q(new f());
    }

    public static Class c() {
        return c;
    }

    public static c d() {
        if (a != null) goto L25;
        if (b == null) goto L17;
        monitor-enter(g.class);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (a != null) goto L11;
        a = b.a();     // Catch: Throwable -> L13
        m.l("PushSDKHelper", "PushService create", new Object[0]);     // Catch: Throwable -> L13
    L11:
        monitor-exit(g.class);     // Catch: Throwable -> L13
        goto L25
    L17:
        if (com.yy.base.g.f == true) goto L19;
    L23:
        m.d("PushSDKHelper", "PushServiceCreator is null", new Object[0]);
        goto L25
    L19:
        if (com.yy.base.utils.g.e() == false) goto L23;
        throw new IllegalStateException("PushServiceCreator is null!");
    L25:
        return a;
    }

    public static void e(d r3) {
        m.l("PushSDKHelper", "init", new Object[0]);
        b = r3;
        b();
    }

    private static /* synthetic */ void f() {
        if (r.o().v() == false) goto L10;
        AtomicLong r0 = d;
        long r1 = r0.get();
        if (r1 != com.yy.appbase.account.b.n()) goto L7;
        return;
    L7:
        if (r0.compareAndSet(r1, com.yy.appbase.account.b.n()) == false) goto L12;
        a r2 = d().mo790getPushHelper();
        r2.e();
        r2.a();
        r2.g();
        return;
    L12:
        return;
    }

    public static void g(Class r3) {
        m.l("PushSDKHelper", "set main activity: " + r3.getName(), new Object[0]);
        c = r3;
    }
}
