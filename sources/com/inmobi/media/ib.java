package com.inmobi.media;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ib extends ThreadPoolExecutor {

    @NotNull
    public static final a a = null;

    public static final class a {
        public a() {
        }
    }

    static {
        a = new a();
    }

    public ib(int r10, int r11, long r12, TimeUnit r14, BlockingQueue<Runnable> r15, ThreadFactory r16) {
        super(r10, r11, r12, r14, r15, com.yy.base.taskexecutor.threadpool.d.d(r16, "\u200bcom.inmobi.media.ib"));
    }

    @Override // java.util.concurrent.AbstractExecutorService
    @NotNull
    public <T> RunnableFuture<T> newTaskFor(@NotNull Runnable r1, T r2) {
        Intrinsics.checkNotNullParameter(r1, "runnable");
        return (RunnableFuture) r1;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    @NotNull
    public <T> RunnableFuture<T> newTaskFor(@NotNull Callable<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "callable");
        return (RunnableFuture) r2;
    }
}
