package com.yy.hiyo.proto.preventduplicater;

import android.os.SystemClock;
import com.joyy.hagorpc.WsStatus;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.r;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class g {
    private static t a;
    private static HashMap<Class, com.yy.hiyo.proto.preventduplicater.c> b;
    private static com.yy.hiyo.proto.callback.h c;
    private static com.yy.hiyo.proto.preventduplicater.c.e d;

    class a implements t {
        a() {
        }

        @Override // com.yy.framework.core.t
        public void notify(y r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            int r3 = r2.a;
            if (r3 != com.yy.framework.core.e.p) goto L10;
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L16;
            g.f();
            return;
        L16:
            return;
        L10:
            if (r3 != com.yy.framework.core.e.r) goto L13;
            g.e();
            return;
        L13:
            if (r3 != com.yy.framework.core.e.o) goto L19;
            g.g();
            return;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.i().p(com.yy.framework.core.e.p, g.a());
            z.i().p(com.yy.framework.core.e.r, g.a());
            z.i().p(com.yy.framework.core.e.o, g.a());
        }
    }

    class c implements com.yy.hiyo.proto.callback.h {

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                HashMap r0 = g.b();
                monitor-enter(r0);
            L16:
                th = move-exception;
                throw th;
            L5:
                if (g.b().size() > 0) goto L8;
                monitor-exit(r0);     // Catch: Throwable -> L16
                return;
            L8:
                Iterator r1 = g.b().keySet().iterator();     // Catch: Throwable -> L16
            L10:
                if (r1.hasNext() == false) goto L14;
                Class r2 = (Class) r1.next();     // Catch: Throwable -> L16
                com.yy.hiyo.proto.preventduplicater.c r3 = (com.yy.hiyo.proto.preventduplicater.c) g.b().get(r2);     // Catch: Throwable -> L16
                if (r3 == null) goto L10;
                r3.I();     // Catch: Throwable -> L16
                goto L10
            L14:
                monitor-exit(r0);     // Catch: Throwable -> L16
            }
        }

        c() {
        }

        @Override // com.yy.hiyo.proto.callback.h
        public void a(WsStatus r1, String r2, int r3, String r4) {
            if (r1 != WsStatus.CONNECT_SUCCESS) goto L6;
            u.q(new a(this));
            return;
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap r0 = g.b();
            monitor-enter(r0);
        L16:
            th = move-exception;
            throw th;
        L5:
            if (g.b().size() > 0) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L16
            return;
        L8:
            Iterator r1 = g.b().keySet().iterator();     // Catch: Throwable -> L16
        L10:
            if (r1.hasNext() == false) goto L14;
            Class r2 = (Class) r1.next();     // Catch: Throwable -> L16
            com.yy.hiyo.proto.preventduplicater.c r3 = (com.yy.hiyo.proto.preventduplicater.c) g.b().get(r2);     // Catch: Throwable -> L16
            if (r3 == null) goto L10;
            r3.C();     // Catch: Throwable -> L16
            goto L10
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L16
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap r0 = g.b();
            monitor-enter(r0);
        L16:
            th = move-exception;
            throw th;
        L5:
            if (g.b().size() > 0) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L16
            return;
        L8:
            Iterator r1 = g.b().keySet().iterator();     // Catch: Throwable -> L16
        L10:
            if (r1.hasNext() == false) goto L14;
            Class r2 = (Class) r1.next();     // Catch: Throwable -> L16
            com.yy.hiyo.proto.preventduplicater.c r3 = (com.yy.hiyo.proto.preventduplicater.c) g.b().get(r2);     // Catch: Throwable -> L16
            if (r3 == null) goto L10;
            r3.B();     // Catch: Throwable -> L16
            goto L10
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L16
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap r0 = g.b();
            monitor-enter(r0);
        L16:
            th = move-exception;
            throw th;
        L5:
            if (g.b().size() > 0) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L16
            return;
        L8:
            long r1 = SystemClock.uptimeMillis();     // Catch: Throwable -> L16
            Iterator r3 = g.b().keySet().iterator();     // Catch: Throwable -> L16
        L10:
            if (r3.hasNext() == false) goto L14;
            Class r4 = (Class) r3.next();     // Catch: Throwable -> L16
            com.yy.hiyo.proto.preventduplicater.c r5 = (com.yy.hiyo.proto.preventduplicater.c) g.b().get(r4);     // Catch: Throwable -> L16
            if (r5 == null) goto L10;
            r5.H(r1);     // Catch: Throwable -> L16
            goto L10
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L16
        }
    }

    static {
        b = new HashMap(50);
    }

    static /* synthetic */ t a() {
        return a;
    }

    static /* synthetic */ HashMap b() {
        return b;
    }

    public static com.yy.hiyo.proto.preventduplicater.c c(Class r6) {
        HashMap<Class, com.yy.hiyo.proto.preventduplicater.c> r0 = b;
        monitor-enter(r0);
        com.yy.hiyo.proto.preventduplicater.c r1 = b.get(r6);     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        if (r1 != null) goto L17;
        r1 = new com.yy.hiyo.proto.preventduplicater.f(d);
        HashMap<Class, com.yy.hiyo.proto.preventduplicater.c> r2 = b;
        monitor-enter(r2);
        b.put(r6, r1);     // Catch: Throwable -> L14
        if (com.yy.base.g.f == false) goto L12;
        m.l("ProtoPreventDuplicateSender", "add %s", new Object[]{r6});     // Catch: Throwable -> L14
    L12:
        monitor-exit(r2);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L17:
        return r1;
    L18:
        th = move-exception;
        throw th;
    }

    public static com.yy.hiyo.proto.preventduplicater.c d(Class r6) {
        HashMap<Class, com.yy.hiyo.proto.preventduplicater.c> r0 = b;
        monitor-enter(r0);
        com.yy.hiyo.proto.preventduplicater.c r1 = b.get(r6);     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        if (r1 != null) goto L17;
        r1 = new h(d);
        HashMap<Class, com.yy.hiyo.proto.preventduplicater.c> r2 = b;
        monitor-enter(r2);
        b.put(r6, r1);     // Catch: Throwable -> L14
        if (com.yy.base.g.f == false) goto L12;
        m.l("ProtoPreventDuplicateSender", "add %s", new Object[]{r6});     // Catch: Throwable -> L14
    L12:
        monitor-exit(r2);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L17:
        return r1;
    L18:
        th = move-exception;
        throw th;
    }

    protected static void e() {
        m.l("ProtoPreventDuplicateSender", "onLoginOut!", new Object[0]);
        u.q(new e());
    }

    protected static void f() {
        m.l("ProtoPreventDuplicateSender", "onNetConnected!", new Object[0]);
        u.q(new d());
    }

    protected static void g() {
        m.l("ProtoPreventDuplicateSender", "onTrimMemory!", new Object[0]);
        u.q(new f());
    }

    public static void h() {
        if (a != null) goto L6;
        a = new a();
        u.W(new b());
        c = new c();
        r.o().e(c);
        return;
    }

    public static void i(com.yy.hiyo.proto.preventduplicater.c.e r0) {
        d = r0;
    }
}
