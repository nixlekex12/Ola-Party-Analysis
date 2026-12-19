package com.yy.base.coroutine;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f extends ExecutorCoroutineDispatcher {

    @NotNull
    private final Executor d;

    public f(@NotNull Executor r2) {
        Intrinsics.checkNotNullParameter(r2, "executor");
        this.d = r2;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void b0(@NotNull CoroutineContext r2, @NotNull Runnable r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "block");
        f0().execute(r3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @NotNull
    public Executor f0() {
        return this.d;
    }
}
