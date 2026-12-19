package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @Deprecated
    private static final AtomicIntegerFieldUpdater<c> c = null;

    @NotNull
    private static final a d = null;
    private volatile int a;

    @NotNull
    private final f b;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
        c = AtomicIntegerFieldUpdater.newUpdater(c.class, "a");
    }

    public c(int r2, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "trace");
        this.b = r3;
        this.a = r2;
    }

    public final boolean a(int r5, int r6) {
        boolean r0 = c.compareAndSet(this, r5, r6);
        if (r0 == false) goto L7;
        f r1 = this.b;
        if (r1 == f.a.a) goto L7;
        r1.a("CAS(" + r5 + ", " + r6 + ')');
    L7:
        return r0;
    }

    public final int b() {
        int r0 = c.decrementAndGet(this);
        f r1 = this.b;
        if (r1 == f.a.a) goto L5;
        r1.a("decAndGet():" + r0);
    L5:
        return r0;
    }

    public final int c() {
        int r0 = c.getAndIncrement(this);
        f r1 = this.b;
        if (r1 == f.a.a) goto L5;
        r1.a("getAndInc():" + r0);
    L5:
        return r0;
    }

    public final int d(int r5) {
        int r0 = c.getAndSet(this, r5);
        f r1 = this.b;
        if (r1 == f.a.a) goto L5;
        r1.a("getAndSet(" + r5 + "):" + r0);
    L5:
        return r0;
    }

    public final int e() {
        return this.a;
    }

    public final int f() {
        int r0 = c.incrementAndGet(this);
        f r1 = this.b;
        if (r1 == f.a.a) goto L5;
        r1.a("incAndGet():" + r0);
    L5:
        return r0;
    }

    public final void g(int r4) {
        this.a = r4;
        f r0 = this.b;
        if (r0 == f.a.a) goto L6;
        r0.a("set(" + r4 + ')');
        return;
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.a);
    }
}
