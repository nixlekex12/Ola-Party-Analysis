package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
final class zzaya implements ThreadFactory {
    private final ThreadFactory zza;
    private final AtomicInteger zzb;

    zzaya() {
        this.zza = com.yy.base.taskexecutor.hook.a.a("\u200bcom.google.android.gms.internal.ads.zzaya");
        this.zzb = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r4) {
        AtomicInteger r0 = this.zzb;
        Thread r5 = this.zza.newThread(r4);
        r5.setName(com.yy.base.taskexecutor.hook.f.f("gads-" + r0.getAndIncrement(), "\u200bcom.google.android.gms.internal.ads.zzaya"));
        return r5;
    }
}
