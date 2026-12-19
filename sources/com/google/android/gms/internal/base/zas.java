package com.google.android.gms.internal.base;

import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zas implements zaq {
    private zas() {
    }

    /* synthetic */ zas(zar r1) {
    }

    @Override // com.google.android.gms.internal.base.zaq
    public final ExecutorService zaa(ThreadFactory r1, int r2) {
        return zac(1, r1, 1);
    }

    @Override // com.google.android.gms.internal.base.zaq
    public final ExecutorService zab(int r2, int r3) {
        return zac(4, a.a("\u200bcom.google.android.gms.internal.base.zas"), 2);
    }

    @Override // com.google.android.gms.internal.base.zaq
    public final ExecutorService zac(int r11, ThreadFactory r12, int r13) {
        g r14 = new g(r11, r11, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), r12, "\u200bcom.google.android.gms.internal.base.zas", "com.google.android.gms.internal.base.zas#zac");
        r14.allowCoreThreadTimeOut(true);
        return Executors.unconfigurableExecutorService(r14);
    }
}
