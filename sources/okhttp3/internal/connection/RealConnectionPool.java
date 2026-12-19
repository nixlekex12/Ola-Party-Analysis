package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.ConnectionPool;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class RealConnectionPool {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final TaskQueue cleanupQueue;

    @NotNull
    private final RealConnectionPool$cleanupTask$1 cleanupTask;

    @NotNull
    private final ConcurrentLinkedQueue<RealConnection> connections;
    private final long keepAliveDurationNs;
    private final int maxIdleConnections;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final RealConnectionPool get(@NotNull ConnectionPool r2) {
            Intrinsics.checkNotNullParameter(r2, "connectionPool");
            return r2.getDelegate$okhttp();
        }
    }

    static {
        Companion = new Companion(null);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [okhttp3.internal.connection.RealConnectionPool$cleanupTask$1] */
    public RealConnectionPool(@NotNull TaskRunner r3, int r4, long r5, @NotNull TimeUnit r7) {
        Intrinsics.checkNotNullParameter(r3, "taskRunner");
        Intrinsics.checkNotNullParameter(r7, "timeUnit");
        this.maxIdleConnections = r4;
        this.keepAliveDurationNs = r7.toNanos(r5);
        this.cleanupQueue = r3.newQueue();
        final String r6 = Intrinsics.o(Util.okHttpName, " ConnectionPool");
        this.cleanupTask = new RealConnectionPool$cleanupTask$1(this, r6);
        this.connections = new ConcurrentLinkedQueue();
        if (r5 <= 0) goto L5;
        boolean r8 = true;
    L6:
        if (r8 == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException(Intrinsics.o("keepAliveDuration <= 0: ", Long.valueOf(r5)).toString());
    L5:
        r8 = false;
        goto L6
    }

    private final int pruneAndGetAllocationCount(RealConnection r7, long r8) {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        List<Reference<RealCall>> r0 = r7.getCalls();
        int r2 = 0;
    L11:
        if (r2 >= r0.size()) goto L20;
        Reference<RealCall> r3 = r0.get(r2);
        if (r3.get() != null) goto L14;
        Platform.Companion.get().logCloseableLeak("A connection to " + r7.route().address().url() + " was leaked. Did you forget to close a response body?", ((RealCall.CallReference) r3).getCallStackTrace());
        r0.remove(r2);
        r7.setNoNewExchanges(true);
        if (r0.isEmpty() == false) goto L11;
        r7.setIdleAtNs$okhttp(r8 - this.keepAliveDurationNs);
        return 0;
    L14:
        r2 = r2 + 1;
        goto L11
    L20:
        return r0.size();
    L5:
        if (Thread.holdsLock(r7) == true) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + r7);
    }

    public final boolean callAcquirePooledConnection(@NotNull Address r4, @NotNull RealCall r5, @Nullable List<Route> r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "address");
        Intrinsics.checkNotNullParameter(r5, "call");
        Iterator<RealConnection> r0 = this.connections.iterator();
    L4:
        if (r0.hasNext() == false) goto L23;
        RealConnection r1 = r0.next();
        Intrinsics.checkNotNullExpressionValue(r1, "connection");
        monitor-enter(r1);
        if (r7 == false) goto L12;
    L20:
        th = move-exception;
        throw th;
    L9:
        if (r1.isMultiplexed$okhttp() == true) goto L12;
    L13:
        Unit r2 = Unit.a;     // Catch: Throwable -> L20
        monitor-exit(r1);
    L12:
        if (r1.isEligible$okhttp(r4, r6) == false) goto L13;
        r5.acquireConnectionNoEvents(r1);     // Catch: Throwable -> L20
        monitor-exit(r1);
        return true;
    L23:
        return false;
    }

    public final long cleanup(long r11) {
        Iterator<RealConnection> r0 = this.connections.iterator();
        int r1 = 0;
        long r4 = Long.MIN_VALUE;
        RealConnection r3 = null;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L19;
        RealConnection r6 = r0.next();
        Intrinsics.checkNotNullExpressionValue(r6, "connection");
        monitor-enter(r6);
        if (pruneAndGetAllocationCount(r6, r11) <= 0) goto L10;
        r2 = r2 + 1;     // Catch: Throwable -> L16
    L14:
        monitor-exit(r6);
        goto L4
    L10:
        r1 = r1 + 1;     // Catch: Throwable -> L16
        long r7 = r11 - r6.getIdleAtNs$okhttp();     // Catch: Throwable -> L16
        if (r7 <= r4) goto L13;
        r3 = r6;
        r4 = r7;
    L13:
        Unit r8 = Unit.a;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    L19:
        long r9 = this.keepAliveDurationNs;
        if (r4 < r9) goto L22;
    L31:
        Intrinsics.e(r3);
        monitor-enter(r3);
    L49:
        th = move-exception;
        throw th;
    L35:
        if ((!r3.getCalls().isEmpty()) == false) goto L40;
        monitor-exit(r3);
        return 0;
    L40:
        if ((r3.getIdleAtNs$okhttp() + r4) == r11) goto L43;
        monitor-exit(r3);
        return 0;
    L43:
        r3.setNoNewExchanges(true);     // Catch: Throwable -> L49
        this.connections.remove(r3);     // Catch: Throwable -> L49
        monitor-exit(r3);
        Util.closeQuietly(r3.socket());
        if (this.connections.isEmpty() == false) goto L48;
        this.cleanupQueue.cancelAll();
    L48:
        return 0;
    L22:
        if (r1 > this.maxIdleConnections) goto L31;
        if (r1 > 0) goto L26;
        if (r2 <= 0) goto L29;
        return r9;
    L29:
        return -1;
    L26:
        return r9 - r4;
    }

    public final boolean connectionBecameIdle(@NotNull RealConnection r9) {
        Intrinsics.checkNotNullParameter(r9, "connection");
        if (Util.assertionsEnabled == false) goto L10;
        if (Thread.holdsLock(r9) == true) goto L10;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + r9);
    L10:
        if (r9.getNoNewExchanges() == false) goto L12;
    L15:
        r9.setNoNewExchanges(true);
        this.connections.remove(r9);
        if (this.connections.isEmpty() == false) goto L20;
        this.cleanupQueue.cancelAll();
        return true;
    L20:
        return true;
    L12:
        if (this.maxIdleConnections == 0) goto L15;
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0, 2, null);
        return false;
    }

    public final int connectionCount() {
        return this.connections.size();
    }

    public final void evictAll() {
        Iterator<RealConnection> r0 = this.connections.iterator();
        Intrinsics.checkNotNullExpressionValue(r0, "connections.iterator()");
    L4:
        if (r0.hasNext() == false) goto L20;
        RealConnection r1 = r0.next();
        Intrinsics.checkNotNullExpressionValue(r1, "connection");
        monitor-enter(r1);
    L16:
        th = move-exception;
        throw th;
    L8:
        if (r1.getCalls().isEmpty() == false) goto L11;
        r0.remove();     // Catch: Throwable -> L16
        r1.setNoNewExchanges(true);     // Catch: Throwable -> L16
        Socket r2 = r1.socket();     // Catch: Throwable -> L16
    L12:
        monitor-exit(r1);
        if (r2 == null) goto L4;
        Util.closeQuietly(r2);
        goto L4
    L11:
        r2 = null;
        goto L12
    L20:
        if (this.connections.isEmpty() == false) goto L30;
        this.cleanupQueue.cancelAll();
        return;
    }

    public final int idleConnectionCount() {
        ConcurrentLinkedQueue<RealConnection> r0 = this.connections;
        int r2 = 0;
        if ((r0 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L21;
        RealConnection r3 = (RealConnection) r1.next();
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        monitor-enter(r3);
        boolean r4 = r3.getCalls().isEmpty();     // Catch: Throwable -> L18
        monitor-exit(r3);
        if (r4 == false) goto L9;
        r2 = r2 + 1;
        if (r2 >= 0) goto L9;
        r.u();
    L18:
        th = move-exception;
        throw th;
    L21:
        return r2;
    L5:
        if (r0.isEmpty() == false) goto L7;
        goto L7
    }

    public final void put(@NotNull RealConnection r8) {
        Intrinsics.checkNotNullParameter(r8, "connection");
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        this.connections.add(r8);
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0, 2, null);
        return;
    L5:
        if (Thread.holdsLock(r8) == true) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + r8);
    }
}
