package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @Deprecated
    private static final AtomicIntegerFieldUpdater<a> c = null;

    @NotNull
    private static final C2796a d = null;
    private volatile int a;

    @NotNull
    private final f b;

    /* JADX INFO: renamed from: kotlinx.atomicfu.a$a, reason: collision with other inner class name */
    @Metadata
    private static final class C2796a {
        private C2796a() {
        }

        public /* synthetic */ C2796a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C2796a(null);
        c = AtomicIntegerFieldUpdater.newUpdater(a.class, "a");
    }

    public a(boolean r2, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "trace");
        this.b = r3;
        this.a = r2 ? 1 : 0;
    }

    public final boolean a(boolean r5, boolean r6) {
        boolean r0 = c.compareAndSet(this, r5 ? 1 : 0, r6 ? 1 : 0);
        if (r0 == false) goto L7;
        f r1 = this.b;
        if (r1 == f.a.a) goto L7;
        r1.a("CAS(" + r5 + ", " + r6 + ')');
    L7:
        return r0;
    }

    public final boolean b(boolean r5) {
        int r0 = c.getAndSet(this, r5 ? 1 : 0);
        f r1 = this.b;
        if (r1 == f.a.a) goto L6;
        r1.a("getAndSet(" + r5 + "):" + r0);
    L6:
        if (r0 == 1) goto L10;
        return false;
    L10:
        return true;
    }

    public final boolean c() {
        if (this.a == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void d(boolean r4) {
        this.a = r4 ? 1 : 0;
        f r0 = this.b;
        if (r0 == f.a.a) goto L6;
        r0.a("set(" + r4 + ')');
        return;
    }

    @NotNull
    public String toString() {
        return String.valueOf(c());
    }
}
