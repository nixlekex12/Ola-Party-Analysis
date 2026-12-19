package com.bytedance.sdk.component.NB.pvs;

import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements ThreadFactory {
    private final AtomicInteger icD;
    private final ThreadGroup pvs;

    public pvs(String r3) {
        this.icD = new AtomicInteger(1);
        this.pvs = new ThreadGroup("tt_img_".concat(String.valueOf(r3)));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r8) {
        f r6 = new f(this.pvs, r8, "tt_img_" + this.icD.getAndIncrement(), "\u200bcom.bytedance.sdk.component.NB.pvs.pvs", "com.bytedance.sdk.component.NB.pvs.pvs#newThread");
        if (r6.isDaemon() == false) goto L5;
        r6.setDaemon(false);
    L5:
        return r6;
    }
}
