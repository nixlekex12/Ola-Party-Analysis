package com.bytedance.sdk.component.so;

import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class Mxy implements ThreadFactory {
    private final AtomicInteger Jd;
    protected final String icD;
    protected final ThreadGroup pvs;
    protected int vG;

    public Mxy(int r3, String r4) {
        this.Jd = new AtomicInteger(1);
        this.vG = r3;
        this.pvs = new ThreadGroup("csj_g_".concat(String.valueOf(r4)));
        this.icD = "csj_".concat(String.valueOf(r4));
    }

    public Mxy(String r2) {
        this(5, r2);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r4) {
        Thread r5 = pvs(this.pvs, r4, this.icD + this.Jd.getAndIncrement());
        if (r5.isDaemon() == false) goto L5;
        r5.setDaemon(false);
    L5:
        int r0 = this.vG;
        if (r0 > 10) goto L8;
        if (r0 <= 0) goto L8;
    L9:
        r5.setPriority(this.vG);
        return r5;
    L8:
        this.vG = 5;
        goto L9
    }

    protected Thread pvs(ThreadGroup r8, Runnable r9, String r10) {
        return new f(r8, r9, r10, "\u200bcom.bytedance.sdk.component.so.Mxy", "com.bytedance.sdk.component.so.Mxy#pvs");
    }
}
