package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @Deprecated
    private static final AtomicLongFieldUpdater<d> c = null;

    @NotNull
    private static final a d = null;
    private volatile long a;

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
        c = AtomicLongFieldUpdater.newUpdater(d.class, "a");
    }

    public d(long r2, @NotNull f r4) {
        Intrinsics.checkNotNullParameter(r4, "trace");
        this.b = r4;
        this.a = r2;
    }

    public final boolean a(long r7, long r9) {
        boolean r0 = c.compareAndSet(this, r7, r9);
        if (r0 == false) goto L7;
        f r1 = this.b;
        if (r1 == f.a.a) goto L7;
        r1.a("CAS(" + r7 + ", " + r9 + ')');
    L7:
        return r0;
    }

    public final long b() {
        return this.a;
    }

    public final long c() {
        long r0 = c.incrementAndGet(this);
        f r2 = this.b;
        if (r2 == f.a.a) goto L5;
        r2.a("incAndGet():" + r0);
    L5:
        return r0;
    }

    public final void d(long r4) {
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
