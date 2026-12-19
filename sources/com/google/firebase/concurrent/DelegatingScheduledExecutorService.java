package com.google.firebase.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
class DelegatingScheduledExecutorService implements ScheduledExecutorService {
    private final ExecutorService delegate;
    private final ScheduledExecutorService scheduler;

    DelegatingScheduledExecutorService(ExecutorService r1, ScheduledExecutorService r2) {
        this.delegate = r1;
        this.scheduler = r2;
    }

    public static /* synthetic */ ScheduledFuture a(DelegatingScheduledExecutorService r0, Runnable r1, long r2, TimeUnit r4, DelegatingScheduledFuture.Completer r5) {
        return r0.lambda$schedule$2(r1, r2, r4, r5);
    }

    public static /* synthetic */ void b(Runnable r0, DelegatingScheduledFuture.Completer r1) {
        lambda$schedule$0(r0, r1);
    }

    public static /* synthetic */ void c(DelegatingScheduledExecutorService r0, Runnable r1, DelegatingScheduledFuture.Completer r2) {
        r0.lambda$schedule$1(r1, r2);
    }

    public static /* synthetic */ Future d(DelegatingScheduledExecutorService r0, Callable r1, DelegatingScheduledFuture.Completer r2) {
        return r0.lambda$schedule$4(r1, r2);
    }

    public static /* synthetic */ ScheduledFuture e(DelegatingScheduledExecutorService r0, Runnable r1, long r2, long r4, TimeUnit r6, DelegatingScheduledFuture.Completer r7) {
        return r0.lambda$scheduleAtFixedRate$8(r1, r2, r4, r6, r7);
    }

    public static /* synthetic */ void f(DelegatingScheduledExecutorService r0, Runnable r1, DelegatingScheduledFuture.Completer r2) {
        r0.lambda$scheduleAtFixedRate$7(r1, r2);
    }

    public static /* synthetic */ ScheduledFuture g(DelegatingScheduledExecutorService r0, Callable r1, long r2, TimeUnit r4, DelegatingScheduledFuture.Completer r5) {
        return r0.lambda$schedule$5(r1, r2, r4, r5);
    }

    public static /* synthetic */ void h(Runnable r0, DelegatingScheduledFuture.Completer r1) {
        lambda$scheduleAtFixedRate$6(r0, r1);
    }

    public static /* synthetic */ ScheduledFuture i(DelegatingScheduledExecutorService r0, Runnable r1, long r2, long r4, TimeUnit r6, DelegatingScheduledFuture.Completer r7) {
        return r0.lambda$scheduleWithFixedDelay$11(r1, r2, r4, r6, r7);
    }

    public static /* synthetic */ void j(Runnable r0, DelegatingScheduledFuture.Completer r1) {
        lambda$scheduleWithFixedDelay$9(r0, r1);
    }

    public static /* synthetic */ void k(DelegatingScheduledExecutorService r0, Runnable r1, DelegatingScheduledFuture.Completer r2) {
        r0.lambda$scheduleWithFixedDelay$10(r1, r2);
    }

    public static /* synthetic */ void l(Callable r0, DelegatingScheduledFuture.Completer r1) {
        lambda$schedule$3(r0, r1);
    }

    private static /* synthetic */ void lambda$schedule$0(Runnable r0, DelegatingScheduledFuture.Completer r1) {
        r0.run();     // Catch: Exception -> L4
        r1.set(null);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r1.setException(e);
    }

    private /* synthetic */ void lambda$schedule$1(final Runnable r3, final DelegatingScheduledFuture.Completer r4) {
        this.delegate.execute(new m(r3, r4));
    }

    private /* synthetic */ ScheduledFuture lambda$schedule$2(final Runnable r3, long r4, TimeUnit r6, final DelegatingScheduledFuture.Completer r7) {
        return this.scheduler.schedule(new l(this, r3, r7), r4, r6);
    }

    private static /* synthetic */ void lambda$schedule$3(Callable r0, DelegatingScheduledFuture.Completer r1) {
        r1.set(r0.call());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r1.setException(e);
    }

    private /* synthetic */ Future lambda$schedule$4(final Callable r3, final DelegatingScheduledFuture.Completer r4) throws Exception {
        return this.delegate.submit(new e(r3, r4));
    }

    private /* synthetic */ ScheduledFuture lambda$schedule$5(final Callable r3, long r4, TimeUnit r6, final DelegatingScheduledFuture.Completer r7) {
        return this.scheduler.schedule(new d(this, r3, r7), r4, r6);
    }

    private static /* synthetic */ void lambda$scheduleAtFixedRate$6(Runnable r0, DelegatingScheduledFuture.Completer r1) {
        r0.run();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r1.setException(e);
        throw e;
    }

    private /* synthetic */ void lambda$scheduleAtFixedRate$7(final Runnable r3, final DelegatingScheduledFuture.Completer r4) {
        this.delegate.execute(new f(r3, r4));
    }

    private /* synthetic */ ScheduledFuture lambda$scheduleAtFixedRate$8(final Runnable r8, long r9, long r11, TimeUnit r13, final DelegatingScheduledFuture.Completer r14) {
        return this.scheduler.scheduleAtFixedRate(new g(this, r8, r14), r9, r11, r13);
    }

    private /* synthetic */ void lambda$scheduleWithFixedDelay$10(final Runnable r3, final DelegatingScheduledFuture.Completer r4) {
        this.delegate.execute(new c(r3, r4));
    }

    private /* synthetic */ ScheduledFuture lambda$scheduleWithFixedDelay$11(final Runnable r8, long r9, long r11, TimeUnit r13, final DelegatingScheduledFuture.Completer r14) {
        return this.scheduler.scheduleWithFixedDelay(new j(this, r8, r14), r9, r11, r13);
    }

    private static /* synthetic */ void lambda$scheduleWithFixedDelay$9(Runnable r0, DelegatingScheduledFuture.Completer r1) {
        r0.run();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r1.setException(e);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r2, TimeUnit r4) throws InterruptedException {
        return this.delegate.awaitTermination(r2, r4);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r2) {
        this.delegate.execute(r2);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> r2) throws InterruptedException {
        return this.delegate.invokeAll(r2);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> r2, long r3, TimeUnit r5) throws InterruptedException {
        return this.delegate.invokeAll(r2, r3, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> r2) throws ExecutionException, InterruptedException {
        return (T) this.delegate.invokeAny(r2);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> r2, long r3, TimeUnit r5) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.delegate.invokeAny(r2, r3, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.delegate.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.delegate.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(final Runnable r9, final long r10, final TimeUnit r12) {
        return new DelegatingScheduledFuture(new h(this, r9, r10, r12));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(final Callable<V> r9, final long r10, final TimeUnit r12) {
        return new DelegatingScheduledFuture(new b(this, r9, r10, r12));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(final Runnable r11, final long r12, final long r14, final TimeUnit r16) {
        return new DelegatingScheduledFuture(new k(this, r11, r12, r14, r16));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(final Runnable r11, final long r12, final long r14, final TimeUnit r16) {
        return new DelegatingScheduledFuture(new i(this, r11, r12, r14, r16));
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r2) {
        return this.delegate.submit(r2);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable r2, T r3) {
        return this.delegate.submit(r2, r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> r2) {
        return this.delegate.submit(r2);
    }
}
