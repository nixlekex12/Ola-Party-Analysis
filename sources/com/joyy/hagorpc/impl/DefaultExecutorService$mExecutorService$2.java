package com.joyy.hagorpc.impl;

import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
final class DefaultExecutorService$mExecutorService$2 extends Lambda implements Function0<ThreadPoolExecutor> {
    public static final DefaultExecutorService$mExecutorService$2 INSTANCE = null;

    static {
        INSTANCE = new DefaultExecutorService$mExecutorService$2();
    }

    DefaultExecutorService$mExecutorService$2() {
        super(0);
    }

    public static /* synthetic */ Thread a(Runnable r0) {
        return invoke$lambda$0(r0);
    }

    private static final Thread invoke$lambda$0(Runnable r4) {
        com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, "HAGO_RPC_ThreadPool", "\u200bcom.joyy.hagorpc.impl.DefaultExecutorService$mExecutorService$2", "com.joyy.hagorpc.impl.DefaultExecutorService$mExecutorService$2#invoke$lambda$0");
        r0.setDaemon(true);
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ThreadPoolExecutor invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final ThreadPoolExecutor invoke2() {
        return new com.yy.base.taskexecutor.hook.g(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new e(), "\u200bcom.joyy.hagorpc.impl.DefaultExecutorService$mExecutorService$2", "com.joyy.hagorpc.impl.DefaultExecutorService$mExecutorService$2#invoke");
    }
}
