package com.yy.hiyo.module.performancemonitor.perfcollect.memorythread;

import android.app.Application;
import com.yy.appbase.unifyconfig.config.opt.thread.ThreadProxyConfig;
import com.yy.appbase.util.i;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.hook.ThreadHookHelper;
import com.yy.base.taskexecutor.r;
import com.yy.base.taskexecutor.s;
import com.yy.base.taskexecutor.threadpool.ExecutorTypeEnum;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
public class f {

    class a implements ThreadHookHelper.IThreadHookSwitcher {
        a() {
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public ScheduledExecutorService a(ThreadFactory r6, String r7) {
            ThreadProxyConfig.Data r0 = ThreadProxyConfig.h();
            if (r0.c() == true) goto L5;
        L10:
            m.l("ThreadOpt", "SingleThreadScheduled not use our thread:%s", new Object[]{r7});
            return null;
        L5:
            if (r0.r() == false) goto L10;
            if (ThreadProxyConfig.k(r7) == false) goto L10;
            m.l("ThreadOpt", "SingleThreadScheduled use our thread:%s", new Object[]{r7});
            return f.b(r6, r7);
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public ExecutorService b(ThreadFactory r5, String r6) {
            ThreadProxyConfig.Data r7 = ThreadProxyConfig.h();
            if (r7.c() == true) goto L5;
        L8:
            m.l("ThreadOpt", "CachedThreadPool not use our thread:%s", new Object[]{r6});
            return null;
        L5:
            if (r7.a() == false) goto L8;
            f.c();
            m.l("ThreadOpt", "CachedThreadPool use our thread:%s", new Object[]{r6});
            return ThreadPoolManager.m().p(ExecutorTypeEnum.CACHED_EXECUTOR.getType());
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public boolean c(String r6) {
            ThreadProxyConfig.Data r0 = ThreadProxyConfig.h();
            if (r0.c() == false) goto L11;
            if (r0.m() == false) goto L11;
            if (ThreadProxyConfig.k(r6) == false) goto L11;
            m.l("ThreadOpt", "OneThread use our thread:%s", new Object[]{r6});
            return true;
        L11:
            if (g.e() == false) goto L13;
            m.l("ThreadOpt", "OneThread not use our thread:%s", new Object[]{r6});
        L13:
            return false;
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public boolean d(String r5) {
            ThreadProxyConfig.Data r0 = ThreadProxyConfig.h();
            if (r0.c() == true) goto L5;
        L7:
            return false;
        L5:
            if (r0.a() == false) goto L7;
            m.l("ThreadOpt", "CachedThreadPool should use our thread:%s", new Object[]{r5});
            return true;
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public boolean e(ThreadHookHelper.IThreadHookSwitcher.BoolKey r3) {
            if (ThreadProxyConfig.h().c() == true) goto L6;
            return false;
        L6:
            if (r3 != ThreadHookHelper.IThreadHookSwitcher.BoolKey.HIIDO_USE_LOW) goto L10;
            return ThreadProxyConfig.h().h();
        L10:
            if (r3 != ThreadHookHelper.IThreadHookSwitcher.BoolKey.EXECUTE_NOW_IN_THREAD) goto L14;
            return ThreadProxyConfig.h().d();
        L14:
            if (r3 != ThreadHookHelper.IThreadHookSwitcher.BoolKey.QUEUE_EXECUTOR_LOW) goto L18;
            return ThreadProxyConfig.h().p();
        L18:
            if (r3 != ThreadHookHelper.IThreadHookSwitcher.BoolKey.THREAD_START_RECOVER) goto L22;
            return ThreadProxyConfig.h().u();
        L22:
            if (r3 == ThreadHookHelper.IThreadHookSwitcher.BoolKey.JCACHE_LOW) goto L24;
            return false;
        L24:
            return ThreadProxyConfig.h().i();
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public ExecutorService f(ThreadFactory r5, String r6) {
            ThreadProxyConfig.Data r7 = ThreadProxyConfig.h();
            if (r7.c() == true) goto L5;
        L10:
            m.l("ThreadOpt", "SingleThreadExecutor not use our thread:%s", new Object[]{r6});
            return null;
        L5:
            if (r7.s() == false) goto L10;
            if (ThreadProxyConfig.k(r6) == false) goto L10;
            m.l("ThreadOpt", "SingleThreadExecutor use our thread:%s", new Object[]{r6});
            return f.a(r6);
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public boolean g(String r2) {
            return f.i(r2, false);
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public ExecutorService h(int r6, ThreadFactory r7, String r8) {
            ThreadProxyConfig.Data r9 = ThreadProxyConfig.h();
            if (r6 != 1) goto L13;
            if (r9.c() == true) goto L7;
        L20:
            m.l("ThreadOpt", "FixedThreadPool not use our thread:%s", new Object[]{r8});
            return null;
        L7:
            if (r9.s() == false) goto L20;
            if (ThreadProxyConfig.k(r8) == false) goto L20;
            m.l("ThreadOpt", "FixedThreadPool use our thread:%s", new Object[]{r8});
            f.c();
            return f.a(r8);
        L13:
            if (r9.c() == false) goto L20;
            if (r9.l() == false) goto L20;
            if (ThreadProxyConfig.k(r8) == false) goto L20;
            m.l("ThreadOpt", "FixedThreadPool use our thread:%s", new Object[]{r8});
            f.c();
            return f.d(r6, r8);
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public boolean i(String r2) {
            return f.i(r2, false);
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public boolean j(String r1) {
            return f.j(r1);
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public boolean k(String r5) {
            ThreadProxyConfig.Data r0 = ThreadProxyConfig.h();
            if (r0.c() == true) goto L5;
        L9:
            return false;
        L5:
            if (r0.s() == false) goto L9;
            if (ThreadProxyConfig.k(r5) == false) goto L9;
            m.l("ThreadOpt", "SingleThreadExecutor use our thread:%s", new Object[]{r5});
            return true;
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public ScheduledThreadPoolExecutor l(int r6, ThreadFactory r7, RejectedExecutionHandler r8, String r9) {
            ThreadProxyConfig.Data r0 = ThreadProxyConfig.h();
            if (r0.c() == true) goto L5;
        L10:
            m.l("ThreadOpt", "newScheduledThreadPool not use our thread:%s", new Object[]{r9});
            return null;
        L5:
            if (r0.q() == false) goto L10;
            if (ThreadProxyConfig.k(r9) == false) goto L10;
            m.l("ThreadOpt", "newScheduledThreadPool use our thread:%s", new Object[]{r9});
            f.c();
            return f.e(r6, r7, r8, r9);
        }

        @Override // com.yy.base.taskexecutor.hook.ThreadHookHelper.IThreadHookSwitcher
        public boolean m(String r5) {
            ThreadProxyConfig.Data r0 = ThreadProxyConfig.h();
            if (r0.c() == true) goto L5;
        L9:
            return false;
        L5:
            if (r0.l() == false) goto L9;
            if (ThreadProxyConfig.k(r5) == false) goto L9;
            m.l("ThreadOpt", "newThreadPool use our thread:%s", new Object[]{r5});
            return true;
        }
    }

    static /* synthetic */ com.yy.base.taskexecutor.single.b a(String r0) {
        return m(r0);
    }

    static /* synthetic */ com.yy.base.taskexecutor.single.a b(ThreadFactory r0, String r1) {
        return l(r0, r1);
    }

    static /* synthetic */ void c() {
        g();
    }

    static /* synthetic */ s d(int r0, String r1) {
        return n(r0, r1);
    }

    static /* synthetic */ r e(int r0, ThreadFactory r1, RejectedExecutionHandler r2, String r3) {
        return k(r0, r1, r2, r3);
    }

    public static void f() {
        h();
    }

    private static void g() {
        i.a("ThreadHookWork");
    }

    private static void h() {
        if (g.e() == true) goto L5;
    L7:
        ThreadHookHelper.k(new a());
        return;
    L5:
        if (d1.l("thread_opt_debug_hooker", 1) != 2) goto L7;
    }

    public static boolean i(String r0, boolean r1) {
        return ThreadProxyConfig.i(r0);
    }

    public static boolean j(String r0) {
        return ThreadProxyConfig.j(r0);
    }

    private static r k(int r1, ThreadFactory r2, RejectedExecutionHandler r3, String r4) {
        r r0 = new r(r1, r2, r3, r4);
        if (p1.G(r4) == true) goto L5;
    L7:
        return r0;
    L5:
        if (r4.contains("com.appsflyer:af-android-sdk") == false) goto L7;
        r0.e(com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.a.h());
        goto L7
    }

    private static com.yy.base.taskexecutor.single.a l(ThreadFactory r1, String r2) {
        com.yy.base.taskexecutor.single.a r0 = new com.yy.base.taskexecutor.single.a(r1, r2);
        if (p1.G(r2) == true) goto L5;
    L7:
        return r0;
    L5:
        if (r2.contains("com.appsflyer:af-android-sdk") == false) goto L7;
        r0.e(com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.a.h());
        goto L7
    }

    private static com.yy.base.taskexecutor.single.b m(String r2) {
        com.yy.base.taskexecutor.single.b r0 = new com.yy.base.taskexecutor.single.b(r2);
        if (p1.G(r2) == true) goto L5;
    L7:
        return r0;
    L5:
        if (r2.contains("com.appsflyer:af-android-sdk") == false) goto L7;
        r0.b(com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.a.h());
        goto L7
    }

    private static s n(int r1, String r2) {
        s r0 = new s(r1, r2);
        if (p1.G(r2) == true) goto L5;
    L7:
        return r0;
    L5:
        if (r2.contains("com.appsflyer:af-android-sdk") == false) goto L7;
        r0.a(com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.a.h());
        goto L7
    }

    public static void o(Application r0) {
        f();
    }

    public static void p() {
        if (d1.e("thread_opt_abtest") == false) goto L6;
        d1.t("thread_opt_abtest");
        return;
    }
}
