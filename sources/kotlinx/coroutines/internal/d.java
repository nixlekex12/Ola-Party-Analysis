package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public abstract class d<N extends d<N>> {

    @NotNull
    private static final AtomicReferenceFieldUpdater a = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater b = null;

    @Volatile
    @Nullable
    private volatile Object _next;

    @Volatile
    @Nullable
    private volatile Object _prev;

    static {
        a = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_next");
        b = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_prev");
    }

    public d(@Nullable N r1) {
        this._prev = r1;
    }

    public static final /* synthetic */ Object a(d r0) {
        return r0.f();
    }

    private final N c() {
        N r0 = (N) g();
    L3:
        if (r0 == null) goto L7;
        if (r0.h() == false) goto L7;
        r0 = (N) b.get(r0);
    L7:
        return r0;
    }

    private final N d() {
        N r0 = (N) e();
        Intrinsics.e(r0);
    L4:
        if (r0.h() == false) goto L9;
        d r1 = r0.e();
        if (r1 == null) goto L7;
        r0 = (N) r1;
        goto L4
    L7:
        return r0;
    L9:
        return r0;
    }

    private final Object f() {
        return a.get(this);
    }

    public final void b() {
        b.lazySet(this, null);
    }

    @Nullable
    public final N e() {
        Object r0 = a(this);
        if (r0 != c.a()) goto L7;
        return null;
    L7:
        return (N) r0;
    }

    @Nullable
    public final N g() {
        return (N) b.get(this);
    }

    public abstract boolean h();

    public final boolean i() {
        if (e() != null) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean j() {
        return androidx.concurrent.futures.a.a(a, this, null, c.a());
    }

    public final void k() {
        if (i() == false) goto L5;
        return;
    L5:
        d r0 = c();
        d r1 = d();
        AtomicReferenceFieldUpdater r2 = b;
    L6:
        Object r3 = r2.get(r1);
        if (((d) r3) != null) goto L9;
        d r4 = null;
    L11:
        if (androidx.concurrent.futures.a.a(r2, r1, r3, r4) == false) goto L6;
        if (r0 == null) goto L15;
        a.set(r0, r1);
    L15:
        if (r1.h() == false) goto L18;
        if (r1.i() == false) goto L5;
    L18:
        if (r0 == null) goto L21;
        if (r0.h() == true) goto L5;
        return;
    L21:
        return;
    L9:
        r4 = r0;
        goto L11
    }

    public final boolean l(@NotNull N r3) {
        return androidx.concurrent.futures.a.a(a, this, null, r3);
    }
}
