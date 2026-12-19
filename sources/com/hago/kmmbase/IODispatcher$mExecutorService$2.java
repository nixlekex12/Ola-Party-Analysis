package com.hago.kmmbase;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class IODispatcher$mExecutorService$2 extends Lambda implements Function0<ThreadPoolExecutor> {
    final /* synthetic */ IODispatcher this$0;

    IODispatcher$mExecutorService$2(IODispatcher r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ Thread a(IODispatcher r0, Runnable r1) {
        return m30invoke$lambda0(r0, r1);
    }

    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    private static final Thread m30invoke$lambda0(IODispatcher r3, Runnable r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, "KMM_IO#" + IODispatcher.c(r3).c(), "\u200bcom.hago.kmmbase.IODispatcher$mExecutorService$2", "com.hago.kmmbase.IODispatcher$mExecutorService$2#invoke$lambda-0");
        if (r0.isDaemon() == false) goto L5;
        r0.setDaemon(false);
    L5:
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
        int r0 = Runtime.getRuntime().availableProcessors() * 2;
        if (r0 >= 4) goto L6;
        r0 = 4;
    L6:
        if (r0 <= 32) goto L8;
        int r4 = 32;
    L9:
        TimeUnit r7 = TimeUnit.SECONDS;
        LinkedBlockingQueue r8 = new LinkedBlockingQueue();
        final IODispatcher r1 = this.this$0;
        int r3 = r4;
        com.yy.base.taskexecutor.hook.g r2 = new com.yy.base.taskexecutor.hook.g(r3, r4, 60, r7, r8, new f(r1), "\u200bcom.hago.kmmbase.IODispatcher$mExecutorService$2", "com.hago.kmmbase.IODispatcher$mExecutorService$2#invoke");
        r2.allowCoreThreadTimeOut(true);
        return r2;
    L8:
        r4 = r0;
        goto L9
    }
}
