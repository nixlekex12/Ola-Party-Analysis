package com.yy.base.taskexecutor.hook;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
public class ThreadHookHelper {
    private static IThreadHookSwitcher a;

    public interface IThreadHookSwitcher {

        public static final enum BoolKey extends Enum<BoolKey> {
            private static final /* synthetic */ BoolKey[] $VALUES = null;
            public static final BoolKey EXECUTE_NOW_IN_THREAD = null;
            public static final BoolKey HIIDO_USE_LOW = null;
            public static final BoolKey JCACHE_LOW = null;
            public static final BoolKey QUEUE_EXECUTOR_LOW = null;
            public static final BoolKey THREAD_START_RECOVER = null;

            static {
                BoolKey r0 = new BoolKey("HIIDO_USE_LOW", 0);
                HIIDO_USE_LOW = r0;
                BoolKey r1 = new BoolKey("EXECUTE_NOW_IN_THREAD", 1);
                EXECUTE_NOW_IN_THREAD = r1;
                BoolKey r3 = new BoolKey("QUEUE_EXECUTOR_LOW", 2);
                QUEUE_EXECUTOR_LOW = r3;
                BoolKey r5 = new BoolKey("THREAD_START_RECOVER", 3);
                THREAD_START_RECOVER = r5;
                BoolKey r7 = new BoolKey("JCACHE_LOW", 4);
                JCACHE_LOW = r7;
                $VALUES = new BoolKey[]{r0, r1, r3, r5, r7};
            }

            private BoolKey(String r1, int r2) {
                super(r1, r2);
            }

            public static BoolKey valueOf(String r1) {
                return (BoolKey) Enum.valueOf(BoolKey.class, r1);
            }

            public static BoolKey[] values() {
                return (BoolKey[]) $VALUES.clone();
            }
        }

        ScheduledExecutorService a(ThreadFactory r1, String r2);

        ExecutorService b(ThreadFactory r1, String r2);

        boolean c(String r1);

        boolean d(String r1);

        boolean e(BoolKey r1);

        ExecutorService f(ThreadFactory r1, String r2);

        boolean g(String r1);

        ExecutorService h(int r1, ThreadFactory r2, String r3);

        boolean i(String r1);

        boolean j(String r1);

        boolean k(String r1);

        ScheduledThreadPoolExecutor l(int r1, ThreadFactory r2, RejectedExecutionHandler r3, String r4);

        boolean m(String r1);
    }

    public static boolean a() {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.e(IThreadHookSwitcher.BoolKey.EXECUTE_NOW_IN_THREAD);
    }

    public static boolean b() {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return true;
    L5:
        return r0.e(IThreadHookSwitcher.BoolKey.HIIDO_USE_LOW);
    }

    public static boolean c(String r1) {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.i(r1);
    }

    public static boolean d(String r1) {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.j(r1);
    }

    public static ExecutorService e(ThreadFactory r3, String r4) {
        com.yy.base.a.b("ThreadHookHelper", String.format("new CachedThreadPool tag:%s, threadFactory:%s!", new Object[]{r4, r3}), new Object[0]);
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b(r3, r4);
    }

    public static ExecutorService f(int r4, ThreadFactory r5, String r6) {
        com.yy.base.a.b("ThreadHookHelper", String.format("new SingleThreadExecutor tag:%s, threadNum:%d, Factory:%s!", new Object[]{r6, Integer.valueOf(r4), r5}), new Object[0]);
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.h(r4, r5, r6);
    }

    public static ScheduledExecutorService g(int r4, ThreadFactory r5, String r6) {
        com.yy.base.a.b("ThreadHookHelper", String.format("new ScheduledThreadPool tag:%s, corePoolSize:%d, threadFactory:%s!", new Object[]{r6, Integer.valueOf(r4), r5}), new Object[0]);
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.l(r4, r5, null, r6);
    }

    public static ExecutorService h(ThreadFactory r3, String r4) {
        com.yy.base.a.b("ThreadHookHelper", String.format("new SingleThreadExecutor tag:%s, Factory:%s!", new Object[]{r4, r3}), new Object[0]);
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.f(r3, r4);
    }

    public static ScheduledExecutorService i(ThreadFactory r3, String r4) {
        com.yy.base.a.b("ThreadHookHelper", String.format("new SingleThreadScheduledExecutor tag:%s, threadFactory:%s!", new Object[]{r4, r3}), new Object[0]);
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a(r3, r4);
    }

    public static boolean j() {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return true;
    L5:
        return r0.e(IThreadHookSwitcher.BoolKey.QUEUE_EXECUTOR_LOW);
    }

    public static void k(IThreadHookSwitcher r0) {
        a = r0;
    }

    public static boolean l(String r1) {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.d(r1);
    }

    public static boolean m(String r1) {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.c(r1);
    }

    public static boolean n(String r1) {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.k(r1);
    }

    public static boolean o(String r1) {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.m(r1);
    }

    public static boolean p(String r1) {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.g(r1);
    }

    public static boolean q(IThreadHookSwitcher.BoolKey r1) {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.e(r1);
    }

    public static boolean r() {
        IThreadHookSwitcher r0 = a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.e(IThreadHookSwitcher.BoolKey.THREAD_START_RECOVER);
    }
}
