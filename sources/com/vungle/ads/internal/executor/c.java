package com.vungle.ads.internal.executor;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c implements ThreadFactory {

    @NotNull
    private final AtomicInteger atomicInteger;

    @NotNull
    private final String name;
    private final ThreadFactory threadFactory;

    public c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.name = r2;
        this.threadFactory = com.yy.base.taskexecutor.hook.a.a("\u200bcom.vungle.ads.internal.executor.NamedThreadFactory");
        this.atomicInteger = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    @NotNull
    public Thread newThread(@NotNull Runnable r3) {
        Intrinsics.checkNotNullParameter(r3, "r");
        Thread r4 = this.threadFactory.newThread(r3);
        r4.setName(com.yy.base.taskexecutor.hook.f.f(this.name + "-th-" + this.atomicInteger.incrementAndGet(), "\u200bcom.vungle.ads.internal.executor.NamedThreadFactory"));
        Intrinsics.checkNotNullExpressionValue(r4, "t");
        return r4;
    }
}
