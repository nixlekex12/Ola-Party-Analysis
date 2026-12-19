package com.huawei.hms.framework.common;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public class ScheduledThreadPoolExecutorEnhance extends ScheduledThreadPoolExecutor {
    private static final String TAG = "ScheduledThreadPoolExec";

    public ScheduledThreadPoolExecutorEnhance(int r1, ThreadFactory r2) {
        super(r1, r2);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread r6, Runnable r7) {
        if ((r7 instanceof RunnableScheduledFutureEnhance) == false) goto L11;
        String r0 = ((RunnableScheduledFutureEnhance) r7).getParentName();
        int r2 = r0.lastIndexOf(" -->");
        if (r2 == (-1)) goto L7;
        r0 = StringUtils.substring(r0, r2 + 4);
    L7:
        String r3 = r6.getName();
        int r4 = r3.lastIndexOf(" -->");
        if (r4 == (-1)) goto L10;
        r3 = StringUtils.substring(r3, r4 + 4);
    L10:
        r6.setName(com.yy.base.taskexecutor.hook.f.f(r0 + " -->" + r3, "\u200bcom.huawei.hms.framework.common.ScheduledThreadPoolExecutorEnhance"));
    L11:
        super.beforeExecute(r6, r7);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    protected <V> RunnableScheduledFuture<V> decorateTask(Runnable r2, RunnableScheduledFuture<V> r3) {
        return new RunnableScheduledFutureEnhance(super.decorateTask(r2, r3));
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    protected <V> RunnableScheduledFuture<V> decorateTask(Callable<V> r2, RunnableScheduledFuture<V> r3) {
        return new RunnableScheduledFutureEnhance(super.decorateTask(r2, r3));
    }
}
