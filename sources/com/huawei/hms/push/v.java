package com.huawei.hms.push;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class v {
    public static final Object a = null;
    public static ThreadPoolExecutor b;

    static {
        a = new Object();
        b = new com.yy.base.taskexecutor.hook.g(1, 50, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.huawei.hms.push.v", "com.huawei.hms.push.v#<clinit>");
    }

    public static ThreadPoolExecutor a() {
        Object r0 = a;
        monitor-enter(r0);
        ThreadPoolExecutor r1 = b;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
