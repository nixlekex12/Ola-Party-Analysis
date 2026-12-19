package com.google.android.gms.common.internal;

import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzj {
    static final ExecutorService zza = null;

    static {
        com.google.android.gms.internal.common.zzh.zza();
        NamedThreadFactory r7 = new NamedThreadFactory("CallbackExecutor");
        g r10 = new g(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), r7, "\u200bcom.google.android.gms.common.internal.zzj", "com.google.android.gms.common.internal.zzj#<clinit>");
        r10.allowCoreThreadTimeOut(true);
        zza = Executors.unconfigurableExecutorService(r10);
    }
}
