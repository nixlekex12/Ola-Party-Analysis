package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.internal.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class CoroutineScheduler implements Executor, Closeable {

    @NotNull
    public static final a i = null;

    @NotNull
    private static final AtomicLongFieldUpdater j = null;

    @NotNull
    private static final AtomicLongFieldUpdater k = null;

    @NotNull
    private static final AtomicIntegerFieldUpdater l = null;

    @JvmField
    @NotNull
    public static final d0 m = null;

    @Volatile
    private volatile int _isTerminated;

    @JvmField
    public final int a;

    @JvmField
    public final int b;

    @JvmField
    public final long c;

    @Volatile
    private volatile long controlState;

    @JvmField
    @NotNull
    public final String d;

    @JvmField
    @NotNull
    public final kotlinx.coroutines.scheduling.c f;

    @JvmField
    @NotNull
    public final kotlinx.coroutines.scheduling.c g;

    @JvmField
    @NotNull
    public final y<c> h;

    @Volatile
    private volatile long parkedWorkersStack;

    public static final enum WorkerState extends Enum<WorkerState> {
        private static final /* synthetic */ WorkerState[] $VALUES = null;
        public static final WorkerState BLOCKING = null;
        public static final WorkerState CPU_ACQUIRED = null;
        public static final WorkerState DORMANT = null;
        public static final WorkerState PARKING = null;
        public static final WorkerState TERMINATED = null;

        private static final /* synthetic */ WorkerState[] $values() {
            return new WorkerState[]{CPU_ACQUIRED, BLOCKING, PARKING, DORMANT, TERMINATED};
        }

        static {
            CPU_ACQUIRED = new WorkerState("CPU_ACQUIRED", 0);
            BLOCKING = new WorkerState("BLOCKING", 1);
            PARKING = new WorkerState("PARKING", 2);
            DORMANT = new WorkerState("DORMANT", 3);
            TERMINATED = new WorkerState("TERMINATED", 4);
            $VALUES = $values();
        }

        private WorkerState(String r1, int r2) {
            super(r1, r2);
        }

        public static WorkerState valueOf(String r1) {
            return (WorkerState) Enum.valueOf(WorkerState.class, r1);
        }

        public static WorkerState[] values() {
            return (WorkerState[]) $VALUES.clone();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[WorkerState.values().length];
            r0[WorkerState.PARKING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[WorkerState.BLOCKING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[WorkerState.CPU_ACQUIRED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[WorkerState.DORMANT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[WorkerState.TERMINATED.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    @SourceDebugExtension
    public final class c extends Thread {

        @NotNull
        private static final AtomicIntegerFieldUpdater j = null;

        @JvmField
        @NotNull
        public final m a;

        @NotNull
        private final Ref$ObjectRef<g> b;

        @JvmField
        @NotNull
        public WorkerState c;
        private long d;
        private long f;
        private int g;

        @JvmField
        public boolean h;
        final /* synthetic */ CoroutineScheduler i;
        private volatile int indexInArray;

        @Nullable
        private volatile Object nextParkedWorker;

        @Volatile
        private volatile int workerCtl;

        static {
            j = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");
        }

        private c(CoroutineScheduler r1) {
            this.i = r1;
            super("\u200bkotlinx.coroutines.scheduling.CoroutineScheduler$Worker");
            setDaemon(true);
            this.a = new m();
            this.b = new Ref$ObjectRef();
            this.c = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.m;
            this.g = Random.Default.nextInt();
        }

        public c(CoroutineScheduler r1, int r2) {
            this(r1);
            q(r2);
        }

        public static final /* synthetic */ CoroutineScheduler a(c r0) {
            return r0.i;
        }

        private final void b(int r4) {
            if (r4 != 0) goto L4;
            return;
        L4:
            CoroutineScheduler r5 = this.i;
            CoroutineScheduler.a().addAndGet(r5, -2097152);
            if (this.c == WorkerState.TERMINATED) goto L8;
            this.c = WorkerState.DORMANT;
            return;
        }

        private final void c(int r1) {
            if (r1 != 0) goto L5;
            return;
        L5:
            if (u(WorkerState.BLOCKING) == false) goto L8;
            this.i.v();
            return;
        }

        private final void d(g r3) {
            int r0 = r3.b.b();
            k(r0);
            c(r0);
            this.i.n(r3);
            b(r0);
        }

        private final g e(boolean r2) {
            if (r2 == true) goto L4;
            g r3 = o();
            if (r3 == null) goto L22;
            return r3;
        L22:
            return v(3);
        L4:
            if (m(this.i.a * 2) != 0) goto L6;
            boolean r4 = true;
        L7:
            if (r4 == false) goto L11;
            g r0 = o();
            if (r0 == null) goto L11;
            return r0;
        L11:
            g r1 = this.a.g();
            if (r1 == null) goto L14;
            return r1;
        L14:
            if (r4 == true) goto L22;
            g r5 = o();
            if (r5 == null) goto L22;
            return r5;
        L6:
            r4 = false;
            goto L7
        }

        private final g f() {
            g r0 = this.a.h();
            if (r0 != null) goto L8;
            g r1 = this.i.g.d();
            if (r1 == null) goto L7;
            return r1;
        L7:
            return v(1);
        L8:
            return r0;
        }

        @NotNull
        public static final AtomicIntegerFieldUpdater j() {
            return j;
        }

        private final void k(int r3) {
            this.d = 0;
            if (this.c != WorkerState.PARKING) goto L6;
            this.c = WorkerState.BLOCKING;
            return;
        }

        private final boolean l() {
            if (this.nextParkedWorker == CoroutineScheduler.m) goto L5;
            return true;
        L5:
            return false;
        }

        private final void n() {
            if (this.d != 0) goto L5;
            this.d = System.nanoTime() + this.i.c;
        L5:
            LockSupport.parkNanos(this.i.c);
            if ((System.nanoTime() - this.d) < 0) goto L9;
            this.d = 0;
            w();
            return;
        }

        private final g o() {
            if (m(2) != 0) goto L10;
            g r0 = this.i.f.d();
            if (r0 == null) goto L7;
            return r0;
        L7:
            kotlinx.coroutines.scheduling.c r1 = this.i.g;
        L9:
            return r1.d();
        L10:
            g r2 = this.i.g.d();
            if (r2 == null) goto L13;
            return r2;
        L13:
            r1 = this.i.f;
            goto L9
        }

        private final void p() {
        L3:
            boolean r1 = false;
        L5:
            if (this.i.isTerminated() == true) goto L17;
            if (this.c == WorkerState.TERMINATED) goto L17;
            g r2 = g(this.h);
            if (r2 != null) goto L10;
            this.h = false;
            if (this.f != 0) goto L13;
            t();
            goto L5
        L13:
            if (r1 == true) goto L15;
            r1 = true;
            goto L5
        L15:
            u(WorkerState.PARKING);
            Thread.interrupted();
            LockSupport.parkNanos(this.f);
            this.f = 0;
            goto L3
        L10:
            this.f = 0;
            d(r2);
        L17:
            u(WorkerState.TERMINATED);
        }

        private final boolean s() {
            if (this.c != WorkerState.CPU_ACQUIRED) goto L5;
        L4:
            return true;
        L5:
            CoroutineScheduler r0 = this.i;
            AtomicLongFieldUpdater r1 = CoroutineScheduler.a();
        L6:
            long r6 = r1.get(r0);
            if (((int) ((9223367638808264704L & r6) >> 42)) == 0) goto L8;
            AtomicLongFieldUpdater r4 = CoroutineScheduler.a();
            if (r4.compareAndSet(r0, r6, r6 - 4398046511104L) == false) goto L6;
            boolean r2 = true;
        L12:
            if (r2 == false) goto L18;
            this.c = WorkerState.CPU_ACQUIRED;
            goto L4
        L18:
            return false;
        L8:
            r2 = false;
            goto L12
        }

        private final void t() {
            if (l() == true) goto L6;
            this.i.k(this);
            return;
        L6:
            j.set(this, -1);
        L8:
            if (l() == false) goto L17;
            if (j.get(this) != (-1)) goto L22;
            if (this.i.isTerminated() == true) goto L23;
            if (this.c == WorkerState.TERMINATED) goto L24;
            u(WorkerState.PARKING);
            Thread.interrupted();
            n();
            goto L8
        L24:
            return;
        L23:
            return;
        L22:
            return;
        }

        private final g v(int r19) {
            int r2 = (int) (CoroutineScheduler.a().get(this.i) & 2097151);
            if (r2 >= 2) goto L5;
            return null;
        L5:
            int r3 = m(r2);
            CoroutineScheduler r4 = this.i;
            int r5 = 0;
            long r8 = Long.MAX_VALUE;
        L7:
            if (r5 >= r2) goto L24;
            r3 = r3 + 1;
            if (r3 <= r2) goto L11;
            r3 = 1;
        L11:
            c r12 = r4.h.b(r3);
            if (r12 == null) goto L22;
            if (r12 == this) goto L22;
            long r13 = r12.a.n(r19, this.b);
            if (r13 == (-1)) goto L16;
            if (r13 <= 0) goto L22;
            r8 = Math.min(r8, r13);
            goto L22
        L16:
            Ref$ObjectRef<g> r6 = this.b;
            g r7 = r6.element;
            r6.element = null;
            return r7;
        L22:
            r5 = r5 + 1;
            goto L7
        L24:
            if (r8 != Long.MAX_VALUE) goto L27;
            r8 = 0;
        L27:
            this.f = r8;
            return null;
        }

        private final void w() {
            CoroutineScheduler r0 = this.i;
            y<c> r1 = r0.h;
            monitor-enter(r1);
        L23:
            th = move-exception;
            throw th;
        L5:
            if (r0.isTerminated() == false) goto L9;
            monitor-exit(r1);
            return;
        L9:
            if (((int) (CoroutineScheduler.a().get(r0) & 2097151)) > r0.a) goto L13;
            monitor-exit(r1);
            return;
        L13:
            if (j.compareAndSet(this, -1, 1) == true) goto L16;
            monitor-exit(r1);
            return;
        L16:
            int r2 = this.indexInArray;     // Catch: Throwable -> L23
            q(0);     // Catch: Throwable -> L23
            r0.m(this, r2, 0);     // Catch: Throwable -> L23
            int r4 = (int) (CoroutineScheduler.a().getAndDecrement(r0) & 2097151);     // Catch: Throwable -> L23
            if (r4 == r2) goto L19;
            c r3 = r0.h.b(r4);     // Catch: Throwable -> L23
            Intrinsics.e(r3);     // Catch: Throwable -> L23
            c r5 = r3;     // Catch: Throwable -> L23
            r0.h.c(r2, r5);     // Catch: Throwable -> L23
            r5.q(r2);     // Catch: Throwable -> L23
            r0.m(r5, r4, r2);     // Catch: Throwable -> L23
        L19:
            r0.h.c(r4, null);     // Catch: Throwable -> L23
            Unit r6 = Unit.a;     // Catch: Throwable -> L23
            monitor-exit(r1);
            this.c = WorkerState.TERMINATED;
        }

        @Nullable
        public final g g(boolean r2) {
            if (s() == false) goto L7;
            return e(r2);
        L7:
            return f();
        }

        public final int h() {
            return this.indexInArray;
        }

        @Nullable
        public final Object i() {
            return this.nextParkedWorker;
        }

        public final int m(int r4) {
            int r0 = this.g;
            int r1 = r0 ^ (r0 << 13);
            int r2 = r1 ^ (r1 >> 17);
            int r3 = r2 ^ (r2 << 5);
            this.g = r3;
            int r5 = r4 - 1;
            if ((r5 & r4) != 0) goto L7;
            return r3 & r5;
        L7:
            return (r3 & Integer.MAX_VALUE) % r4;
        }

        public final void q(int r3) {
            StringBuilder r0 = new StringBuilder();
            r0.append(this.i.d);
            r0.append("-worker-");
            if (r3 != 0) goto L5;
            String r1 = "TERMINATED";
        L6:
            r0.append(r1);
            setName(com.yy.base.taskexecutor.hook.f.f(r0.toString(), "\u200bkotlinx.coroutines.scheduling.CoroutineScheduler$Worker"));
            this.indexInArray = r3;
            return;
        L5:
            r1 = String.valueOf(r3);
            goto L6
        }

        public final void r(@Nullable Object r1) {
            this.nextParkedWorker = r1;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            p();
        }

        public final boolean u(@NotNull WorkerState r7) {
            WorkerState r0 = this.c;
            if (r0 != WorkerState.CPU_ACQUIRED) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L8;
            CoroutineScheduler r2 = this.i;
            CoroutineScheduler.a().addAndGet(r2, 4398046511104L);
        L8:
            if (r0 == r7) goto L10;
            this.c = r7;
        L10:
            return r1;
        L5:
            r1 = false;
            goto L6
        }
    }

    static {
        i = new a(null);
        j = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
        k = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
        l = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");
        m = new d0("NOT_IN_STACK");
    }

    public CoroutineScheduler(int r4, int r5, long r6, @NotNull String r8) {
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r8;
        boolean r0 = true;
        if (r4 < 1) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L31;
        if (r5 < r4) goto L9;
        boolean r2 = true;
    L11:
        if (r2 == false) goto L29;
        if (r5 > 2097150) goto L15;
        boolean r3 = true;
    L16:
        if (r3 == false) goto L27;
        if (r6 > 0) goto L21;
        r0 = false;
    L21:
        if (r0 == false) goto L25;
        this.f = new kotlinx.coroutines.scheduling.c();
        this.g = new kotlinx.coroutines.scheduling.c();
        this.h = new y((r4 + 1) * 2);
        this.controlState = ((long) r4) << 42;
        this._isTerminated = 0;
        return;
    L25:
        throw new IllegalArgumentException(("Idle worker keep alive time " + r6 + " must be positive").toString());
    L27:
        throw new IllegalArgumentException(("Max pool size " + r5 + " should not exceed maximal supported number of threads 2097150").toString());
    L15:
        r3 = false;
        goto L16
    L29:
        throw new IllegalArgumentException(("Max pool size " + r5 + " should be greater than or equals to core pool size " + r4).toString());
    L9:
        r2 = false;
        goto L11
    L31:
        throw new IllegalArgumentException(("Core pool size " + r4 + " should be at least 1").toString());
    L5:
        r1 = false;
        goto L6
    }

    private final boolean B(long r5) {
        if (kotlin.ranges.l.c(((int) (2097151 & r5)) - ((int) ((r5 & 4398044413952L) >> 21)), 0) >= this.a) goto L11;
        int r6 = c();
        if (r6 == 1) goto L7;
    L9:
        if (r6 <= 0) goto L11;
        return true;
    L7:
        if (this.a <= 1) goto L9;
        c();
    L11:
        return false;
    }

    static /* synthetic */ boolean C(CoroutineScheduler r0, long r1, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = k.get(r0);
    L6:
        return r0.B(r1);
    }

    private final boolean K() {
    L2:
        c r0 = j();
        if (r0 == null) goto L4;
        if (c.j().compareAndSet(r0, -1, 0) == false) goto L2;
        LockSupport.unpark(r0);
        return true;
    L4:
        return false;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater a() {
        return k;
    }

    private final boolean b(g r3) {
        boolean r1 = true;
        if (r3.b.b() == 1) goto L6;
        r1 = false;
    L6:
        if (r1 == false) goto L8;
        kotlinx.coroutines.scheduling.c r0 = this.g;
    L10:
        return r0.a(r3);
    L8:
        r0 = this.f;
        goto L10
    }

    private final int c() {
        y<c> r0 = this.h;
        monitor-enter(r0);
    L37:
        th = move-exception;
        throw th;
    L5:
        if (isTerminated() == true) goto L7;
        AtomicLongFieldUpdater r1 = k;     // Catch: Throwable -> L37
        long r2 = r1.get(this);     // Catch: Throwable -> L37
        int r7 = (int) (r2 & 2097151);     // Catch: Throwable -> L37
        int r3 = r7 - ((int) ((r2 & 4398044413952L) >> 21));     // Catch: Throwable -> L37
        boolean r4 = false;
        int r5 = kotlin.ranges.l.c(r3, 0);     // Catch: Throwable -> L37
        if (r5 < this.a) goto L14;
        monitor-exit(r0);
        return 0;
    L14:
        if (r7 < this.b) goto L17;
        monitor-exit(r0);
        return 0;
    L17:
        int r8 = ((int) (a().get(this) & 2097151)) + 1;     // Catch: Throwable -> L37
        if (r8 > 0) goto L20;
    L22:
        boolean r9 = false;
    L23:
        if (r9 == false) goto L36;
        c r10 = new c(this, r8);     // Catch: Throwable -> L37
        this.h.c(r8, r10);     // Catch: Throwable -> L37
        if (r8 != ((int) (2097151 & r1.incrementAndGet(this)))) goto L28;
        r4 = true;
    L28:
        if (r4 == false) goto L34;
        int r6 = r5 + 1;
        monitor-exit(r0);
        com.yy.base.taskexecutor.hook.f.h(r10, "\u200bkotlinx.coroutines.scheduling.CoroutineScheduler").start();
        return r6;
    L34:
        throw new IllegalArgumentException("Failed requirement.".toString());     // Catch: Throwable -> L37
    L36:
        throw new IllegalArgumentException("Failed requirement.".toString());     // Catch: Throwable -> L37
    L20:
        if (this.h.b(r8) != null) goto L22;
        r9 = true;
        goto L23
    L7:
        monitor-exit(r0);
        return -1;
    }

    private final c e() {
        Thread r0 = Thread.currentThread();
        if ((r0 instanceof c) == false) goto L5;
        c r1 = (c) r0;
    L6:
        if (r1 != null) goto L8;
        return null;
    L8:
        if (Intrinsics.c(c.a(r1), this) == true) goto L10;
        return null;
    L10:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void h(CoroutineScheduler r0, Runnable r1, h r2, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = k.g;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = false;
    L8:
        r0.g(r1, r2, r3);
    }

    private final int i(c r2) {
    L2:
        Object r3 = r2.i();
        if (r3 == m) goto L4;
        if (r3 == null) goto L7;
        r2 = (c) r3;
        int r0 = r2.h();
        if (r0 == 0) goto L2;
        return r0;
    L7:
        return 0;
    L4:
        return -1;
    }

    private final c j() {
        AtomicLongFieldUpdater r0 = j;
    L3:
        long r3 = r0.get(this);
        int r2 = (int) (2097151 & r3);
        c r7 = this.h.b(r2);
        if (r7 == null) goto L5;
        long r1 = (2097152 + r3) & (-2097152);
        int r5 = i(r7);
        if (r5 < 0) goto L3;
        if (j.compareAndSet(this, r3, ((long) r5) | r1) == false) goto L3;
        r7.r(m);
        return r7;
    L5:
        return null;
    }

    private final void s(long r1, boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        if (K() == false) goto L8;
        return;
    L8:
        if (B(r1) == false) goto L10;
        return;
    L10:
        K();
    }

    private final g w(c r3, g r4, boolean r5) {
        if (r3 != null) goto L5;
        return r4;
    L5:
        if (r3.c != WorkerState.TERMINATED) goto L8;
        return r4;
    L8:
        if (r4.b.b() == 0) goto L10;
    L12:
        r3.h = true;
        return r3.a.a(r4, r5);
    L10:
        if (r3.c != WorkerState.BLOCKING) goto L12;
        return r4;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        p(10000);
    }

    @NotNull
    public final g d(@NotNull Runnable r4, @NotNull h r5) {
        long r0 = k.f.a();
        if ((r4 instanceof g) == false) goto L7;
        g r6 = (g) r4;
        r6.a = r0;
        r6.b = r5;
        return r6;
    L7:
        return new j(r4, r0, r5);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable r7) {
        h(this, r7, null, false, 6, null);
    }

    public final void g(@NotNull Runnable r6, @NotNull h r7, boolean r8) {
        kotlinx.coroutines.c.a();
        g r9 = d(r6, r7);
        boolean r0 = false;
        if (r9.b.b() != 1) goto L5;
        boolean r10 = true;
    L6:
        if (r10 == false) goto L8;
        long r2 = k.addAndGet(this, 2097152);
    L9:
        c r4 = e();
        g r11 = w(r4, r9, r8);
        if (r11 != null) goto L12;
    L16:
        if (r8 == false) goto L19;
        if (r4 == null) goto L19;
        r0 = true;
    L19:
        if (r10 == false) goto L21;
        s(r2, r0);
        return;
    L21:
        if (r0 == false) goto L23;
        return;
    L23:
        v();
        return;
    L12:
        if (b(r11) == true) goto L16;
        throw new RejectedExecutionException(this.d + " was terminated");
    L8:
        r2 = 0;
        goto L9
    L5:
        r10 = false;
        goto L6
    }

    public final boolean isTerminated() {
        if (l.get(this) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean k(@NotNull c r10) {
        if (r10.i() == m) goto L6;
        return false;
    L6:
        AtomicLongFieldUpdater r0 = j;
    L7:
        long r3 = r0.get(this);
        int r2 = (int) (2097151 & r3);
        int r1 = r10.h();
        r10.r(this.h.b(r2));
        if (j.compareAndSet(this, r3, ((2097152 + r3) & (-2097152)) | ((long) r1)) == false) goto L7;
        return true;
    }

    public final void m(@NotNull c r10, int r11, int r12) {
        AtomicLongFieldUpdater r0 = j;
    L3:
        long r3 = r0.get(this);
        int r2 = (int) (2097151 & r3);
        long r5 = (2097152 + r3) & (-2097152);
        if (r2 != r11) goto L8;
        if (r12 != 0) goto L7;
        r2 = i(r10);
        goto L8
    L7:
        r2 = r12;
    L8:
        if (r2 < 0) goto L3;
        if (j.compareAndSet(this, r3, r5 | ((long) r2)) == false) goto L3;
    }

    public final void n(@NotNull g r3) {
        r3.run();     // Catch: Throwable -> L4
    L3:
        kotlinx.coroutines.c.a();
        return;
    L4:
        th = move-exception;
        Thread r0 = Thread.currentThread();     // Catch: Throwable -> L8
        r0.getUncaughtExceptionHandler().uncaughtException(r0, th);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        kotlinx.coroutines.c.a();
        throw th;
    }

    public final void p(long r8) {
        if (l.compareAndSet(this, 0, 1) == true) goto L5;
        return;
    L5:
        c r0 = e();
        y<c> r1 = this.h;
        monitor-enter(r1);
        int r4 = (int) (a().get(this) & 2097151);
        monitor-exit(r1);
        if (1 > r4) goto L20;
        int r2 = 1;
    L12:
        c r3 = this.h.b(r2);
        Intrinsics.e(r3);
        c r5 = r3;
        if (r5 != r0) goto L15;
    L18:
        if (r2 == r4) goto L20;
        r2 = r2 + 1;
    L15:
        if (r5.isAlive() == false) goto L17;
        LockSupport.unpark(r5);
        r5.join(r8);
        goto L15
    L17:
        r5.a.f(this.g);
    L20:
        this.g.b();
        this.f.b();
    L21:
        if (r0 == null) goto L24;
        g r9 = r0.g(true);
        if (r9 == null) goto L24;
    L32:
        n(r9);
    L24:
        r9 = this.f.d();
        if (r9 != null) goto L32;
        r9 = this.g.d();
        if (r9 != null) goto L32;
        if (r0 == null) goto L30;
        r0.u(WorkerState.TERMINATED);
    L30:
        j.set(this, 0);
        k.set(this, 0);
        return;
    L33:
        th = move-exception;
        throw th;
    }

    @NotNull
    public String toString() {
        ArrayList r0 = new ArrayList();
        int r1 = this.h.a();
        int r2 = 0;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = 1;
    L3:
        if (r8 >= r1) goto L27;
        c r9 = this.h.b(r8);
        if (r9 == null) goto L26;
        int r10 = r9.a.e();
        int r11 = b.a[r9.c.ordinal()];
        if (r11 != 1) goto L10;
        r5 = r5 + 1;
        goto L26
    L10:
        if (r11 != 2) goto L12;
        r4 = r4 + 1;
        StringBuilder r12 = new StringBuilder();
        r12.append(r10);
        char r13 = 'b';
    L24:
        r12.append(r13);
        r0.add(r12.toString());
        goto L26
    L12:
        if (r11 != 3) goto L14;
        r2 = r2 + 1;
        r12 = new StringBuilder();
        r12.append(r10);
        r13 = 'c';
        goto L24
    L14:
        if (r11 != 4) goto L16;
        r6 = r6 + 1;
        if (r10 <= 0) goto L26;
        r12 = new StringBuilder();
        r12.append(r10);
        r13 = 'd';
        goto L24
    L16:
        if (r11 != 5) goto L26;
        r7 = r7 + 1;
    L26:
        r8 = r8 + 1;
        goto L3
    L27:
        long r14 = k.get(this);
        return this.d + '@' + i0.b(this) + "[Pool Size {core = " + this.a + ", max = " + this.b + "}, Worker States {CPU = " + r2 + ", blocking = " + r4 + ", parked = " + r5 + ", dormant = " + r6 + ", terminated = " + r7 + "}, running workers queues = " + r0 + ", global CPU queue size = " + this.f.c() + ", global blocking queue size = " + this.g.c() + ", Control State {created workers= " + ((int) (2097151 & r14)) + ", blocking tasks = " + ((int) ((4398044413952L & r14) >> 21)) + ", CPUs acquired = " + (this.a - ((int) ((9223367638808264704L & r14) >> 42))) + "}]";
    }

    public final void v() {
        if (K() == false) goto L6;
        return;
    L6:
        if (C(this, 0, 1, null) == false) goto L8;
        return;
    L8:
        K();
    }
}
