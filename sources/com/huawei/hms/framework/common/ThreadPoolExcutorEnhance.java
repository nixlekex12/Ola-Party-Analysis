package com.huawei.hms.framework.common;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ThreadPoolExcutorEnhance extends ThreadPoolExecutor {
    public ThreadPoolExcutorEnhance(int r10, int r11, long r12, TimeUnit r14, BlockingQueue<Runnable> r15, ThreadFactory r16) {
        super(r10, r11, r12, r14, r15, com.yy.base.taskexecutor.threadpool.d.d(r16, "\u200bcom.huawei.hms.framework.common.ThreadPoolExcutorEnhance"));
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread r6, Runnable r7) {
        if ((r7 instanceof RunnableEnhance) == false) goto L11;
        String r0 = ((RunnableEnhance) r7).getParentName();
        int r2 = r0.lastIndexOf(" -->");
        if (r2 == (-1)) goto L7;
        r0 = StringUtils.substring(r0, r2 + 4);
    L7:
        String r3 = r6.getName();
        int r4 = r3.lastIndexOf(" -->");
        if (r4 == (-1)) goto L10;
        r3 = StringUtils.substring(r3, r4 + 4);
    L10:
        r6.setName(com.yy.base.taskexecutor.hook.f.f(r0 + " -->" + r3, "\u200bcom.huawei.hms.framework.common.ThreadPoolExcutorEnhance"));
    L11:
        super.beforeExecute(r6, r7);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r2) {
        super.execute(new RunnableEnhance(r2));
    }
}
