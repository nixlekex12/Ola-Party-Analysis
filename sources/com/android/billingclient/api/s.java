package com.android.billingclient.api;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class s implements ThreadFactory {
    private final ThreadFactory a;
    private final AtomicInteger b;

    s(e r2) {
        this.a = com.yy.base.taskexecutor.hook.a.a("\u200bcom.android.billingclient.api.zzab");
        this.b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r4) {
        Thread r5 = this.a.newThread(r4);
        r5.setName(com.yy.base.taskexecutor.hook.f.f("PlayBillingLibrary-" + this.b.getAndIncrement(), "\u200bcom.android.billingclient.api.zzab"));
        return r5;
    }
}
