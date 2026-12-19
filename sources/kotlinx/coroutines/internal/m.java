package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class m extends CoroutineDispatcher implements n0 {

    @NotNull
    private static final AtomicIntegerFieldUpdater i = null;

    @NotNull
    private final CoroutineDispatcher c;
    private final int d;
    private final /* synthetic */ n0 f;

    @NotNull
    private final q<Runnable> g;

    @NotNull
    private final Object h;

    @Volatile
    private volatile int runningWorkers;

    private final class a implements Runnable {

        @NotNull
        private Runnable a;
        final /* synthetic */ m b;

        public a(@NotNull m r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = 0;
        L16:
            this.a.run();     // Catch: Throwable -> L5
        L7:
            Runnable r1 = m.g0(this.b);
            if (r1 == null) goto L9;
            this.a = r1;
            r0 = r0 + 1;
            if (r0 < 16) goto L16;
            if (m.f0(this.b).d0(this.b) == false) goto L16;
            m.f0(this.b).b0(this.b, this);
            return;
        L9:
            return;
        L5:
            th = move-exception;
            kotlinx.coroutines.d0.a(EmptyCoroutineContext.INSTANCE, th);
            goto L7
        }
    }

    static {
        i = AtomicIntegerFieldUpdater.newUpdater(m.class, "runningWorkers");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(@NotNull CoroutineDispatcher r1, int r2) {
        this.c = r1;
        this.d = r2;
        if ((r1 instanceof n0) == false) goto L5;
        n0 r3 = (n0) r1;
    L6:
        if (r3 != null) goto L8;
        r3 = kotlinx.coroutines.k0.a();
    L8:
        this.f = r3;
        this.g = new q(false);
        this.h = new Object();
        return;
    L5:
        r3 = null;
        goto L6
    }

    public static final /* synthetic */ CoroutineDispatcher f0(m r0) {
        return r0.c;
    }

    public static final /* synthetic */ Runnable g0(m r0) {
        return r0.h0();
    }

    private final Runnable h0() {
    L2:
        Runnable r0 = this.g.d();
        if (r0 != null) goto L17;
        Object r1 = this.h;
        monitor-enter(r1);
        AtomicIntegerFieldUpdater r2 = i;     // Catch: Throwable -> L14
        r2.decrementAndGet(this);     // Catch: Throwable -> L14
        if (this.g.c() == 0) goto L9;
        r2.incrementAndGet(this);     // Catch: Throwable -> L14
        monitor-exit(r1);
        goto L2
    L9:
        monitor-exit(r1);
        return null;
    L14:
        th = move-exception;
        throw th;
    L17:
        return r0;
    }

    private final boolean i0() {
        Object r0 = this.h;
        monitor-enter(r0);
        AtomicIntegerFieldUpdater r1 = i;     // Catch: Throwable -> L11
        if (r1.get(this) < this.d) goto L9;
        boolean r2 = false;
    L7:
        monitor-exit(r0);
        return r2;
    L9:
        r1.incrementAndGet(this);     // Catch: Throwable -> L11
        r2 = true;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // kotlinx.coroutines.n0
    @NotNull
    public t0 O(long r2, @NotNull Runnable r4, @NotNull CoroutineContext r5) {
        return this.f.O(r2, r4, r5);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void b0(@NotNull CoroutineContext r1, @NotNull Runnable r2) {
        this.g.a(r2);
        if (i.get(this) < this.d) goto L5;
        return;
    L5:
        if (i0() == false) goto L12;
        Runnable r3 = h0();
        if (r3 == null) goto L13;
        a r4 = new a(this, r3);
        this.c.b0(this, r4);
        return;
    L13:
        return;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InternalCoroutinesApi
    public void c0(@NotNull CoroutineContext r1, @NotNull Runnable r2) {
        this.g.a(r2);
        if (i.get(this) < this.d) goto L5;
        return;
    L5:
        if (i0() == false) goto L12;
        Runnable r3 = h0();
        if (r3 == null) goto L13;
        a r4 = new a(this, r3);
        this.c.c0(this, r4);
        return;
    L13:
        return;
    }

    @Override // kotlinx.coroutines.n0
    public void v(long r2, @NotNull kotlinx.coroutines.l<? super Unit> r4) {
        this.f.v(r2, r4);
    }
}
