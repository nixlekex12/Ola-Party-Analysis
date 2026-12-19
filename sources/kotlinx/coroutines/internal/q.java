package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class q<E> {

    @NotNull
    private static final AtomicReferenceFieldUpdater a = null;

    @Volatile
    @Nullable
    private volatile Object _cur;

    static {
        a = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_cur");
    }

    public q(boolean r3) {
        this._cur = new r(8, r3);
    }

    public final boolean a(@NotNull E r5) {
        AtomicReferenceFieldUpdater r0 = a;
    L3:
        r r1 = (r) r0.get(this);
        int r2 = r1.a(r5);
        if (r2 == 0) goto L12;
        if (r2 != 1) goto L7;
        androidx.concurrent.futures.a.a(a, this, r1, r1.i());
        goto L3
    L7:
        if (r2 != 2) goto L3;
        return false;
    L12:
        return true;
    }

    public final void b() {
        AtomicReferenceFieldUpdater r0 = a;
    L3:
        r r1 = (r) r0.get(this);
        if (r1.d() == true) goto L5;
        androidx.concurrent.futures.a.a(a, this, r1, r1.i());
        goto L3
    }

    public final int c() {
        return ((r) a.get(this)).f();
    }

    @Nullable
    public final E d() {
        AtomicReferenceFieldUpdater r0 = a;
    L3:
        r r1 = (r) r0.get(this);
        E r2 = (E) r1.j();
        if (r2 != r.h) goto L5;
        androidx.concurrent.futures.a.a(a, this, r1, r1.i());
        goto L3
    L5:
        return r2;
    }
}
