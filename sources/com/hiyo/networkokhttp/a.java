package com.hiyo.networkokhttp;

import com.hiyo.grace.c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a implements ExecutorService {

    @NotNull
    private final c0 a;

    public a(@NotNull c0 r2) {
        Intrinsics.checkNotNullParameter(r2, "executor");
        this.a = r2;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r1, @Nullable TimeUnit r3) {
        return false;
    }

    public boolean equals(@Nullable Object r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if ((r2 instanceof a) == false) goto L10;
        return Intrinsics.c(((a) r2).a, this.a);
    L10:
        return super.equals(r2);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        this.a.execute(r2);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.util.concurrent.ExecutorService
    @NotNull
    public <T> List<Future<T>> invokeAll(@Nullable Collection<? extends Callable<T>> r1) {
        return new ArrayList();
    }

    @Override // java.util.concurrent.ExecutorService
    @NotNull
    public <T> List<Future<T>> invokeAll(@Nullable Collection<? extends Callable<T>> r1, long r2, @Nullable TimeUnit r4) {
        return new ArrayList();
    }

    @Override // java.util.concurrent.ExecutorService
    @Nullable
    public <T> T invokeAny(@Nullable Collection<? extends Callable<T>> r1) {
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    @Nullable
    public <T> T invokeAny(@Nullable Collection<? extends Callable<T>> r1, long r2, @Nullable TimeUnit r4) {
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
    }

    @Override // java.util.concurrent.ExecutorService
    @NotNull
    public List<Runnable> shutdownNow() {
        return new ArrayList();
    }

    @Override // java.util.concurrent.ExecutorService
    @NotNull
    public Future<?> submit(@Nullable Runnable r1) {
        return new b();
    }

    @Override // java.util.concurrent.ExecutorService
    @NotNull
    public <T> Future<T> submit(@Nullable Runnable r1, T r2) {
        return new b();
    }

    @Override // java.util.concurrent.ExecutorService
    @NotNull
    public <T> Future<T> submit(@Nullable Callable<T> r1) {
        return new b();
    }
}
