package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzfut implements zzfur {
    private zzfut() {
        throw null;
    }

    /* synthetic */ zzfut(zzfus r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzfur
    public final ExecutorService zza(int r3) {
        return zzc(1, com.yy.base.taskexecutor.hook.a.a("\u200bcom.google.android.gms.internal.ads.zzfut"), 2);
    }

    @Override // com.google.android.gms.internal.ads.zzfur
    public final ExecutorService zzb(ThreadFactory r1, int r2) {
        return zzc(1, r1, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzfur
    public final ExecutorService zzc(int r11, ThreadFactory r12, int r13) {
        com.yy.base.taskexecutor.hook.g r14 = new com.yy.base.taskexecutor.hook.g(r11, r11, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), r12, "\u200bcom.google.android.gms.internal.ads.zzfut", "com.google.android.gms.internal.ads.zzfut#zzc");
        r14.allowCoreThreadTimeOut(true);
        return Executors.unconfigurableExecutorService(r14);
    }
}
