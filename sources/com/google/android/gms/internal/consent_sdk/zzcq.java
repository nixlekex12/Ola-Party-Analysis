package com.google.android.gms.internal.consent_sdk;

import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.g;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
final class zzcq implements Executor {
    private final AtomicInteger zza;
    private final ThreadPoolExecutor zzb;
    private WeakReference zzc;

    zzcq(String r13) {
        this.zza = new AtomicInteger(1);
        this.zzc = new WeakReference(null);
        final String r14 = "Google consent worker";
        ThreadFactory r9 = new zzcp(this, r14);
        g r15 = new g(1, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), r9, "\u200bcom.google.android.gms.internal.consent_sdk.zzcq", "com.google.android.gms.internal.consent_sdk.zzcq#<init>");
        this.zzb = r15;
        r15.allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        if (Thread.currentThread() != this.zzc.get()) goto L6;
        r3.run();
        return;
    L6:
        this.zzb.execute(r3);
    }

    final /* synthetic */ Thread zza(String r4, Runnable r5) {
        f r0 = new f(r5, "Google consent worker #" + this.zza.getAndIncrement(), "\u200bcom.google.android.gms.internal.consent_sdk.zzcq", "com.google.android.gms.internal.consent_sdk.zzcq#zza");
        this.zzc = new WeakReference(r0);
        return r0;
    }
}
