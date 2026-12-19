package com.yy.base.taskexecutor.hook;

import com.yy.base.utils.u;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static final int a = 0;
    private static final int b = 0;

    static {
        int r0 = u.f();
        a = r0;
        b = (r0 << 1) + 1;
    }

    public static ThreadFactory a(String r1) {
        return new com.yy.base.taskexecutor.threadpool.d(r1);
    }

    public static ExecutorService b(String r1, String r2) {
        return c(null, r1, r2);
    }

    public static ExecutorService c(ThreadFactory r0, String r1, String r2) {
        ExecutorService r3 = ThreadHookHelper.e(r0, r2);
        if (r3 == null) goto L6;
        return r3;
    L6:
        return Executors.newCachedThreadPool(new com.yy.base.taskexecutor.threadpool.d(r0, r1));
    }

    public static ExecutorService d(int r1, String r2, String r3) {
        return e(r1, null, r2, r3);
    }

    public static ExecutorService e(int r0, ThreadFactory r1, String r2, String r3) {
        ExecutorService r4 = ThreadHookHelper.f(r0, r1, r3);
        if (r4 == null) goto L6;
        return r4;
    L6:
        return Executors.newFixedThreadPool(r0, new com.yy.base.taskexecutor.threadpool.d(r1, r2));
    }

    public static ScheduledExecutorService f(int r1, String r2, String r3) {
        return g(r1, null, r2, r3);
    }

    public static ScheduledExecutorService g(int r0, ThreadFactory r1, String r2, String r3) {
        ScheduledExecutorService r4 = ThreadHookHelper.g(r0, r1, r3);
        if (r4 == null) goto L6;
        return r4;
    L6:
        return Executors.newScheduledThreadPool(r0, new com.yy.base.taskexecutor.threadpool.d(r1, r2));
    }

    public static ExecutorService h(String r1, String r2) {
        return i(null, r1, r2);
    }

    public static ExecutorService i(ThreadFactory r0, String r1, String r2) {
        ExecutorService r3 = ThreadHookHelper.h(r0, r2);
        if (r3 == null) goto L6;
        return r3;
    L6:
        return Executors.newSingleThreadExecutor(new com.yy.base.taskexecutor.threadpool.d(r0, r1));
    }

    public static ScheduledExecutorService j(String r1, String r2) {
        return k(null, r1, r2);
    }

    public static ScheduledExecutorService k(ThreadFactory r0, String r1, String r2) {
        ScheduledExecutorService r3 = ThreadHookHelper.i(r0, r2);
        if (r3 == null) goto L6;
        return r3;
    L6:
        return Executors.newSingleThreadScheduledExecutor(new com.yy.base.taskexecutor.threadpool.d(r0, r1));
    }
}
