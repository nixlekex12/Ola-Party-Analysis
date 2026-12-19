package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h0 {
    @NotNull
    public static final g0 a(@NotNull CoroutineContext r3) {
        if (r3.get(l1.d8) != null) goto L7;
        r3 = r3.plus(o1.b(null, 1, null));
    L7:
        return new kotlinx.coroutines.internal.e(r3);
    }

    @NotNull
    public static final g0 b() {
        return new kotlinx.coroutines.internal.e(e2.b(null, 1, null).plus(s0.c()));
    }

    public static final void c(@NotNull g0 r0, @NotNull String r1, @Nullable Throwable r2) {
        d(r0, c1.a(r1, r2));
    }

    public static final void d(@NotNull g0 r2, @Nullable CancellationException r3) {
        l1 r0 = (l1) r2.F().get(l1.d8);
        if (r0 == null) goto L7;
        r0.b(r3);
        return;
    L7:
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + r2).toString());
    }

    public static /* synthetic */ void e(g0 r0, String r1, Throwable r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        c(r0, r1, r2);
    }

    public static /* synthetic */ void f(g0 r0, CancellationException r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        d(r0, r1);
    }

    @Nullable
    public static final <R> Object g(@NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super R>, ? extends Object> r2, @NotNull kotlin.coroutines.c<? super R> r3) {
        kotlinx.coroutines.internal.z r0 = new kotlinx.coroutines.internal.z(r3.getContext(), r3);
        Object r4 = kotlinx.coroutines.intrinsics.b.c(r0, r0, r2);
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r3);
    L5:
        return r4;
    }

    public static final boolean h(@NotNull g0 r1) {
        l1 r2 = (l1) r1.F().get(l1.d8);
        if (r2 != null) goto L7;
        return true;
    L7:
        return r2.a();
    }
}
