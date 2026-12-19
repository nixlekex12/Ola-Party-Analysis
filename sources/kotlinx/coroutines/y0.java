package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public abstract class y0 extends z0 implements n0 {

    @NotNull
    private static final AtomicReferenceFieldUpdater g = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater h = null;

    @NotNull
    private static final AtomicIntegerFieldUpdater i = null;

    @Volatile
    @Nullable
    private volatile Object _delayed;

    @Volatile
    private volatile int _isCompleted;

    @Volatile
    @Nullable
    private volatile Object _queue;

    @SourceDebugExtension
    private final class a extends c {

        @NotNull
        private final l<Unit> c;
        final /* synthetic */ y0 d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(y0 r1, @NotNull long r2, l<? super Unit> r4) {
            this.d = r1;
            super(r2);
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.D(this.d, Unit.a);
        }

        @Override // kotlinx.coroutines.y0.c
        @NotNull
        public String toString() {
            return super.toString() + this.c;
        }
    }

    private static final class b extends c {

        @NotNull
        private final Runnable c;

        public b(long r1, @NotNull Runnable r3) {
            super(r1);
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.run();
        }

        @Override // kotlinx.coroutines.y0.c
        @NotNull
        public String toString() {
            return super.toString() + this.c;
        }
    }

    @SourceDebugExtension
    public static abstract class c implements Runnable, Comparable<c>, t0, kotlinx.coroutines.internal.j0 {

        @Nullable
        private volatile Object _heap;

        @JvmField
        public long a;
        private int b;

        public c(long r1) {
            this.a = r1;
            this.b = -1;
        }

        @Override // kotlinx.coroutines.internal.j0
        public void a(@Nullable kotlinx.coroutines.internal.i0<?> r3) {
            if (this._heap == b1.b()) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L10;
            this._heap = r3;
            return;
        L10:
            throw new IllegalArgumentException("Failed requirement.".toString());
        L5:
            r0 = false;
            goto L6
        }

        @Override // kotlinx.coroutines.internal.j0
        @Nullable
        public kotlinx.coroutines.internal.i0<?> c() {
            Object r0 = this._heap;
            if ((r0 instanceof kotlinx.coroutines.internal.i0) == true) goto L7;
            return null;
        L7:
            return (kotlinx.coroutines.internal.i0) r0;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(c r1) {
            return d(r1);
        }

        public int d(@NotNull c r5) {
            long r0 = this.a - r5.a;
            if (r0 <= 0) goto L5;
            return 1;
        L5:
            if (r0 >= 0) goto L7;
            return -1;
        L7:
            return 0;
        }

        @Override // kotlinx.coroutines.t0
        public final void dispose() {
            monitor-enter(this);
            Object r0 = this._heap;     // Catch: Throwable -> L16
            if (r0 != b1.b()) goto L8;
            monitor-exit(this);
            return;
        L8:
            if ((r0 instanceof d) == false) goto L10;
            d r1 = (d) r0;     // Catch: Throwable -> L16
        L11:
            if (r1 == null) goto L13;
            r1.g(this);     // Catch: Throwable -> L16
        L13:
            this._heap = b1.b();     // Catch: Throwable -> L16
            Unit r2 = Unit.a;     // Catch: Throwable -> L16
            monitor-exit(this);
            return;
        L10:
            r1 = null;
        L16:
            th = move-exception;
            throw th;
        }

        public final int e(long r8, @NotNull d r10, @NotNull y0 r11) {
            monitor-enter(this);
        L34:
            th = move-exception;
            throw th;
        L4:
            if (this._heap != b1.b()) goto L8;
            int r9 = 2;
        L6:
            monitor-exit(this);
            return r9;
        L8:
            monitor-enter(r10);     // Catch: Throwable -> L34
            c r0 = r10.b();     // Catch: Throwable -> L31
            if (y0.u0(r11) == false) goto L16;
            monitor-exit(r10);     // Catch: Throwable -> L34
            monitor-exit(this);
            return 1;
        L16:
            if (r0 != null) goto L18;
        L17:
            r10.c = r8;     // Catch: Throwable -> L31
        L25:
            long r12 = this.a;     // Catch: Throwable -> L31
            long r3 = r10.c;     // Catch: Throwable -> L31
            if ((r12 - r3) >= 0) goto L28;
            this.a = r3;     // Catch: Throwable -> L31
        L28:
            r10.a(this);     // Catch: Throwable -> L31
            monitor-exit(r10);     // Catch: Throwable -> L34
            r9 = 0;
            goto L6
        L18:
            long r4 = r0.a;     // Catch: Throwable -> L31
            if ((r4 - r8) >= 0) goto L23;
            r8 = r4;
        L23:
            if ((r8 - r10.c) <= 0) goto L25;
        L31:
            th = move-exception;
            throw th;     // Catch: Throwable -> L34
        }

        public final boolean f(long r4) {
            if ((r4 - this.a) < 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // kotlinx.coroutines.internal.j0
        public int getIndex() {
            return this.b;
        }

        @Override // kotlinx.coroutines.internal.j0
        public void setIndex(int r1) {
            this.b = r1;
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.a + ']';
        }
    }

    public static final class d extends kotlinx.coroutines.internal.i0<c> {

        @JvmField
        public long c;

        public d(long r1) {
            this.c = r1;
        }
    }

    static {
        g = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_queue");
        h = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_delayed");
        i = AtomicIntegerFieldUpdater.newUpdater(y0.class, "_isCompleted");
    }

    public y0() {
    }

    private final void A0() {
        kotlinx.coroutines.c.a();
        long r0 = System.nanoTime();
    L3:
        d r2 = (d) h.get(this);
        if (r2 == null) goto L9;
        c r3 = r2.i();
        if (r3 == null) goto L12;
        s0(r0, r3);
        goto L3
    L12:
        return;
    }

    private final int D0(long r4, c r6) {
        if (R() == false) goto L6;
        return 1;
    L6:
        AtomicReferenceFieldUpdater r0 = h;
        d r1 = (d) r0.get(this);
        if (r1 != null) goto L10;
        androidx.concurrent.futures.a.a(r0, this, null, new d(r4));
        Object r2 = r0.get(this);
        Intrinsics.e(r2);
        r1 = (d) r2;
    L10:
        return r6.e(r4, r1, this);
    }

    private final void F0(boolean r2) {
        i.set(this, r2 ? 1 : 0);
    }

    private final boolean G0(c r2) {
        d r0 = (d) h.get(this);
        if (r0 == null) goto L5;
        c r1 = r0.e();
    L6:
        if (r1 != r2) goto L8;
        return true;
    L8:
        return false;
    L5:
        r1 = null;
        goto L6
    }

    private final boolean R() {
        if (i.get(this) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static final /* synthetic */ boolean u0(y0 r0) {
        return r0.R();
    }

    private final void v0() {
        AtomicReferenceFieldUpdater r0 = g;
    L3:
        Object r1 = r0.get(this);
        if (r1 == null) goto L6;
        if ((r1 instanceof kotlinx.coroutines.internal.r) == true) goto L10;
        if (r1 == b1.a()) goto L14;
        kotlinx.coroutines.internal.r r2 = new kotlinx.coroutines.internal.r(8, true);
        Intrinsics.f(r1, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
        r2.a((Runnable) r1);
        if (androidx.concurrent.futures.a.a(g, this, r1, r2) == false) goto L3;
        return;
    L14:
        return;
    L10:
        ((kotlinx.coroutines.internal.r) r1).d();
        return;
    L6:
        if (androidx.concurrent.futures.a.a(g, this, null, b1.a()) == false) goto L3;
    }

    private final Runnable w0() {
        AtomicReferenceFieldUpdater r0 = g;
    L3:
        Object r1 = r0.get(this);
        if (r1 == null) goto L5;
        if ((r1 instanceof kotlinx.coroutines.internal.r) == true) goto L8;
        if (r1 == b1.a()) goto L15;
        if (androidx.concurrent.futures.a.a(g, this, r1, null) == false) goto L3;
        Intrinsics.f(r1, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
        return (Runnable) r1;
    L15:
        return null;
    L8:
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
        kotlinx.coroutines.internal.r r2 = (kotlinx.coroutines.internal.r) r1;
        Object r3 = r2.j();
        if (r3 != kotlinx.coroutines.internal.r.h) goto L11;
        androidx.concurrent.futures.a.a(g, this, r1, r2.i());
        goto L3
    L11:
        return (Runnable) r3;
    L5:
        return null;
    }

    private final boolean y0(Runnable r7) {
        AtomicReferenceFieldUpdater r0 = g;
    L3:
        Object r1 = r0.get(this);
        if (R() == true) goto L5;
        if (r1 == null) goto L9;
        if ((r1 instanceof kotlinx.coroutines.internal.r) == true) goto L13;
        if (r1 == b1.a()) goto L24;
        kotlinx.coroutines.internal.r r3 = new kotlinx.coroutines.internal.r(8, true);
        Intrinsics.f(r1, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
        r3.a((Runnable) r1);
        r3.a(r7);
        if (androidx.concurrent.futures.a.a(g, this, r1, r3) == false) goto L3;
        return true;
    L24:
        return false;
    L13:
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
        kotlinx.coroutines.internal.r r4 = (kotlinx.coroutines.internal.r) r1;
        int r5 = r4.a(r7);
        if (r5 == 0) goto L21;
        if (r5 != 1) goto L17;
        androidx.concurrent.futures.a.a(g, this, r1, r4.i());
        goto L3
    L17:
        if (r5 != 2) goto L3;
        return false;
    L21:
        return true;
    L9:
        if (androidx.concurrent.futures.a.a(g, this, null, r7) == false) goto L3;
        return true;
    L5:
        return false;
    }

    protected final void B0() {
        g.set(this, null);
        h.set(this, null);
    }

    public final void C0(long r3, @NotNull c r5) {
        int r0 = D0(r3, r5);
        if (r0 == 0) goto L13;
        if (r0 != 1) goto L7;
        s0(r3, r5);
        return;
    L7:
        if (r0 != 2) goto L10;
        return;
    L10:
        throw new IllegalStateException("unexpected result".toString());
    L13:
        if (G0(r5) == false) goto L17;
        t0();
        return;
    }

    @NotNull
    protected final t0 E0(long r4, @NotNull Runnable r6) {
        long r5 = b1.d(r4);
        if (r5 >= 4611686018427387903L) goto L6;
        kotlinx.coroutines.c.a();
        long r0 = System.nanoTime();
        b r2 = new b(r5 + r0, r6);
        C0(r0, r2);
        return r2;
    L6:
        return x1.a;
    }

    @NotNull
    public t0 O(long r1, @NotNull Runnable r3, @NotNull CoroutineContext r4) {
        return n0.a.a(this, r1, r3, r4);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void b0(@NotNull CoroutineContext r1, @NotNull Runnable r2) {
        x0(r2);
    }

    @Override // kotlinx.coroutines.x0
    protected long j0() {
        if (super.j0() != 0) goto L5;
        return 0;
    L5:
        Object r0 = g.get(this);
        if (r0 != null) goto L8;
    L16:
        d r1 = (d) h.get(this);
        if (r1 == null) goto L23;
        c r2 = r1.e();
        if (r2 == null) goto L23;
        long r3 = r2.a;
        kotlinx.coroutines.c.a();
        return kotlin.ranges.l.d(r3 - System.nanoTime(), 0);
    L23:
        return Long.MAX_VALUE;
    L8:
        if ((r0 instanceof kotlinx.coroutines.internal.r) == false) goto L13;
        if (((kotlinx.coroutines.internal.r) r0).g() == true) goto L16;
        return 0;
    L13:
        if (r0 != b1.a()) goto L15;
        return Long.MAX_VALUE;
    L15:
        return 0;
    }

    @Override // kotlinx.coroutines.x0
    public long o0() {
        if (p0() == false) goto L5;
        return 0;
    L5:
        d r0 = (d) h.get(this);
        if (r0 != null) goto L8;
    L29:
        Runnable r1 = w0();
        if (r1 == null) goto L34;
        r1.run();
        return 0;
    L34:
        return j0();
    L8:
        if (r0.d() == true) goto L29;
        kotlinx.coroutines.c.a();
        long r3 = System.nanoTime();
    L10:
        monitor-enter(r0);
        c r5 = r0.b();     // Catch: Throwable -> L26
        c r6 = null;
        if (r5 != null) goto L16;
    L14:
        monitor-exit(r0);
        if (r6 != null) goto L10;
    L16:
        c r7 = r5;     // Catch: Throwable -> L26
        if (r7.f(r3) == false) goto L19;
        boolean r8 = y0(r7);     // Catch: Throwable -> L26
    L20:
        if (r8 == false) goto L14;
        r6 = r0.h(0);     // Catch: Throwable -> L26
        goto L14
    L19:
        r8 = false;
    L26:
        th = move-exception;
        throw th;
    }

    @Override // kotlinx.coroutines.x0
    public void shutdown() {
        g2.a.c();
        F0(true);
        v0();
    L4:
        if (o0() <= 0) goto L4;
        A0();
    }

    @Override // kotlinx.coroutines.n0
    public void v(long r4, @NotNull l<? super Unit> r6) {
        long r5 = b1.d(r4);
        if (r5 >= 4611686018427387903L) goto L6;
        kotlinx.coroutines.c.a();
        long r0 = System.nanoTime();
        a r2 = new a(this, r5 + r0, r6);
        C0(r0, r2);
        o.a(r6, r2);
        return;
    }

    public void x0(@NotNull Runnable r2) {
        if (y0(r2) == false) goto L5;
        t0();
        return;
    L5:
        j0.j.x0(r2);
    }

    protected boolean z0() {
        if (n0() == true) goto L5;
        return false;
    L5:
        d r0 = (d) h.get(this);
        if (r0 != null) goto L8;
    L10:
        Object r1 = g.get(this);
        if (r1 != null) goto L14;
    L12:
        return true;
    L14:
        if ((r1 instanceof kotlinx.coroutines.internal.r) == false) goto L17;
        return ((kotlinx.coroutines.internal.r) r1).g();
    L17:
        if (r1 == b1.a()) goto L12;
        return false;
    L8:
        if (r0.d() == true) goto L10;
        return false;
    }
}
