package okhttp3;

import com.yy.base.taskexecutor.hook.g;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Dispatcher {

    @Nullable
    private ExecutorService executorServiceOrNull;

    @Nullable
    private Runnable idleCallback;
    private int maxRequests;
    private int maxRequestsPerHost;

    @NotNull
    private final ArrayDeque<RealCall.AsyncCall> readyAsyncCalls;

    @NotNull
    private final ArrayDeque<RealCall.AsyncCall> runningAsyncCalls;

    @NotNull
    private final ArrayDeque<RealCall> runningSyncCalls;

    public Dispatcher() {
        this.maxRequests = 64;
        this.maxRequestsPerHost = 5;
        this.readyAsyncCalls = new ArrayDeque();
        this.runningAsyncCalls = new ArrayDeque();
        this.runningSyncCalls = new ArrayDeque();
    }

    public Dispatcher(@NotNull ExecutorService r2) {
        Intrinsics.checkNotNullParameter(r2, "executorService");
        this();
        this.executorServiceOrNull = r2;
    }

    private final RealCall.AsyncCall findExistingCallWithHost(String r4) {
        Iterator<RealCall.AsyncCall> r0 = this.runningAsyncCalls.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        RealCall.AsyncCall r1 = r0.next();
        if (Intrinsics.c(r1.getHost(), r4) == false) goto L4;
        return r1;
    L8:
        Iterator<RealCall.AsyncCall> r2 = this.readyAsyncCalls.iterator();
    L10:
        if (r2.hasNext() == false) goto L14;
        RealCall.AsyncCall r3 = r2.next();
        if (Intrinsics.c(r3.getHost(), r4) == false) goto L10;
        return r3;
    L14:
        return null;
    }

    private final <T> void finished(Deque<T> r1, T r2) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (r1.remove(r2) == false) goto L13;
        Runnable r3 = getIdleCallback();     // Catch: Throwable -> L14
        Unit r4 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(this);
        if (promoteAndExecute() == true) goto L18;
        if (r3 == null) goto L19;
        r3.run();
        return;
    L19:
        return;
    L18:
        return;
    L13:
        throw new AssertionError("Call wasn't in-flight!");     // Catch: Throwable -> L14
    }

    private final boolean promoteAndExecute() {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        ArrayList r0 = new ArrayList();
        monitor-enter(this);
        Iterator<RealCall.AsyncCall> r1 = this.readyAsyncCalls.iterator();     // Catch: Throwable -> L31
        Intrinsics.checkNotNullExpressionValue(r1, "readyAsyncCalls.iterator()");     // Catch: Throwable -> L31
    L13:
        if (r1.hasNext() == false) goto L21;
        RealCall.AsyncCall r2 = r1.next();     // Catch: Throwable -> L31
        if (this.runningAsyncCalls.size() >= getMaxRequests()) goto L21;
        if (r2.getCallsPerHost().get() >= getMaxRequestsPerHost()) goto L13;
        r1.remove();     // Catch: Throwable -> L31
        r2.getCallsPerHost().incrementAndGet();     // Catch: Throwable -> L31
        Intrinsics.checkNotNullExpressionValue(r2, "asyncCall");     // Catch: Throwable -> L31
        r0.add(r2);     // Catch: Throwable -> L31
        this.runningAsyncCalls.add(r2);     // Catch: Throwable -> L31
    L21:
        int r3 = 0;
        if (runningCallsCount() <= 0) goto L24;
        boolean r4 = true;
    L25:
        Unit r5 = Unit.a;     // Catch: Throwable -> L31
        monitor-exit(this);
        int r6 = r0.size();
    L28:
        if (r3 >= r6) goto L30;
        ((RealCall.AsyncCall) r0.get(r3)).executeOn(executorService());
        r3 = r3 + 1;
        goto L28
    L30:
        return r4;
    L24:
        r4 = false;
    L31:
        th = move-exception;
        throw th;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_executorService, reason: not valid java name */
    public final ExecutorService m880deprecated_executorService() {
        return executorService();
    }

    public final synchronized void cancelAll() {
        monitor-enter(this);
        Iterator<RealCall.AsyncCall> r0 = this.readyAsyncCalls.iterator();     // Catch: Throwable -> L18
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().getCall().cancel();     // Catch: Throwable -> L18
        goto L5
    L7:
        Iterator<RealCall.AsyncCall> r1 = this.runningAsyncCalls.iterator();     // Catch: Throwable -> L18
    L9:
        if (r1.hasNext() == false) goto L11;
        r1.next().getCall().cancel();     // Catch: Throwable -> L18
        goto L9
    L11:
        Iterator<RealCall> r2 = this.runningSyncCalls.iterator();     // Catch: Throwable -> L18
    L12:
        if (r2.hasNext() == false) goto L16;
        r2.next().cancel();     // Catch: Throwable -> L18
        goto L12
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public final void enqueue$okhttp(@NotNull RealCall.AsyncCall r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
        monitor-enter(this);
        this.readyAsyncCalls.add(r2);     // Catch: Throwable -> L13
        if (r2.getCall().getForWebSocket() == true) goto L9;
        RealCall.AsyncCall r0 = findExistingCallWithHost(r2.getHost());     // Catch: Throwable -> L13
        if (r0 == null) goto L9;
        r2.reuseCallsPerHostFrom(r0);     // Catch: Throwable -> L13
    L9:
        Unit r3 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(this);
        promoteAndExecute();
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final synchronized void executed$okhttp(@NotNull RealCall r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "call");     // Catch: Throwable -> L6
        this.runningSyncCalls.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @JvmName
    @NotNull
    public final synchronized ExecutorService executorService() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.executorServiceOrNull != null) goto L6;
        this.executorServiceOrNull = new g(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory(Intrinsics.o(Util.okHttpName, " Dispatcher"), false), "\u200bokhttp3.Dispatcher", "okhttp3.Dispatcher#executorService");     // Catch: Throwable -> L9
    L6:
        ExecutorService r0 = this.executorServiceOrNull;     // Catch: Throwable -> L9
        Intrinsics.e(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    public final void finished$okhttp(@NotNull RealCall.AsyncCall r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
        r2.getCallsPerHost().decrementAndGet();
        finished(this.runningAsyncCalls, r2);
    }

    public final void finished$okhttp(@NotNull RealCall r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
        finished(this.runningSyncCalls, r2);
    }

    @Nullable
    public final synchronized Runnable getIdleCallback() {
        monitor-enter(this);
        Runnable r0 = this.idleCallback;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int getMaxRequests() {
        monitor-enter(this);
        int r0 = this.maxRequests;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int getMaxRequestsPerHost() {
        monitor-enter(this);
        int r0 = this.maxRequestsPerHost;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized List<Call> queuedCalls() {
        monitor-enter(this);
        ArrayDeque<RealCall.AsyncCall> r0 = this.readyAsyncCalls;     // Catch: Throwable -> L10
        ArrayList r1 = new ArrayList(r.w(r0, 10));     // Catch: Throwable -> L10
        Iterator<T> r2 = r0.iterator();     // Catch: Throwable -> L10
    L5:
        if (r2.hasNext() == false) goto L7;
        r1.add(((RealCall.AsyncCall) r2.next()).getCall());     // Catch: Throwable -> L10
        goto L5
    L7:
        List<Call> r3 = Collections.unmodifiableList(r1);     // Catch: Throwable -> L10
        Intrinsics.checkNotNullExpressionValue(r3, "unmodifiableList(readyAsyncCalls.map { it.call })");     // Catch: Throwable -> L10
        monitor-exit(this);
        return r3;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized int queuedCallsCount() {
        monitor-enter(this);
        int r0 = this.readyAsyncCalls.size();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized List<Call> runningCalls() {
        monitor-enter(this);
        ArrayDeque<RealCall> r0 = this.runningSyncCalls;     // Catch: Throwable -> L10
        ArrayDeque<RealCall.AsyncCall> r1 = this.runningAsyncCalls;     // Catch: Throwable -> L10
        ArrayList r2 = new ArrayList(r.w(r1, 10));     // Catch: Throwable -> L10
        Iterator<T> r3 = r1.iterator();     // Catch: Throwable -> L10
    L5:
        if (r3.hasNext() == false) goto L7;
        r2.add(((RealCall.AsyncCall) r3.next()).getCall());     // Catch: Throwable -> L10
        goto L5
    L7:
        List<Call> r4 = Collections.unmodifiableList(r.A0(r0, r2));     // Catch: Throwable -> L10
        Intrinsics.checkNotNullExpressionValue(r4, "unmodifiableList(running…yncCalls.map { it.call })");     // Catch: Throwable -> L10
        monitor-exit(this);
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized int runningCallsCount() {
        monitor-enter(this);
        int r0 = this.runningAsyncCalls.size() + this.runningSyncCalls.size();
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void setIdleCallback(@Nullable Runnable r1) {
        monitor-enter(this);
        this.idleCallback = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void setMaxRequests(int r2) {
        boolean r0 = true;
        if (r2 >= 1) goto L6;
        r0 = false;
    L6:
        if (r0 == false) goto L16;
        monitor-enter(this);
        this.maxRequests = r2;     // Catch: Throwable -> L12
        Unit r3 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(this);
        promoteAndExecute();
        return;
    L12:
        th = move-exception;
        throw th;
    L16:
        throw new IllegalArgumentException(Intrinsics.o("max < 1: ", Integer.valueOf(r2)).toString());
    }

    public final void setMaxRequestsPerHost(int r2) {
        boolean r0 = true;
        if (r2 >= 1) goto L6;
        r0 = false;
    L6:
        if (r0 == false) goto L16;
        monitor-enter(this);
        this.maxRequestsPerHost = r2;     // Catch: Throwable -> L12
        Unit r3 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(this);
        promoteAndExecute();
        return;
    L12:
        th = move-exception;
        throw th;
    L16:
        throw new IllegalArgumentException(Intrinsics.o("max < 1: ", Integer.valueOf(r2)).toString());
    }
}
