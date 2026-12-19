package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class m {

    @NotNull
    private static final AtomicReferenceFieldUpdater b = null;

    @NotNull
    private static final AtomicIntegerFieldUpdater c = null;

    @NotNull
    private static final AtomicIntegerFieldUpdater d = null;

    @NotNull
    private static final AtomicIntegerFieldUpdater e = null;

    @NotNull
    private final AtomicReferenceArray<g> a;

    @Volatile
    private volatile int blockingTasksInBuffer;

    @Volatile
    private volatile int consumerIndex;

    @Volatile
    @Nullable
    private volatile Object lastScheduledTask;

    @Volatile
    private volatile int producerIndex;

    static {
        b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "lastScheduledTask");
        c = AtomicIntegerFieldUpdater.newUpdater(m.class, "producerIndex");
        d = AtomicIntegerFieldUpdater.newUpdater(m.class, "consumerIndex");
        e = AtomicIntegerFieldUpdater.newUpdater(m.class, "blockingTasksInBuffer");
    }

    public m() {
        this.a = new AtomicReferenceArray(TJ.FLAG_FORCESSE3);
    }

    private final g b(g r4) {
        if (d() != 127) goto L5;
        return r4;
    L5:
        boolean r2 = true;
        if (r4.b.b() == 1) goto L9;
        r2 = false;
    L9:
        if (r2 == false) goto L11;
        e.incrementAndGet(this);
    L11:
        int r0 = c.get(this) & 127;
    L13:
        if (this.a.get(r0) == null) goto L15;
        Thread.yield();
        goto L13
    L15:
        this.a.lazySet(r0, r4);
        c.incrementAndGet(this);
        return null;
    }

    private final void c(g r2) {
        if (r2 == null) goto L10;
        boolean r0 = true;
        if (r2.b.b() == 1) goto L7;
        r0 = false;
    L7:
        if (r0 == false) goto L11;
        e.decrementAndGet(this);
        return;
    L11:
        return;
    }

    private final int d() {
        return c.get(this) - d.get(this);
    }

    private final g i() {
    L2:
        AtomicIntegerFieldUpdater r0 = d;
        int r1 = r0.get(this);
        if ((r1 - c.get(this)) == 0) goto L4;
        int r2 = r1 & 127;
        if (r0.compareAndSet(this, r1, r1 + 1) == false) goto L2;
        g r3 = this.a.getAndSet(r2, null);
        if (r3 == null) goto L2;
        c(r3);
        return r3;
    L4:
        return null;
    }

    private final boolean j(c r2) {
        g r0 = i();
        if (r0 != null) goto L6;
        return false;
    L6:
        r2.a(r0);
        return true;
    }

    private final g k(boolean r6) {
    L2:
        AtomicReferenceFieldUpdater r0 = b;
        g r1 = (g) r0.get(this);
        if (r1 == null) goto L13;
        boolean r4 = true;
        if (r1.b.b() == 1) goto L9;
        r4 = false;
    L9:
        if (r4 != r6) goto L13;
        if (androidx.concurrent.futures.a.a(r0, this, r1, null) == false) goto L2;
        return r1;
    L13:
        int r2 = d.get(this);
        int r3 = c.get(this);
    L14:
        if (r2 == r3) goto L22;
        if (r6 == true) goto L17;
    L19:
        r3 = r3 - 1;
        g r5 = m(r3, r6);
        if (r5 == null) goto L14;
        return r5;
    L17:
        if (e.get(this) != 0) goto L19;
        return null;
    L22:
        return null;
    }

    private final g l(int r5) {
        int r0 = d.get(this);
        int r1 = c.get(this);
        boolean r2 = true;
        if (r5 == 1) goto L7;
        r2 = false;
    L7:
        if (r0 == r1) goto L16;
        if (r2 == true) goto L10;
    L12:
        int r6 = r0 + 1;
        g r3 = m(r0, r2);
        if (r3 != null) goto L15;
        r0 = r6;
        goto L7
    L15:
        return r3;
    L10:
        if (e.get(this) != 0) goto L12;
        return null;
    L16:
        return null;
    }

    private final g m(int r5, boolean r6) {
        int r7 = r5 & 127;
        g r0 = this.a.get(r7);
        if (r0 == null) goto L14;
        boolean r3 = true;
        if (r0.b.b() == 1) goto L8;
        r3 = false;
    L8:
        if (r3 != r6) goto L14;
        if (kotlinx.coroutines.channels.h.a(this.a, r7, r0, null) == false) goto L14;
        if (r6 == false) goto L13;
        e.decrementAndGet(this);
    L13:
        return r0;
    L14:
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, kotlinx.coroutines.scheduling.g] */
    private final long o(int r8, Ref$ObjectRef<g> r9) {
    L2:
        AtomicReferenceFieldUpdater r0 = b;
        ?? r1 = (g) r0.get(this);
        if (r1 == 0) goto L4;
        int r5 = 1;
        if (r1.b.b() != 1) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == true) goto L13;
        r5 = 2;
    L13:
        if ((r5 & r8) == 0) goto L14;
        long r2 = k.f.a() - r1.a;
        long r6 = k.b;
        if (r2 < r6) goto L18;
        if (androidx.concurrent.futures.a.a(r0, this, r1, null) == false) goto L2;
        r9.element = r1;
        return -1;
    L18:
        return r6 - r2;
    L14:
        return -2;
    L8:
        r4 = false;
        goto L9
    L4:
        return -2;
    }

    @Nullable
    public final g a(@NotNull g r1, boolean r2) {
        if (r2 == true) goto L4;
        g r3 = (g) b.getAndSet(this, r1);
        if (r3 != null) goto L10;
        return null;
    L10:
        return b(r3);
    L4:
        return b(r1);
    }

    public final int e() {
        if (b.get(this) == null) goto L6;
        return d() + 1;
    L6:
        return d();
    }

    public final void f(@NotNull c r3) {
        g r0 = (g) b.getAndSet(this, null);
        if (r0 == null) goto L6;
        r3.a(r0);
    L6:
        if (j(r3) == true) goto L6;
    }

    @Nullable
    public final g g() {
        g r0 = (g) b.getAndSet(this, null);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return i();
    }

    @Nullable
    public final g h() {
        return k(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long n(int r2, @NotNull Ref$ObjectRef<g> r3) {
        if (r2 != 3) goto L5;
        T r0 = i();
    L6:
        if (r0 == 0) goto L10;
        r3.element = r0;
        return -1;
    L10:
        return o(r2, r3);
    L5:
        r0 = l(r2);
        goto L6
    }
}
