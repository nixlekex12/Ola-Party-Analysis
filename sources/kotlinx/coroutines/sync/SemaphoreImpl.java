package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.h;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.m;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o;
import kotlinx.coroutines.selects.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class SemaphoreImpl implements b {

    @NotNull
    private static final AtomicReferenceFieldUpdater c = null;

    @NotNull
    private static final AtomicLongFieldUpdater d = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater e = null;

    @NotNull
    private static final AtomicLongFieldUpdater f = null;

    @NotNull
    private static final AtomicIntegerFieldUpdater g = null;

    @Volatile
    private volatile int _availablePermits;
    private final int a;

    @NotNull
    private final Function1<Throwable, Unit> b;

    @Volatile
    private volatile long deqIdx;

    @Volatile
    private volatile long enqIdx;

    @Volatile
    @Nullable
    private volatile Object head;

    @Volatile
    @Nullable
    private volatile Object tail;

    static {
        c = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head");
        d = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");
        e = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");
        f = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");
        g = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");
    }

    public SemaphoreImpl(int r6, int r7) {
        this.a = r6;
        boolean r0 = true;
        if (r6 <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L17;
        if (r7 < 0) goto L10;
        if (r7 > r6) goto L10;
    L11:
        if (r0 == false) goto L15;
        c r1 = new c(0, null, 2);
        this.head = r1;
        this.tail = r1;
        this._availablePermits = r6 - r7;
        this.b = new SemaphoreImpl$onCancellationRelease$1(this);
        return;
    L15:
        throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + r6).toString());
    L10:
        r0 = false;
        goto L11
    L17:
        throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + r6).toString());
    L5:
        r2 = false;
        goto L6
    }

    public static final /* synthetic */ boolean d(SemaphoreImpl r0, m2 r1) {
        return r0.h(r1);
    }

    static /* synthetic */ Object f(SemaphoreImpl r1, kotlin.coroutines.c<? super Unit> r2) {
        if (r1.j() > 0) goto L5;
        Object r3 = r1.g(r2);
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L10;
        return r3;
    L10:
        return Unit.a;
    L5:
        return Unit.a;
    }

    private final Object g(kotlin.coroutines.c<? super Unit> r3) {
        m r0 = o.b(kotlin.coroutines.intrinsics.a.c(r3));
    L14:
        th = move-exception;
        r0.L();
        throw th;
    L4:
        if (d(this, r0) == true) goto L6;
        e(r0);     // Catch: Throwable -> L14
    L6:
        Object r1 = r0.v();
        if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L10;
        e.c(r3);
    L10:
        if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L13;
        return r1;
    L13:
        return Unit.a;
    }

    private final boolean h(m2 r18) {
        AtomicReferenceFieldUpdater r2 = e;
        c r3 = (c) r2.get(this);
        long r4 = f.getAndIncrement(this);
        SemaphoreImpl$addAcquireToQueue$createNewSegment$1 r6 = SemaphoreImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        long r7 = r4 / ((long) SemaphoreKt.f());
    L3:
        Object r9 = kotlinx.coroutines.internal.c.c(r3, r7, r6);
        if (b0.c(r9) == true) goto L22;
        a0 r10 = b0.b(r9);
    L6:
        a0 r13 = (a0) r2.get(this);
        if (r13.c >= r10.c) goto L8;
        if (r10.q() == false) goto L11;
        if (androidx.concurrent.futures.a.a(r2, this, r13, r10) == true) goto L15;
        if (r10.m() == false) goto L6;
        r10.k();
        goto L6
    L15:
        if (r13.m() == false) goto L8;
        r13.k();
        goto L8
    L11:
        boolean r11 = false;
    L17:
        if (r11 == false) goto L3;
    L8:
        r11 = true;
    L22:
        c r5 = (c) b0.b(r9);
        int r8 = (int) (r4 % ((long) SemaphoreKt.f()));
        if (h.a(r5.r(), r8, null, r18) == false) goto L27;
        r18.b(r5, r8);
        return true;
    L27:
        if (h.a(r5.r(), r8, SemaphoreKt.e(), SemaphoreKt.g()) == true) goto L29;
        return false;
    L29:
        if ((r18 instanceof l) == false) goto L33;
        Intrinsics.f(r18, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        ((l) r18).o(Unit.a, this.b);
        return true;
    L33:
        if ((r18 instanceof k) == false) goto L37;
        ((k) r18).c(Unit.a);
        return true;
    L37:
        throw new IllegalStateException(("unexpected: " + r18).toString());
    }

    private final void i() {
    L2:
        AtomicIntegerFieldUpdater r0 = g;
        int r1 = r0.get(this);
        int r2 = this.a;
        if (r1 <= r2) goto L6;
        if (r0.compareAndSet(this, r1, r2) == false) goto L2;
        return;
    }

    private final int j() {
    L2:
        int r0 = g.getAndDecrement(this);
        if (r0 > this.a) goto L2;
        return r0;
    }

    private final boolean n(Object r4) {
        if ((r4 instanceof l) == false) goto L9;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        l r5 = (l) r4;
        Object r0 = r5.A(Unit.a, null, this.b);
        if (r0 == null) goto L7;
        r5.x(r0);
        return true;
    L7:
        return false;
    L9:
        if ((r4 instanceof k) == false) goto L13;
        return ((k) r4).e(this, Unit.a);
    L13:
        throw new IllegalStateException(("unexpected: " + r4).toString());
    }

    private final boolean o() {
        AtomicReferenceFieldUpdater r1 = c;
        c r2 = (c) r1.get(this);
        long r3 = d.getAndIncrement(this);
        long r5 = r3 / ((long) SemaphoreKt.f());
        SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 r7 = SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
    L3:
        Object r8 = kotlinx.coroutines.internal.c.c(r2, r5, r7);
        if (b0.c(r8) == true) goto L22;
        a0 r9 = b0.b(r8);
    L6:
        a0 r12 = (a0) r1.get(this);
        if (r12.c >= r9.c) goto L8;
        if (r9.q() == false) goto L11;
        if (androidx.concurrent.futures.a.a(r1, this, r12, r9) == true) goto L15;
        if (r9.m() == false) goto L6;
        r9.k();
        goto L6
    L15:
        if (r12.m() == false) goto L8;
        r12.k();
        goto L8
    L11:
        boolean r10 = false;
    L17:
        if (r10 == false) goto L3;
    L8:
        r10 = true;
    L22:
        c r4 = (c) b0.b(r8);
        r4.b();
        if (r4.c <= r5) goto L26;
        return false;
    L26:
        int r6 = (int) (r3 % ((long) SemaphoreKt.f()));
        Object r11 = r4.r().getAndSet(r6, SemaphoreKt.e());
        if (r11 != null) goto L38;
        int r13 = SemaphoreKt.d();
        int r14 = 0;
    L29:
        if (r14 >= r13) goto L36;
        if (r4.r().get(r6) == SemaphoreKt.g()) goto L32;
        r14 = r14 + 1;
        goto L29
    L32:
        return true;
    L36:
        return !h.a(r4.r(), r6, SemaphoreKt.e(), SemaphoreKt.b());
    L38:
        if (r11 != SemaphoreKt.c()) goto L42;
        return false;
    L42:
        return n(r11);
    }

    @Override // kotlinx.coroutines.sync.b
    @Nullable
    public Object a(@NotNull kotlin.coroutines.c<? super Unit> r1) {
        return f(this, r1);
    }

    protected final void e(@NotNull l<? super Unit> r3) {
    L3:
        if (j() > 0) goto L4;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
        if (h((m2) r3) == false) goto L3;
        return;
    L4:
        r3.o(Unit.a, this.b);
    }

    public int k() {
        return Math.max(g.get(this), 0);
    }

    protected final void l(@NotNull k<?> r1, @Nullable Object r2) {
    L3:
        if (j() > 0) goto L4;
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
        if (h((m2) r1) == false) goto L3;
        return;
    L4:
        r1.c(Unit.a);
    }

    public boolean m() {
    L2:
        AtomicIntegerFieldUpdater r0 = g;
        int r1 = r0.get(this);
        if (r1 > this.a) goto L4;
        if (r1 <= 0) goto L6;
        if (r0.compareAndSet(this, r1, r1 - 1) == false) goto L2;
        return true;
    L6:
        return false;
    L4:
        i();
        goto L2
    }

    @Override // kotlinx.coroutines.sync.b
    public void release() {
    L2:
        int r0 = g.getAndIncrement(this);
        if (r0 >= this.a) goto L9;
        if (r0 >= 0) goto L5;
        if (o() == false) goto L2;
        return;
    L5:
        return;
    L9:
        i();
        throw new IllegalStateException(("The number of released permits cannot be greater than " + this.a).toString());
    }
}
