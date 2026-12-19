package com.bytedance.sdk.component.NB.pvs;

import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private static final TimeUnit pvs = null;

    static {
        pvs = TimeUnit.SECONDS;
    }

    public static ExecutorService pvs() {
        g r10 = new g(1, 2, 30, pvs, new LinkedBlockingQueue(), new pvs("default"), "\u200bcom.bytedance.sdk.component.NB.pvs.vG", "com.bytedance.sdk.component.NB.pvs.vG#pvs");
        r10.allowCoreThreadTimeOut(true);
        return r10;
    }
}
