package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
final class zzcat implements ThreadFactory {
    private final AtomicInteger zza;

    zzcat(zzcau r2) {
        this.zza = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(@NonNull Runnable r5) {
        return new com.yy.base.taskexecutor.hook.f(r5, "AdWorker(SCION_TASK_EXECUTOR) #" + this.zza.getAndIncrement(), "\u200bcom.google.android.gms.internal.ads.zzcat", "com.google.android.gms.internal.ads.zzcat#newThread");
    }
}
