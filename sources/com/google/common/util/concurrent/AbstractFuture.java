package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ForOverride;
import com.google.j2objc.annotations.ReflectionSupport;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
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
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
@ReflectionSupport
public abstract class AbstractFuture<V> extends com.google.common.util.concurrent.internal.a implements m<V> {
    static final boolean d = false;
    private static final Logger f = null;
    private static final b g = null;
    private static final Object h = null;

    @CheckForNull
    private volatile Object a;

    @CheckForNull
    private volatile d b;

    @CheckForNull
    private volatile k c;

    private static final class Failure {
        static final Failure b = null;
        final Throwable a;

        static {
            final String r2 = "Failure occurred while trying to finish a future.";
            b = new Failure(new AnonymousClass1(r2));
        }

        Failure(Throwable r1) {
            this.a = (Throwable) com.google.common.base.o.p(r1);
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

        abstract boolean a(AbstractFuture<?> r1, @CheckForNull d r2, d r3);

        abstract boolean b(AbstractFuture<?> r1, @CheckForNull Object r2, Object r3);

        abstract boolean c(AbstractFuture<?> r1, @CheckForNull k r2, @CheckForNull k r3);

        abstract d d(AbstractFuture<?> r1, d r2);

        abstract k e(AbstractFuture<?> r1, k r2);

        abstract void f(k r1, @CheckForNull k r2);

        abstract void g(k r1, Thread r2);
    }

    private static final class c {

        @CheckForNull
        static final c c = null;

        @CheckForNull
        static final c d = null;
        final boolean a;

        @CheckForNull
        final Throwable b;

        static {
            if (AbstractFuture.d == false) goto L5;
            d = null;
            c = null;
            return;
        L5:
            d = new c(false, null);
            c = new c(true, null);
        }

        c(boolean r1, @CheckForNull Throwable r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static final class d {
        static final d d = null;

        @CheckForNull
        final Runnable a;

        @CheckForNull
        final Executor b;

        @CheckForNull
        d c;

        static {
            d = new d();
        }

        d() {
        }

        d(Runnable r1, Executor r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static final class e extends b {
        final AtomicReferenceFieldUpdater<k, Thread> a;
        final AtomicReferenceFieldUpdater<k, k> b;
        final AtomicReferenceFieldUpdater<AbstractFuture, k> c;
        final AtomicReferenceFieldUpdater<AbstractFuture, d> d;
        final AtomicReferenceFieldUpdater<AbstractFuture, Object> e;

        e(AtomicReferenceFieldUpdater<k, Thread> r2, AtomicReferenceFieldUpdater<k, k> r3, AtomicReferenceFieldUpdater<AbstractFuture, k> r4, AtomicReferenceFieldUpdater<AbstractFuture, d> r5, AtomicReferenceFieldUpdater<AbstractFuture, Object> r6) {
            super(null);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture<?> r2, @CheckForNull d r3, d r4) {
            return androidx.concurrent.futures.a.a(this.d, r2, r3, r4);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture<?> r2, @CheckForNull Object r3, Object r4) {
            return androidx.concurrent.futures.a.a(this.e, r2, r3, r4);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture<?> r2, @CheckForNull k r3, @CheckForNull k r4) {
            return androidx.concurrent.futures.a.a(this.c, r2, r3, r4);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        d d(AbstractFuture<?> r2, d r3) {
            return this.d.getAndSet(r2, r3);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        k e(AbstractFuture<?> r2, k r3) {
            return this.c.getAndSet(r2, r3);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void f(k r2, @CheckForNull k r3) {
            this.b.lazySet(r2, r3);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void g(k r2, Thread r3) {
            this.a.lazySet(r2, r3);
        }
    }

    private static final class f<V> implements Runnable {
        final AbstractFuture<V> a;
        final m<? extends V> b;

        f(AbstractFuture<V> r1, m<? extends V> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractFuture.c(this.a) == this) goto L5;
            return;
        L5:
            Object r0 = AbstractFuture.e(this.b);
            if (AbstractFuture.b().b(this.a, this, r0) == false) goto L9;
            AbstractFuture.f(this.a);
            return;
        }
    }

    private static final class g extends b {
        private g() {
            super(null);
        }

        /* synthetic */ g(a r1) {
            this();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture<?> r2, @CheckForNull d r3, d r4) {
            monitor-enter(r2);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (AbstractFuture.g(r2) != r3) goto L9;
            AbstractFuture.h(r2, r4);     // Catch: Throwable -> L11
            monitor-exit(r2);     // Catch: Throwable -> L11
            return true;
        L9:
            monitor-exit(r2);     // Catch: Throwable -> L11
            return false;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture<?> r2, @CheckForNull Object r3, Object r4) {
            monitor-enter(r2);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (AbstractFuture.c(r2) != r3) goto L9;
            AbstractFuture.d(r2, r4);     // Catch: Throwable -> L11
            monitor-exit(r2);     // Catch: Throwable -> L11
            return true;
        L9:
            monitor-exit(r2);     // Catch: Throwable -> L11
            return false;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture<?> r2, @CheckForNull k r3, @CheckForNull k r4) {
            monitor-enter(r2);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (AbstractFuture.i(r2) != r3) goto L9;
            AbstractFuture.j(r2, r4);     // Catch: Throwable -> L11
            monitor-exit(r2);     // Catch: Throwable -> L11
            return true;
        L9:
            monitor-exit(r2);     // Catch: Throwable -> L11
            return false;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        d d(AbstractFuture<?> r2, d r3) {
            monitor-enter(r2);
            d r0 = AbstractFuture.g(r2);     // Catch: Throwable -> L8
            if (r0 == r3) goto L6;
            AbstractFuture.h(r2, r3);     // Catch: Throwable -> L8
        L6:
            monitor-exit(r2);     // Catch: Throwable -> L8
            return r0;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        k e(AbstractFuture<?> r2, k r3) {
            monitor-enter(r2);
            k r0 = AbstractFuture.i(r2);     // Catch: Throwable -> L8
            if (r0 == r3) goto L6;
            AbstractFuture.j(r2, r3);     // Catch: Throwable -> L8
        L6:
            monitor-exit(r2);     // Catch: Throwable -> L8
            return r0;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void f(k r1, @CheckForNull k r2) {
            r1.b = r2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void g(k r1, Thread r2) {
            r1.a = r2;
        }
    }

    interface h<V> extends m<V> {
    }

    static abstract class i<V> extends AbstractFuture<V> implements h<V> {
        i() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.m
        public final void addListener(Runnable r1, Executor r2) {
            super.addListener(r1, r2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        @CanIgnoreReturnValue
        public final boolean cancel(boolean r1) {
            return super.cancel(r1);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        @CanIgnoreReturnValue
        @ParametricNullness
        public final V get() throws InterruptedException, ExecutionException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        @CanIgnoreReturnValue
        @ParametricNullness
        public final V get(long r1, TimeUnit r3) throws InterruptedException, ExecutionException, TimeoutException {
            return (V) super.get(r1, r3);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }
    }

    private static final class j extends b {
        static final Unsafe a = null;
        static final long b = 0;
        static final long c = 0;
        static final long d = 0;
        static final long e = 0;
        static final long f = 0;

        class a implements PrivilegedExceptionAction<Unsafe> {
            a() {
            }

            public Unsafe a() throws Exception {
                Field[] r1 = Unsafe.class.getDeclaredFields();
                int r2 = r1.length;
                int r3 = 0;
            L3:
                if (r3 >= r2) goto L10;
                Field r4 = r1[r3];
                r4.setAccessible(true);
                Object r5 = r4.get(null);
                if (Unsafe.class.isInstance(r5) == true) goto L7;
                r3 = r3 + 1;
                goto L3
            L7:
                return (Unsafe) Unsafe.class.cast(r5);
            L10:
                throw new NoSuchFieldError("the Unsafe");
            }

            @Override // java.security.PrivilegedExceptionAction
            public /* bridge */ /* synthetic */ Unsafe run() throws Exception {
                return a();
            }
        }

        static {
            Unsafe r1 = Unsafe.getUnsafe();     // Catch: SecurityException -> L5
        L16:
            c = r1.objectFieldOffset(AbstractFuture.class.getDeclaredField("c"));     // Catch: Exception -> L8
            b = r1.objectFieldOffset(AbstractFuture.class.getDeclaredField("b"));     // Catch: Exception -> L8
            d = r1.objectFieldOffset(AbstractFuture.class.getDeclaredField("a"));     // Catch: Exception -> L8
            e = r1.objectFieldOffset(k.class.getDeclaredField("a"));     // Catch: Exception -> L8
            f = r1.objectFieldOffset(k.class.getDeclaredField("b"));     // Catch: Exception -> L8
            a = r1;     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            com.google.common.base.t.e(e);
            throw new RuntimeException(e);
        L5:
            r1 = (Unsafe) AccessController.doPrivileged(new a());     // Catch: PrivilegedActionException -> L11
        L11:
            e = move-exception;
            throw new RuntimeException("Could not initialize intrinsics", e.getCause());
        }

        private j() {
            super(null);
        }

        /* synthetic */ j(a r1) {
            this();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture<?> r7, @CheckForNull d r8, d r9) {
            return com.google.android.gms.internal.ads.r.a(a, r7, b, r8, r9);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture<?> r7, @CheckForNull Object r8, Object r9) {
            return com.google.android.gms.internal.ads.r.a(a, r7, d, r8, r9);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture<?> r7, @CheckForNull k r8, @CheckForNull k r9) {
            return com.google.android.gms.internal.ads.r.a(a, r7, c, r8, r9);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        d d(AbstractFuture<?> r3, d r4) {
        L2:
            d r0 = AbstractFuture.g(r3);
            if (r4 == r0) goto L4;
            if (a(r3, r0, r4) == false) goto L2;
            return r0;
        L4:
            return r0;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        k e(AbstractFuture<?> r3, k r4) {
        L2:
            k r0 = AbstractFuture.i(r3);
            if (r4 == r0) goto L4;
            if (c(r3, r0, r4) == false) goto L2;
            return r0;
        L4:
            return r0;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void f(k r4, @CheckForNull k r5) {
            a.putObject(r4, f, r5);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void g(k r4, Thread r5) {
            a.putObject(r4, e, r5);
        }
    }

    private static final class k {
        static final k c = null;

        @CheckForNull
        volatile Thread a;

        @CheckForNull
        volatile k b;

        static {
            c = new k(false);
        }

        k() {
            AbstractFuture.b().g(this, Thread.currentThread());
        }

        k(boolean r1) {
        }

        void a(@CheckForNull k r2) {
            AbstractFuture.b().f(this, r2);
        }

        void b() {
            Thread r0 = this.a;
            if (r0 == null) goto L6;
            this.a = null;
            LockSupport.unpark(r0);
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.common.util.concurrent.AbstractFuture$a] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    static {
        boolean r1 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));     // Catch: SecurityException -> L5
    L6:
        d = r1;
        f = Logger.getLogger(AbstractFuture.class.getName());
        ?? r2 = 0;
        r2 = 0;
        b r3 = new j(r2);     // Catch: Throwable -> L9
        th = null;
    L14:
        g = r3;
        if (r2 == 0) goto L17;
        ?? r0 = f;
        Level r4 = Level.SEVERE;
        r0.log(r4, "UnsafeAtomicHelper is broken!", th);
        r0.log(r4, "SafeAtomicHelper is broken!", r2);
    L17:
        h = new Object();
        return;
    L9:
        th = th;
        r3 = new e(AtomicReferenceFieldUpdater.newUpdater(k.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(k.class, k.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, k.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "a"));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        r3 = new g(r2);
        r2 = th;
    L5:
        r1 = false;
        goto L6
    }

    protected AbstractFuture() {
    }

    private void A(k r5) {
        r5.a = null;
    L3:
        k r6 = this.c;
        if (r6 == k.c) goto L5;
        k r1 = null;
    L7:
        if (r6 == null) goto L19;
        k r2 = r6.b;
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
        if (g.c(this, r6, r2) == true) goto L18;
    L19:
        return;
    }

    static /* synthetic */ b b() {
        return g;
    }

    static /* synthetic */ Object c(AbstractFuture r0) {
        return r0.a;
    }

    static /* synthetic */ Object d(AbstractFuture r0, Object r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ Object e(m r0) {
        return u(r0);
    }

    static /* synthetic */ void f(AbstractFuture r0) {
        r(r0);
    }

    static /* synthetic */ d g(AbstractFuture r0) {
        return r0.b;
    }

    static /* synthetic */ d h(AbstractFuture r0, d r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ k i(AbstractFuture r0) {
        return r0.c;
    }

    static /* synthetic */ k j(AbstractFuture r0, k r1) {
        r0.c = r1;
        return r1;
    }

    private void k(StringBuilder r4) {
        String r0 = "]";
        Object r1 = v(this);     // Catch: RuntimeException -> L5 CancellationException -> L7 ExecutionException -> L8
        r4.append("SUCCESS, result=[");     // Catch: RuntimeException -> L5 CancellationException -> L7 ExecutionException -> L8
        n(r4, r1);     // Catch: RuntimeException -> L5 CancellationException -> L7 ExecutionException -> L8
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

    private void l(StringBuilder r6) {
        int r0 = r6.length();
        r6.append("PENDING");
        Object r1 = this.a;
        if ((r1 instanceof f) == false) goto L18;
        r6.append(", setFuture=[");
        o(r6, ((f) r1).b);
    L5:
        r6.append("]");
    L15:
        if (isDone() == false) goto L20;
        r6.delete(r0, r6.length());
        k(r6);
        return;
    L20:
        return;
    L18:
        String r2 = com.google.common.base.r.a(y());     // Catch: Throwable -> L8 RuntimeException -> L10
    L12:
        if (r2 == null) goto L15;
        r6.append(", info=[");
        r6.append(r2);
    L8:
        e = move-exception;
        String r3 = String.valueOf(e.getClass());
        StringBuilder r4 = new StringBuilder(r3.length() + 38);
        r4.append("Exception thrown from implementation: ");
        r4.append(r3);
        r2 = r4.toString();
        goto L12
    }

    private void n(StringBuilder r2, @CheckForNull Object r3) {
        if (r3 != null) goto L5;
        String r4 = "null";
    L4:
        r2.append(r4);
        return;
    L5:
        if (r3 != this) goto L7;
        r4 = "this future";
        goto L4
    L7:
        r2.append(r3.getClass().getName());
        r2.append("@");
        r4 = Integer.toHexString(System.identityHashCode(r3));
        goto L4
    }

    private void o(StringBuilder r2, @CheckForNull Object r3) {
        if (r3 != this) goto L4;
        r2.append("this future");     // Catch: StackOverflowError -> L6 Throwable -> L8
    L11:
        return;
    L4:
        r2.append(r3);     // Catch: StackOverflowError -> L6 Throwable -> L8
    L8:
        e = move-exception;
        r2.append("Exception thrown from implementation: ");
        r2.append(e.getClass());
    }

    private static CancellationException p(String r1, @CheckForNull Throwable r2) {
        CancellationException r0 = new CancellationException(r1);
        r0.initCause(r2);
        return r0;
    }

    @CheckForNull
    private d q(@CheckForNull d r4) {
        d r0 = g.d(this, d.d);
        d r1 = r4;
        d r5 = r0;
    L3:
        if (r5 == null) goto L5;
        d r2 = r5.c;
        r5.c = r1;
        r1 = r5;
        r5 = r2;
        goto L3
    L5:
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
    private static void r(AbstractFuture<V> r4) {
        d r0 = null;
    L3:
        r4.z();
        r4.m();
        d r5 = r4.q(r0);
    L4:
        if (r5 == null) goto L14;
        r0 = r5.c;
        Runnable r1 = r5.a;
        Objects.requireNonNull(r1);
        Runnable r2 = r1;
        if ((r2 instanceof f) == false) goto L12;
        f r3 = (f) r2;
        r4 = r3.a;
        if (((AbstractFuture) r4).a != r3) goto L13;
        Object r6 = u(r3.b);
        if (g.b(r4, r3, r6) == true) goto L3;
    L13:
        r5 = r0;
        goto L4
    L12:
        Executor r7 = r5.b;
        Objects.requireNonNull(r7);
        s(r2, r7);
        goto L13
    }

    private static void s(Runnable r5, Executor r6) {
        r6.execute(r5);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        Logger r1 = f;
        Level r2 = Level.SEVERE;
        String r7 = String.valueOf(r5);
        String r8 = String.valueOf(r6);
        StringBuilder r4 = new StringBuilder((r7.length() + 57) + r8.length());
        r4.append("RuntimeException while executing runnable ");
        r4.append(r7);
        r4.append(" with executor ");
        r4.append(r8);
        r1.log(r2, r4.toString(), e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ParametricNullness
    private V t(Object r2) throws ExecutionException {
        if ((r2 instanceof c) == true) goto L13;
        if ((r2 instanceof Failure) == true) goto L11;
        if (r2 == h) goto L9;
        return r2;
    L9:
        return (V) p.b();
    L11:
        throw new ExecutionException(((Failure) r2).a);
    L13:
        throw p("Task was cancelled.", ((c) r2).b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Object u(m<?> r8) {
        if ((r8 instanceof h) == false) goto L15;
        Object r9 = ((AbstractFuture) r8).a;
        if ((r9 instanceof c) == false) goto L12;
        c r0 = (c) r9;
        if (r0.a == false) goto L12;
        if (r0.b == null) goto L11;
        r9 = new c(false, r0.b);
        goto L12
    L11:
        r9 = c.d;
    L12:
        Objects.requireNonNull(r9);
        return r9;
    L15:
        if ((r8 instanceof com.google.common.util.concurrent.internal.a) == false) goto L20;
        Throwable r1 = com.google.common.util.concurrent.internal.b.a((com.google.common.util.concurrent.internal.a) r8);
        if (r1 == null) goto L20;
        return new Failure(r1);
    L20:
        boolean r2 = r8.isCancelled();
        if (((!d) & r2) == false) goto L46;
        c r10 = c.d;
        Objects.requireNonNull(r10);
        return r10;
    L46:
        Object r3 = v(r8);     // Catch: Throwable -> L31 CancellationException -> L34 ExecutionException -> L40
        if (r2 == false) goto L28;
        String r5 = String.valueOf(r8);     // Catch: Throwable -> L31 CancellationException -> L34 ExecutionException -> L40
        StringBuilder r7 = new StringBuilder(r5.length() + 84);     // Catch: Throwable -> L31 CancellationException -> L34 ExecutionException -> L40
        r7.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");     // Catch: Throwable -> L31 CancellationException -> L34 ExecutionException -> L40
        r7.append(r5);     // Catch: Throwable -> L31 CancellationException -> L34 ExecutionException -> L40
        return new c(false, new IllegalArgumentException(r7.toString()));
    L28:
        if (r3 == null) goto L30;
        return r3;
    L30:
        return h;
    L34:
        e = move-exception;
        if (r2 == true) goto L39;
        String r11 = String.valueOf(r8);
        StringBuilder r4 = new StringBuilder(r11.length() + 77);
        r4.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
        r4.append(r11);
        return new Failure(new IllegalArgumentException(r4.toString(), e));
    L39:
        return new c(false, e);
    L40:
        e = move-exception;
        if (r2 == false) goto L45;
        String r12 = String.valueOf(r8);
        StringBuilder r6 = new StringBuilder(r12.length() + 84);
        r6.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
        r6.append(r12);
        return new c(false, new IllegalArgumentException(r6.toString(), e));
    L45:
        return new Failure(e.getCause());
    L31:
        th = move-exception;
        return new Failure(th);
    }

    @ParametricNullness
    private static <V> V v(Future<V> r1) throws ExecutionException {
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

    private void z() {
        k r0 = g.e(this, k.c);
    L3:
        if (r0 == null) goto L5;
        r0.b();
        r0 = r0.b;
        goto L3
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
    @CanIgnoreReturnValue
    protected boolean B(@ParametricNullness V r3) {
        if (r3 != null) goto L5;
        r3 = (V) h;
    L5:
        if (g.b(this, null, r3) == false) goto L8;
        r(this);
        return true;
    L8:
        return false;
    }

    @CanIgnoreReturnValue
    protected boolean C(Throwable r3) {
        Failure r0 = new Failure((Throwable) com.google.common.base.o.p(r3));
        if (g.b(this, null, r0) == false) goto L6;
        r(this);
        return true;
    L6:
        return false;
    }

    @CanIgnoreReturnValue
    protected boolean D(m<? extends V> r6) {
        com.google.common.base.o.p(r6);
        Object r0 = this.a;
        if (r0 != null) goto L23;
        if (r6.isDone() == false) goto L11;
        Object r7 = u(r6);
        if (g.b(this, null, r7) == false) goto L10;
        r(this);
        return true;
    L10:
        return false;
    L11:
        f r1 = new f(this, r6);
        if (g.b(this, null, r1) == true) goto L26;
        r0 = this.a;
        goto L23
    L26:
        r6.addListener(r1, DirectExecutor.INSTANCE);     // Catch: Throwable -> L15
    L20:
        return true;
    L15:
        th = move-exception;
        Failure r2 = new Failure(th);     // Catch: Throwable -> L18
    L19:
        g.b(this, r1, r2);
    L18:
        r2 = Failure.b;
    L23:
        if ((r0 instanceof c) == false) goto L25;
        r6.cancel(((c) r0).a);
    L25:
        return false;
    }

    protected final boolean E() {
        Object r0 = this.a;
        if ((r0 instanceof c) == true) goto L5;
    L7:
        return false;
    L5:
        if (((c) r0).a == false) goto L7;
        return true;
    }

    @Override // com.google.common.util.concurrent.internal.a
    @CheckForNull
    protected final Throwable a() {
        if ((this instanceof h) == false) goto L8;
        Object r0 = this.a;
        if ((r0 instanceof Failure) == true) goto L7;
        return null;
    L7:
        return ((Failure) r0).a;
    L8:
        return null;
    }

    @Override // com.google.common.util.concurrent.m
    public void addListener(Runnable r4, Executor r5) {
        com.google.common.base.o.q(r4, "Runnable was null.");
        com.google.common.base.o.q(r5, "Executor was null.");
        if (isDone() == true) goto L12;
        d r0 = this.b;
        if (r0 == d.d) goto L12;
        d r1 = new d(r4, r5);
    L7:
        r1.c = r0;
        if (g.a(this, r0, r1) == true) goto L9;
        r0 = this.b;
        if (r0 != d.d) goto L7;
    L9:
        return;
    L12:
        s(r4, r5);
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    public boolean cancel(boolean r8) {
        Object r0 = this.a;
        if (r0 != null) goto L5;
        boolean r3 = true;
    L7:
        if ((r3 | (r0 instanceof f)) == true) goto L9;
        return false;
    L9:
        if (d == false) goto L11;
        c r4 = new c(r8, new CancellationException("Future.cancel() was called."));
    L15:
        boolean r5 = false;
        AbstractFuture<V> r6 = this;
    L17:
        if (g.b(r6, r0, r4) == true) goto L18;
        r0 = r6.a;
        if ((r0 instanceof f) == true) goto L17;
        return r5;
    L18:
        if (r8 == false) goto L20;
        r6.w();
    L20:
        r(r6);
        if ((r0 instanceof f) == false) goto L48;
        m<? extends V> r1 = ((f) r0).b;
        if ((r1 instanceof h) == false) goto L31;
        r6 = (AbstractFuture) r1;
        r0 = r6.a;
        if (r0 != null) goto L27;
        boolean r7 = true;
    L29:
        if ((r7 | (r0 instanceof f)) == false) goto L49;
        r5 = true;
        goto L17
    L49:
        return true;
    L27:
        r7 = false;
        goto L29
    L31:
        r1.cancel(r8);
        return true;
    L48:
        return true;
    L11:
        if (r8 == false) goto L13;
        r4 = c.c;
    L14:
        Objects.requireNonNull(r4);
        goto L15
    L13:
        r4 = c.d;
        goto L14
    L5:
        r3 = false;
        goto L7
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    @ParametricNullness
    public V get() throws InterruptedException, ExecutionException {
        if (Thread.interrupted() == true) goto L34;
        Object r0 = this.a;
        if (r0 == null) goto L7;
        boolean r3 = true;
    L9:
        if ((r3 & (!(r0 instanceof f))) == true) goto L11;
        k r1 = this.c;
        if (r1 == k.c) goto L31;
        k r4 = new k();
    L15:
        r4.a(r1);
        if (g.c(this, r1, r4) == true) goto L17;
        r1 = this.c;
        if (r1 != k.c) goto L15;
    L17:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L27;
        Object r2 = this.a;
        if (r2 == null) goto L22;
        boolean r5 = true;
    L24:
        if ((r5 & (!(r2 instanceof f))) == false) goto L17;
        return t(r2);
    L22:
        r5 = false;
        goto L24
    L27:
        A(r4);
        throw new InterruptedException();
    L31:
        Object r6 = this.a;
        Objects.requireNonNull(r6);
        return t(r6);
    L11:
        return t(r0);
    L7:
        r3 = false;
        goto L9
    L34:
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    @ParametricNullness
    public V get(long r20, TimeUnit r22) throws InterruptedException, TimeoutException, ExecutionException {
        long r4 = r22.toNanos(r20);
        if (Thread.interrupted() == true) goto L81;
        Object r6 = this.a;
        if (r6 == null) goto L7;
        boolean r9 = true;
    L9:
        if ((r9 & (!(r6 instanceof f))) == false) goto L13;
        return t(r6);
    L13:
        if (r4 <= 0) goto L15;
        long r11 = System.nanoTime() + r4;
    L17:
        if (r4 < 1000) goto L43;
        k r7 = this.c;
        if (r7 == k.c) goto L40;
        k r15 = new k();
    L21:
        r15.a(r7);
        if (g.c(this, r7, r15) == true) goto L23;
        r7 = this.c;
        if (r7 != k.c) goto L21;
    L23:
        q.a(this, r4);
        if (Thread.interrupted() == true) goto L36;
        Object r5 = this.a;
        if (r5 == null) goto L28;
        boolean r8 = true;
    L30:
        if ((r8 & (!(r5 instanceof f))) == true) goto L32;
        r4 = r11 - System.nanoTime();
        if (r4 >= 1000) goto L23;
        A(r15);
        goto L43
    L32:
        return t(r5);
    L28:
        r8 = false;
        goto L30
    L36:
        A(r15);
        throw new InterruptedException();
    L40:
        Object r1 = this.a;
        Objects.requireNonNull(r1);
        return t(r1);
    L43:
        if (r4 <= 0) goto L57;
        Object r10 = this.a;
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
        return t(r10);
    L47:
        r12 = false;
        goto L49
    L57:
        String r13 = toString();
        String r14 = r22.toString();
        Locale r16 = Locale.ROOT;
        String r17 = r14.toLowerCase(r16);
        String r18 = r22.toString().toLowerCase(r16);
        StringBuilder r19 = new StringBuilder(String.valueOf(r18).length() + 28);
        r19.append("Waited ");
        r19.append(r20);
        r19.append(" ");
        r19.append(r18);
        String r2 = r19.toString();
        if ((r4 + 1000) >= 0) goto L75;
        String r3 = String.valueOf(r2).concat(" (plus ");
        long r21 = -r4;
        long r110 = r22.convert(r21, TimeUnit.NANOSECONDS);
        long r23 = r21 - r22.toNanos(r110);
        if (r110 != 0) goto L62;
    L65:
        boolean r111 = true;
    L66:
        if (r110 <= 0) goto L71;
        String r24 = String.valueOf(r3);
        StringBuilder r25 = new StringBuilder((r24.length() + 21) + String.valueOf(r17).length());
        r25.append(r24);
        r25.append(r110);
        r25.append(" ");
        r25.append(r17);
        String r26 = r25.toString();
        if (r111 == false) goto L70;
        r26 = String.valueOf(r26).concat(",");
    L70:
        r3 = String.valueOf(r26).concat(" ");
    L71:
        if (r111 == false) goto L73;
        String r27 = String.valueOf(r3);
        StringBuilder r28 = new StringBuilder(r27.length() + 33);
        r28.append(r27);
        r28.append(r23);
        r28.append(" nanoseconds ");
        r3 = r28.toString();
    L73:
        r2 = String.valueOf(r3).concat("delay)");
        goto L75
    L62:
        if (r23 > 1000) goto L65;
        r111 = false;
    L75:
        if (isDone() == true) goto L77;
        StringBuilder r29 = new StringBuilder((String.valueOf(r2).length() + 5) + String.valueOf(r13).length());
        r29.append(r2);
        r29.append(" for ");
        r29.append(r13);
        throw new TimeoutException(r29.toString());
    L77:
        throw new TimeoutException(String.valueOf(r2).concat(" but future completed as timeout expired"));
    L15:
        r11 = 0;
        goto L17
    L7:
        r9 = false;
        goto L9
    L81:
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object r0 = this.a;
        if (r0 == null) goto L5;
        boolean r2 = true;
    L7:
        return (!(r0 instanceof f)) & r2;
    L5:
        r2 = false;
        goto L7
    }

    @Beta
    @ForOverride
    protected void m() {
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.") == false) goto L5;
        String r1 = getClass().getSimpleName();
    L6:
        r0.append(r1);
        r0.append('@');
        r0.append(Integer.toHexString(System.identityHashCode(this)));
        r0.append("[status=");
        if (isCancelled() == false) goto L10;
        r0.append("CANCELLED");
    L13:
        r0.append("]");
        return r0.toString();
    L10:
        if (isDone() == false) goto L12;
        k(r0);
        goto L13
    L12:
        l(r0);
        goto L13
    L5:
        r1 = getClass().getName();
        goto L6
    }

    protected void w() {
    }

    final void x(@CheckForNull Future<?> r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L6:
        if ((r0 & isCancelled()) == false) goto L9;
        r3.cancel(E());
        return;
    L9:
        return;
    L4:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CheckForNull
    protected String y() {
        if ((this instanceof ScheduledFuture) == false) goto L6;
        long r0 = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder r3 = new StringBuilder(41);
        r3.append("remaining delay=[");
        r3.append(r0);
        r3.append(" ms]");
        return r3.toString();
    L6:
        return null;
    }
}
