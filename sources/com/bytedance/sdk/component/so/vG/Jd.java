package com.bytedance.sdk.component.so.vG;

import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class Jd implements ThreadFactory {
    protected final String icD;
    protected final ThreadGroup pvs;
    private final AtomicInteger vG;

    public Jd(String r4) {
        this.vG = new AtomicInteger(1);
        this.pvs = new ThreadGroup("pag_g_".concat(String.valueOf(r4)));
        this.icD = pvs(r4);
    }

    public static String pvs(String r1) {
        return "pag_".concat(String.valueOf(r1));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r4) {
        Thread r5 = pvs(this.pvs, r4, this.icD + "_" + this.vG.getAndIncrement());
        if (r5.isDaemon() == false) goto L5;
        r5.setDaemon(false);
    L5:
        return r5;
    }

    protected Thread pvs(ThreadGroup r8, Runnable r9, String r10) {
        return new f(r8, r9, r10, "\u200bcom.bytedance.sdk.component.so.vG.Jd", "com.bytedance.sdk.component.so.vG.Jd#pvs");
    }
}
