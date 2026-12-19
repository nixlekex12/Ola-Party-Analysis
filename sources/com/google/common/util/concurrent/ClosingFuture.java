package com.google.common.util.concurrent;

import com.google.errorprone.annotations.DoNotMock;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Closeable;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@DoNotMock
@ElementTypesAreNonnullByDefault
public final class ClosingFuture<V> {
    private static final Logger d = null;
    private final AtomicReference<State> a;
    private final CloseableList b;
    private final g<V> c;

    private static final class CloseableList extends IdentityHashMap<Closeable, Executor> implements Closeable {
        private volatile boolean closed;
        private final f closer;

        @CheckForNull
        private volatile CountDownLatch whenClosed;

        private CloseableList() {
            this.closer = new f(this);
        }

        /* synthetic */ CloseableList(com.google.common.util.concurrent.d r1) {
            this();
        }

        static /* synthetic */ f access$300(CloseableList r0) {
            return r0.closer;
        }

        void add(@CheckForNull Closeable r2, Executor r3) {
            com.google.common.base.o.p(r3);
            if (r2 != null) goto L5;
            return;
        L5:
            monitor-enter(this);
        L14:
            th = move-exception;
            throw th;
        L7:
            if (this.closed == true) goto L11;
            put(r2, r3);     // Catch: Throwable -> L14
            monitor-exit(this);     // Catch: Throwable -> L14
            return;
        L11:
            monitor-exit(this);     // Catch: Throwable -> L14
            ClosingFuture.f(r2, r3);
        }

        <V, U> g<U> applyAsyncClosingFunction(d<V, U> r3, @ParametricNullness V r4) throws Exception {
            CloseableList r0 = new CloseableList();
            ClosingFuture<U> r5 = r3.a(r0.closer, r4);     // Catch: Throwable -> L6
            ClosingFuture.c(r5, r0);     // Catch: Throwable -> L6
            g<U> r6 = ClosingFuture.a(r5);     // Catch: Throwable -> L6
            add(r0, o.a());
            return r6;
        L6:
            th = move-exception;
            add(r0, o.a());
            throw th;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <V, U> m<U> applyClosingFunction(e<? super V, U> r3, @ParametricNullness V r4) throws Exception {
            CloseableList r0 = new CloseableList();
            m<U> r5 = h.c(r3.a(r0.closer, r4));     // Catch: Throwable -> L6
            add(r0, o.a());
            return r5;
        L6:
            th = move-exception;
            add(r0, o.a());
            throw th;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed == false) goto L5;
            return;
        L5:
            monitor-enter(this);
        L20:
            th = move-exception;
            throw th;
        L7:
            if (this.closed == false) goto L10;
            monitor-exit(this);     // Catch: Throwable -> L20
            return;
        L10:
            this.closed = true;     // Catch: Throwable -> L20
            monitor-exit(this);     // Catch: Throwable -> L20
            Iterator<Map.Entry<Closeable, Executor>> r0 = entrySet().iterator();
        L14:
            if (r0.hasNext() == false) goto L16;
            Map.Entry<Closeable, Executor> r1 = r0.next();
            ClosingFuture.f(r1.getKey(), r1.getValue());
            goto L14
        L16:
            clear();
            if (this.whenClosed == null) goto L25;
            this.whenClosed.countDown();
            return;
        }

        CountDownLatch whenClosedCountDown() {
            boolean r1 = false;
            if (this.closed == true) goto L5;
            monitor-enter(this);
        L18:
            th = move-exception;
            throw th;
        L8:
            if (this.closed == false) goto L13;
            CountDownLatch r0 = new CountDownLatch(0);     // Catch: Throwable -> L18
            monitor-exit(this);     // Catch: Throwable -> L18
            return r0;
        L13:
            if (this.whenClosed != null) goto L15;
            r1 = true;
        L15:
            com.google.common.base.o.v(r1);     // Catch: Throwable -> L18
            CountDownLatch r2 = new CountDownLatch(1);     // Catch: Throwable -> L18
            this.whenClosed = r2;     // Catch: Throwable -> L18
            monitor-exit(this);     // Catch: Throwable -> L18
            return r2;
        L5:
            return new CountDownLatch(0);
        }
    }

    static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State CLOSED = null;
        public static final State CLOSING = null;
        public static final State OPEN = null;
        public static final State SUBSUMED = null;
        public static final State WILL_CLOSE = null;
        public static final State WILL_CREATE_VALUE_AND_CLOSER = null;

        private static /* synthetic */ State[] $values() {
            return new State[]{OPEN, SUBSUMED, WILL_CLOSE, CLOSING, CLOSED, WILL_CREATE_VALUE_AND_CLOSER};
        }

        static {
            OPEN = new State("OPEN", 0);
            SUBSUMED = new State("SUBSUMED", 1);
            WILL_CLOSE = new State("WILL_CLOSE", 2);
            CLOSING = new State("CLOSING", 3);
            CLOSED = new State("CLOSED", 4);
            WILL_CREATE_VALUE_AND_CLOSER = new State("WILL_CREATE_VALUE_AND_CLOSER", 5);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    class a implements Runnable {
        final /* synthetic */ Closeable a;

        a(Closeable r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.close();     // Catch: Throwable -> L4 IOException -> L6
            return;
        L4:
            e = move-exception;
            ClosingFuture.e().log(Level.WARNING, "thrown by close()", e);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[State.values().length];
            a = r0;
            r0[State.SUBSUMED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            a[State.WILL_CREATE_VALUE_AND_CLOSER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            a[State.WILL_CLOSE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            a[State.CLOSING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            a[State.CLOSED.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            a[State.OPEN.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ ClosingFuture a;

        c(ClosingFuture r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ClosingFuture r0 = this.a;
            State r1 = State.WILL_CLOSE;
            State r2 = State.CLOSING;
            ClosingFuture.d(r0, r1, r2);
            ClosingFuture.b(this.a);
            ClosingFuture.d(this.a, r2, State.CLOSED);
        }
    }

    public interface d<T, U> {
        ClosingFuture<U> a(f r1, @ParametricNullness T r2) throws Exception;
    }

    public interface e<T, U> {
        @ParametricNullness
        U a(f r1, @ParametricNullness T r2) throws Exception;
    }

    public static final class f {

        @RetainedWith
        private final CloseableList a;

        f(CloseableList r1) {
            this.a = r1;
        }
    }

    static {
        d = Logger.getLogger(ClosingFuture.class.getName());
    }

    static /* synthetic */ g a(ClosingFuture r0) {
        return r0.c;
    }

    static /* synthetic */ void b(ClosingFuture r0) {
        r0.i();
    }

    static /* synthetic */ void c(ClosingFuture r0, CloseableList r1) {
        r0.g(r1);
    }

    static /* synthetic */ void d(ClosingFuture r0, State r1, State r2) {
        r0.h(r1, r2);
    }

    static /* synthetic */ Logger e() {
        return d;
    }

    static /* synthetic */ void f(Closeable r0, Executor r1) {
        j(r0, r1);
    }

    private void g(CloseableList r3) {
        h(State.OPEN, State.SUBSUMED);
        r3.add(this.b, o.a());
    }

    private void h(State r3, State r4) {
        com.google.common.base.o.A(k(r3, r4), "Expected state to be %s, but it was %s", r3, r4);
    }

    private void i() {
        d.log(Level.FINER, "closing {0}", this);
        this.b.close();
    }

    private static void j(@CheckForNull Closeable r5, Executor r6) {
        if (r5 != null) goto L12;
        return;
    L12:
        r6.execute(new a(r5));     // Catch: RejectedExecutionException -> L6
        return;
    L6:
        e = move-exception;
        Logger r1 = d;
        Level r2 = Level.WARNING;
        if (r1.isLoggable(r2) == false) goto L10;
        r1.log(r2, String.format("while submitting close to %s; will close inline", new Object[]{r6}), e);
    L10:
        j(r5, o.a());
    }

    private boolean k(State r2, State r3) {
        return com.facebook.internal.u.a(this.a, r2, r3);
    }

    protected void finalize() {
        if (this.a.get().equals(State.OPEN) == false) goto L6;
        d.log(Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
        l();
        return;
    }

    public g<V> l() {
        if (k(State.OPEN, State.WILL_CLOSE) == false) goto L6;
        d.log(Level.FINER, "will close {0}", this);
        this.c.addListener(new c(this), o.a());
    L17:
        return this.c;
    L6:
        switch(b.a[this.a.get().ordinal()]) {
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L11;
            case 5: goto L11;
            case 6: goto L9;
            default: goto L17;
        };
    L9:
        throw new AssertionError();
    L11:
        throw new IllegalStateException("Cannot call finishToFuture() twice");
    L13:
        throw new IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
    L15:
        throw new IllegalStateException("Cannot call finishToFuture() after deriving another step");
    }

    public String toString() {
        return com.google.common.base.j.b(this).d("state", this.a.get()).j(this.c).toString();
    }
}
