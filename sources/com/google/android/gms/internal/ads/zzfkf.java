package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
final class zzfkf implements ThreadFactory {
    private final AtomicInteger zza;

    zzfkf() {
        this.zza = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r5) {
        return new com.yy.base.taskexecutor.hook.f(r5, "AdWorker(NG) #" + this.zza.getAndIncrement(), "\u200bcom.google.android.gms.internal.ads.zzfkf", "com.google.android.gms.internal.ads.zzfkf#newThread");
    }
}
