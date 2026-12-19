package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
final class zzcce implements ThreadFactory {
    final /* synthetic */ String zza;
    private final AtomicInteger zzb;

    zzcce(String r2) {
        this.zza = r2;
        this.zzb = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r5) {
        return new com.yy.base.taskexecutor.hook.f(r5, "AdWorker(" + this.zza + ") #" + this.zzb.getAndIncrement(), "\u200bcom.google.android.gms.internal.ads.zzcce", "com.google.android.gms.internal.ads.zzcce#newThread");
    }
}
