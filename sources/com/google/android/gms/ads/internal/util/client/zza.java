package com.google.android.gms.ads.internal.util.client;

import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
final class zza implements ThreadFactory {
    final /* synthetic */ String zza;
    private final AtomicInteger zzb;

    zza(String r2) {
        this.zza = r2;
        this.zzb = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r5) {
        return new f(r5, "AdWorker(" + this.zza + ") #" + this.zzb.getAndIncrement(), "\u200bcom.google.android.gms.ads.internal.util.client.zza", "com.google.android.gms.ads.internal.util.client.zza#newThread");
    }
}
