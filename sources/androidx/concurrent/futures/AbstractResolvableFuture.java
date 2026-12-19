package androidx.concurrent.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.common.util.concurrent.m;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class AbstractResolvableFuture<V> implements m<V> {
    static final b ATOMIC_HELPER = null;
    static final boolean GENERATE_CANCELLATION_CAUSES = false;
    private static final Object NULL = null;
    private static final Logger log = null;

    @Nullable
    volatile d listeners;

    @Nullable
    volatile Object value;

    @Nullable
    volatile h waiters;

    private static final class Failure {
        static final Failure b = null;
        final Throwable a;

        static {
            final String r2 = "Failure occurred while trying to finish a future.";
            b = new Failure(new AnonymousClass1(r2));
        }

        Failure(Throwable r1) {
            this.a = (Throwable) AbstractResolvableFuture.checkNotNull(r1);
        }
    }

    static /* synthetic */ class a {
    }

    private static abstract class b {
        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        abstract boolean a(AbstractResolvableFuture<?> r1, d r2, d r3);

        abstract boolean b(AbstractResolvableFuture<?> r1, Object r2, Object r3);

        abstract boolean c(AbstractResolvableFuture<?> r1, h r2, h r3);

        abstract void d(h r1, h r2);

        abstract void e(h r1, Thread r2);
    }

    private static final class c {
        static final c c = null;
        static final c d = null;
        final boolean a;

        @Nullable
        final Throwable b;

        static {
            if (AbstractResolvableFuture.GENERATE_CANCELLATION_CAUSES == false) goto L5;
            d = null;
            c = null;
            return;
        L5:
            d = new c(false, null);
            c = new c(true, null);
        }

        c(boolean r1, @Nullable Throwable r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static final class d {
        static final d d = null;
        final Runnable a;
        final Executor b;

        @Nullable
        d c;

        static {
            d = new d(null, null);
        }

        d(Runnable r1, Executor r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static final class e extends b {
        final AtomicReferenceFieldUpdater<h, Thread> a;
        final AtomicReferenceFieldUpdater<h, h> b;
        final AtomicReferenceFieldUpdater<AbstractResolvableFuture, h> c;
        final AtomicReferenceFieldUpdater<AbstractResolvableFuture, d> d;
        final AtomicReferenceFieldUpdater<AbstractResolvableFuture, Object> e;

        e(AtomicReferenceFieldUpdater<h, Thread> r2, AtomicReferenceFieldUpdater<h, h> r3, AtomicReferenceFieldUpdater<AbstractResolvableFuture, h> r4, AtomicReferenceFieldUpdater<AbstractResolvableFuture, d> r5, AtomicReferenceFieldUpdater<AbstractResolvableFuture, Object> r6) {
            super(null);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        boolean a(AbstractResolvableFuture<?> r2, d r3, d r4) {
            return androidx.concurrent.futures.a.a(this.d, r2, r3, r4);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        boolean b(AbstractResolvableFuture<?> r2, Object r3, Object r4) {
            return androidx.concurrent.futures.a.a(this.e, r2, r3, r4);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        boolean c(AbstractResolvableFuture<?> r2, h r3, h r4) {
            return androidx.concurrent.futures.a.a(this.c, r2, r3, r4);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        void d(h r2, h r3) {
            this.b.lazySet(r2, r3);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        void e(h r2, Thread r3) {
            this.a.lazySet(r2, r3);
        }
    }

    private static final class f<V> implements Runnable {
        final AbstractResolvableFuture<V> a;
        final m<? extends V> b;

        f(AbstractResolvableFuture<V> r1, m<? extends V> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.value == this) goto L5;
            return;
        L5:
            Object r0 = AbstractResolvableFuture.getFutureValue(this.b);
            if (AbstractResolvableFuture.ATOMIC_HELPER.b(this.a, this, r0) == false) goto L9;
            AbstractResolvableFuture.complete(this.a);
            return;
        }
    }

    private static final class g extends b {
        g() {
            super(null);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        boolean a(AbstractResolvableFuture<?> r2, d r3, d r4) {
            monitor-enter(r2);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (r2.listeners != r3) goto L9;
            r2.listeners = r4;     // Catch: Throwable -> L11
            monitor-exit(r2);     // Catch: Throwable -> L11
            return true;
        L9:
            monitor-exit(r2);     // Catch: Throwable -> L11
            return false;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        boolean b(AbstractResolvableFuture<?> r2, Object r3, Object r4) {
            monitor-enter(r2);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (r2.value != r3) goto L9;
            r2.value = r4;     // Catch: Throwable -> L11
            monitor-exit(r2);     // Catch: Throwable -> L11
            return true;
        L9:
            monitor-exit(r2);     // Catch: Throwable -> L11
            return false;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        boolean c(AbstractResolvableFuture<?> r2, h r3, h r4) {
            monitor-enter(r2);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (r2.waiters != r3) goto L9;
            r2.waiters = r4;     // Catch: Throwable -> L11
            monitor-exit(r2);     // Catch: Throwable -> L11
            return true;
        L9:
            monitor-exit(r2);     // Catch: Throwable -> L11
            return false;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        void d(h r1, h r2) {
            r1.b = r2;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.b
        void e(h r1, Thread r2) {
            r1.a = r2;
        }
    }

    private static final class h {
        static final h c = null;

        @Nullable
        volatile Thread a;

        @Nullable
        volatile h b;

        static {
            c = new h(false);
        }

        h() {
            AbstractResolvableFuture.ATOMIC_HELPER.e(this, Thread.currentThread());
        }

        h(boolean r1) {
        }

        void a(h r2) {
            AbstractResolvableFuture.ATOMIC_HELPER.d(this, r2);
        }

        void b() {
            Thread r0 = this.a;
            if (r0 == null) goto L6;
            this.a = null;
            LockSupport.unpark(r0);
            return;
        }
    }

    static {
        GENERATE_CANCELLATION_CAUSES = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        log = Logger.getLogger(AbstractResolvableFuture.class.getName());
        b r1 = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, h.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, d.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Object.class, "value"));     // Catch: Throwable -> L5
        th = null;
    L7:
        ATOMIC_HELPER = r1;
        if (th == null) goto L10;
        log.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
    L10:
        NULL = new Object();
        return;
    L5:
        th = th;
        r1 = new g();
        goto L7
    }

    protected AbstractResolvableFuture() {
    }

    private void addDoneString(StringBuilder r4) {
        String r0 = "]";
        Object r1 = getUninterruptibly(this);     // Catch: RuntimeException -> L5 CancellationException -> L7 ExecutionException -> L8
        r4.append("SUCCESS, result=[");     // Catch: RuntimeException -> L5 CancellationException -> L7 ExecutionException -> L8
        r4.append(userObjectToString(r1));     // Catch: RuntimeException -> L5 CancellationException -> L7 ExecutionException -> L8
        r4.append("]");     // Catch: RuntimeException -> L5 CancellationException -> L7 ExecutionException -> L8
    L14:
        return;
    L7:
        r0 = "CANCELLED";
    L10:
        r4.append(r0);
        return;
    L5:
        e = move-exception;
        r4.append("UNKNOWN, cause=[");
        r4.append(e.getClass());
        r0 = " thrown from get()]";
    L8:
        e = move-exception;
        r4.append("FAILURE, cause=[");
        r4.append(e.getCause());
        goto L10
    }

    private static CancellationException cancellationExceptionWithCause(@Nullable String r1, @Nullable Throwable r2) {
        CancellationException r0 = new CancellationException(r1);
        r0.initCause(r2);
        return r0;
    }

    @NonNull
    static <T> T checkNotNull(@Nullable T r0) {
        r0.getClass();
        return r0;
    }

    private d clearListeners(d r5) {
    L2:
        d r0 = this.listeners;
        if (ATOMIC_HELPER.a(this, r0, d.d) == false) goto L2;
        d r1 = r5;
        d r6 = r0;
    L5:
        if (r6 == null) goto L7;
        d r2 = r6.c;
        r6.c = r1;
        r1 = r6;
        r6 = r2;
        goto L5
    L7:
        return r1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static void complete(AbstractResolvableFuture<V> r4) {
        d r0 = null;
    L3:
        r4.releaseWaiters();
        r4.afterDone();
        d r5 = r4.clearListeners(r0);
    L4:
        if (r5 == null) goto L14;
        r0 = r5.c;
        Runnable r1 = r5.a;
        if ((r1 instanceof f) == false) goto L12;
        f r2 = (f) r1;
        r4 = r2.a;
        if (r4.value != r2) goto L13;
        Object r3 = getFutureValue(r2.b);
        if (ATOMIC_HELPER.b(r4, r2, r3) == true) goto L3;
    L13:
        r5 = r0;
        goto L4
    L12:
        executeListener(r1, r5.b);
        goto L13
    }

    private static void executeListener(Runnable r5, Executor r6) {
        r6.execute(r5);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        log.log(Level.SEVERE, "RuntimeException while executing runnable " + r5 + " with executor " + r6, e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V getDoneValue(Object r2) throws ExecutionException {
        if ((r2 instanceof c) == true) goto L13;
        if ((r2 instanceof Failure) == true) goto L11;
        if (r2 != NULL) goto L14;
        return null;
    L14:
        return r2;
    L11:
        throw new ExecutionException(((Failure) r2).a);
    L13:
        throw cancellationExceptionWithCause("Task was cancelled.", ((c) r2).b);
    }

    static Object getFutureValue(m<?> r5) {
        if ((r5 instanceof AbstractResolvableFuture) == false) goto L13;
        Object r6 = ((AbstractResolvableFuture) r5).value;
        if ((r6 instanceof c) == false) goto L35;
        c r0 = (c) r6;
        if (r0.a == true) goto L9;
        return r6;
    L9:
        if (r0.b == null) goto L12;
        return new c(false, r0.b);
    L12:
        return c.d;
    L35:
        return r6;
    L13:
        boolean r1 = r5.isCancelled();
        if (((!GENERATE_CANCELLATION_CAUSES) & r1) == true) goto L16;
        Object r2 = getUninterruptibly(r5);     // Catch: Throwable -> L21 CancellationException -> L24 ExecutionException -> L30
        if (r2 != null) goto L38;
        return NULL;
    L38:
        return r2;
    L24:
        e = move-exception;
        if (r1 == true) goto L29;
        return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + r5, e));
    L29:
        return new c(false, e);
    L30:
        e = move-exception;
        return new Failure(e.getCause());
    L21:
        th = move-exception;
        return new Failure(th);
    L16:
        return c.d;
    }

    @RestrictTo
    static <V> V getUninterruptibly(Future<V> r1) throws ExecutionException {
        boolean r0 = false;
    L12:
        V r2 = r1.get();     // Catch: Throwable -> L7 InterruptedException -> L11
    L4:
        if (r0 == false) goto L6;
        Thread.currentThread().interrupt();
    L6:
        return r2;
    L11:
        r0 = true;
    L7:
        th = move-exception;
        if (r0 == false) goto L10;
        Thread.currentThread().interrupt();
    L10:
        throw th;
    }

    private void releaseWaiters() {
    L2:
        h r0 = this.waiters;
        if (ATOMIC_HELPER.c(this, r0, h.c) == false) goto L2;
    L4:
        if (r0 == null) goto L6;
        r0.b();
        r0 = r0.b;
        goto L4
    }

    private void removeWaiter(h r5) {
        r5.a = null;
    L3:
        h r6 = this.waiters;
        if (r6 == h.c) goto L5;
        h r1 = null;
    L7:
        if (r6 == null) goto L19;
        h r2 = r6.b;
        if (r6.a == null) goto L11;
        r1 = r6;
    L18:
        r6 = r2;
        goto L7
    L11:
        if (r1 == null) goto L16;
        r1.b = r2;
        if (r1.a != null) goto L18;
    L16:
        if (ATOMIC_HELPER.c(this, r6, r2) == true) goto L18;
    L19:
        return;
    }

    private String userObjectToString(Object r1) {
        if (r1 != this) goto L6;
        return "this future";
    L6:
        return String.valueOf(r1);
    }

    @Override // com.google.common.util.concurrent.m
    public final void addListener(Runnable r4, Executor r5) {
        checkNotNull(r4);
        checkNotNull(r5);
        d r0 = this.listeners;
        if (r0 == d.d) goto L10;
        d r1 = new d(r4, r5);
    L5:
        r1.c = r0;
        if (ATOMIC_HELPER.a(this, r0, r1) == true) goto L7;
        r0 = this.listeners;
        if (r0 != d.d) goto L5;
    L7:
        return;
    L10:
        executeListener(r4, r5);
    }

    protected void afterDone() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r8) {
        Object r0 = this.value;
        if (r0 != null) goto L5;
        boolean r3 = true;
    L7:
        if ((r3 | (r0 instanceof f)) == true) goto L9;
        return false;
    L9:
        if (GENERATE_CANCELLATION_CAUSES == false) goto L11;
        c r4 = new c(r8, new CancellationException("Future.cancel() was called."));
    L14:
        boolean r5 = false;
        AbstractResolvableFuture<V> r6 = this;
    L16:
        if (ATOMIC_HELPER.b(r6, r0, r4) == true) goto L17;
        r0 = r6.value;
        if ((r0 instanceof f) == true) goto L16;
        return r5;
    L17:
        if (r8 == false) goto L19;
        r6.interruptTask();
    L19:
        complete(r6);
        if ((r0 instanceof f) == false) goto L47;
        m<? extends V> r1 = ((f) r0).b;
        if ((r1 instanceof AbstractResolvableFuture) == false) goto L30;
        r6 = (AbstractResolvableFuture) r1;
        r0 = r6.value;
        if (r0 != null) goto L26;
        boolean r7 = true;
    L28:
        if ((r7 | (r0 instanceof f)) == false) goto L48;
        r5 = true;
        goto L16
    L48:
        return true;
    L26:
        r7 = false;
        goto L28
    L30:
        r1.cancel(r8);
        return true;
    L47:
        return true;
    L11:
        if (r8 == false) goto L13;
        r4 = c.c;
        goto L14
    L13:
        r4 = c.d;
        goto L14
    L5:
        r3 = false;
        goto L7
    }

    @Override // java.util.concurrent.Future
    public final V get() throws InterruptedException, ExecutionException {
        if (Thread.interrupted() == true) goto L34;
        Object r0 = this.value;
        if (r0 == null) goto L7;
        boolean r3 = true;
    L9:
        if ((r3 & (!(r0 instanceof f))) == true) goto L11;
        h r1 = this.waiters;
        if (r1 == h.c) goto L32;
        h r4 = new h();
    L15:
        r4.a(r1);
        if (ATOMIC_HELPER.c(this, r1, r4) == true) goto L17;
        r1 = this.waiters;
        if (r1 != h.c) goto L15;
    L17:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L27;
        Object r2 = this.value;
        if (r2 == null) goto L22;
        boolean r5 = true;
    L24:
        if ((r5 & (!(r2 instanceof f))) == false) goto L17;
        return getDoneValue(r2);
    L22:
        r5 = false;
        goto L24
    L27:
        removeWaiter(r4);
        throw new InterruptedException();
    L32:
        return getDoneValue(this.value);
    L11:
        return getDoneValue(r0);
    L7:
        r3 = false;
        goto L9
    L34:
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final V get(long r20, TimeUnit r22) throws InterruptedException, TimeoutException, ExecutionException {
        long r4 = r22.toNanos(r20);
        if (Thread.interrupted() == true) goto L81;
        Object r6 = this.value;
        if (r6 == null) goto L7;
        boolean r9 = true;
    L9:
        if ((r9 & (!(r6 instanceof f))) == false) goto L13;
        return getDoneValue(r6);
    L13:
        if (r4 <= 0) goto L15;
        long r11 = System.nanoTime() + r4;
    L17:
        if (r4 < 1000) goto L43;
        h r7 = this.waiters;
        if (r7 == h.c) goto L41;
        h r15 = new h();
    L21:
        r15.a(r7);
        if (ATOMIC_HELPER.c(this, r7, r15) == true) goto L23;
        r7 = this.waiters;
        if (r7 != h.c) goto L21;
    L23:
        LockSupport.parkNanos(this, r4);
        if (Thread.interrupted() == true) goto L36;
        Object r5 = this.value;
        if (r5 == null) goto L28;
        boolean r8 = true;
    L30:
        if ((r8 & (!(r5 instanceof f))) == true) goto L32;
        r4 = r11 - System.nanoTime();
        if (r4 >= 1000) goto L23;
        removeWaiter(r15);
        goto L43
    L32:
        return getDoneValue(r5);
    L28:
        r8 = false;
        goto L30
    L36:
        removeWaiter(r15);
        throw new InterruptedException();
    L41:
        return getDoneValue(this.value);
    L43:
        if (r4 <= 0) goto L57;
        Object r10 = this.value;
        if (r10 == null) goto L47;
        boolean r12 = true;
    L49:
        if ((r12 & (!(r10 instanceof f))) == true) goto L51;
        if (Thread.interrupted() == true) goto L56;
        r4 = r11 - System.nanoTime();
        goto L43
    L56:
        throw new InterruptedException();
    L51:
        return getDoneValue(r10);
    L47:
        r12 = false;
        goto L49
    L57:
        String r13 = toString();
        String r14 = r22.toString();
        Locale r16 = Locale.ROOT;
        String r17 = r14.toLowerCase(r16);
        String r2 = "Waited " + r20 + " " + r22.toString().toLowerCase(r16);
        if ((r4 + 1000) >= 0) goto L75;
        String r3 = r2 + " (plus ";
        long r18 = -r4;
        long r19 = r22.convert(r18, TimeUnit.NANOSECONDS);
        long r21 = r18 - r22.toNanos(r19);
        if (r19 != 0) goto L62;
    L65:
        boolean r110 = true;
    L66:
        if (r19 <= 0) goto L71;
        String r23 = r3 + r19 + " " + r17;
        if (r110 == false) goto L70;
        r23 = r23 + ",";
    L70:
        r3 = r23 + " ";
    L71:
        if (r110 == false) goto L73;
        r3 = r3 + r21 + " nanoseconds ";
    L73:
        r2 = r3 + "delay)";
        goto L75
    L62:
        if (r21 > 1000) goto L65;
        r110 = false;
    L75:
        if (isDone() == false) goto L79;
        throw new TimeoutException(r2 + " but future completed as timeout expired");
    L79:
        throw new TimeoutException(r2 + " for " + r13);
    L15:
        r11 = 0;
        goto L17
    L7:
        r9 = false;
        goto L9
    L81:
        throw new InterruptedException();
    }

    protected void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.value instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object r0 = this.value;
        if (r0 == null) goto L5;
        boolean r2 = true;
    L7:
        return (!(r0 instanceof f)) & r2;
    L5:
        r2 = false;
        goto L7
    }

    final void maybePropagateCancellationTo(@Nullable Future<?> r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L6:
        if ((r0 & isCancelled()) == false) goto L9;
        r3.cancel(wasInterrupted());
        return;
    L9:
        return;
    L4:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    protected String pendingToString() {
        Object r0 = this.value;
        if ((r0 instanceof f) == false) goto L7;
        return "setFuture=[" + userObjectToString(((f) r0).b) + "]";
    L7:
        if ((this instanceof ScheduledFuture) == true) goto L9;
        return null;
    L9:
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected boolean set(@Nullable V r3) {
        if (r3 != null) goto L5;
        r3 = (V) NULL;
    L5:
        if (ATOMIC_HELPER.b(this, null, r3) == false) goto L8;
        complete(this);
        return true;
    L8:
        return false;
    }

    protected boolean setException(Throwable r3) {
        Failure r0 = new Failure((Throwable) checkNotNull(r3));
        if (ATOMIC_HELPER.b(this, null, r0) == false) goto L6;
        complete(this);
        return true;
    L6:
        return false;
    }

    protected boolean setFuture(m<? extends V> r6) {
        checkNotNull(r6);
        Object r0 = this.value;
        if (r0 != null) goto L23;
        if (r6.isDone() == false) goto L11;
        Object r7 = getFutureValue(r6);
        if (ATOMIC_HELPER.b(this, null, r7) == false) goto L10;
        complete(this);
        return true;
    L10:
        return false;
    L11:
        f r1 = new f(this, r6);
        if (ATOMIC_HELPER.b(this, null, r1) == true) goto L26;
        r0 = this.value;
        goto L23
    L26:
        r6.addListener(r1, DirectExecutor.INSTANCE);     // Catch: Throwable -> L15
    L20:
        return true;
    L15:
        th = move-exception;
        Failure r2 = new Failure(th);     // Catch: Throwable -> L18
    L19:
        ATOMIC_HELPER.b(this, r1, r2);
    L18:
        r2 = Failure.b;
    L23:
        if ((r0 instanceof c) == false) goto L25;
        r6.cancel(((c) r0).a);
    L25:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(super.toString());
        r0.append("[status=");
        if (isCancelled() == false) goto L7;
        String r1 = "CANCELLED";
    L5:
        r0.append(r1);
    L21:
        r0.append("]");
        return r0.toString();
    L7:
        if (isDone() == false) goto L23;
    L8:
        addDoneString(r0);
        goto L21
    L23:
        String r2 = pendingToString();     // Catch: RuntimeException -> L11
    L13:
        if (r2 == null) goto L18;
        if (r2.isEmpty() == true) goto L18;
        r0.append("PENDING, info=[");
        r0.append(r2);
        r0.append("]");
    L18:
        if (isDone() == true) goto L8;
        r1 = "PENDING";
    L11:
        e = move-exception;
        r2 = "Exception thrown from implementation: " + e.getClass();
        goto L13
    }

    protected final boolean wasInterrupted() {
        Object r0 = this.value;
        if ((r0 instanceof c) == true) goto L5;
    L7:
        return false;
    L5:
        if (((c) r0).a == false) goto L7;
        return true;
    }
}
