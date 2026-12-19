package com.huawei.hms.framework.common;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ExecutorsUtils {
    private static final String THREADNAME_HEADER = "NetworkKit_";

    public ExecutorsUtils() {
    }

    public static ThreadFactory createThreadFactory(final String r1) {
        if (r1 == null) goto L8;
        if (r1.trim().isEmpty() == true) goto L8;
        return new AnonymousClass1(r1);
    L8:
        throw new NullPointerException("ThreadName is empty");
    }

    public static ExecutorService newCachedThreadPool(String r8) {
        ThreadFactory r7 = createThreadFactory(r8);
        return new ThreadPoolExcutorEnhance(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), r7);
    }

    public static ExecutorService newFixedThreadPool(int r8, String r9) {
        ThreadFactory r7 = createThreadFactory(r9);
        return new ThreadPoolExcutorEnhance(r8, r8, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), r7);
    }

    public static ScheduledExecutorService newScheduledThreadPool(int r1, String r2) {
        return new ScheduledThreadPoolExecutorEnhance(r1, createThreadFactory(r2));
    }

    public static ExecutorService newSingleThreadExecutor(String r0) {
        return ExecutorsEnhance.newSingleThreadExecutor(createThreadFactory(r0));
    }
}
