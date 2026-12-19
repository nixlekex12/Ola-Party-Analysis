package com.google.android.gms.common.providers;

import com.google.android.gms.internal.common.zzh;
import com.yy.base.taskexecutor.hook.a;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
final class zza implements PooledExecutorsProvider.PooledExecutorFactory {
    zza() {
    }

    @Override // com.google.android.gms.common.providers.PooledExecutorsProvider.PooledExecutorFactory
    public final ScheduledExecutorService newSingleThreadScheduledExecutor() {
        zzh.zza();
        return Executors.unconfigurableScheduledExecutorService(a.f(1, "\u200bcom.google.android.gms.common.providers.zza", "com.google.android.gms.common.providers.zza#newSingleThreadScheduledExecutor"));
    }
}
