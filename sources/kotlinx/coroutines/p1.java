package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class p1 {
    @NotNull
    public static final v a(@Nullable l1 r1) {
        return new n1(r1);
    }

    public static /* synthetic */ v b(l1 r0, int r1, Object r2) {
        if ((r1 & 1) == 0) goto L6;
        r0 = null;
    L6:
        return o1.a(r0);
    }

    public static final void c(@NotNull CoroutineContext r1, @Nullable CancellationException r2) {
        l1 r3 = (l1) r1.get(l1.d8);
        if (r3 == null) goto L6;
        r3.b(r2);
        return;
    }

    public static /* synthetic */ void d(CoroutineContext r0, CancellationException r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        o1.c(r0, r1);
    }

    @NotNull
    public static final t0 e(@NotNull l1 r1, @NotNull t0 r2) {
        return r1.j(new v0(r2));
    }

    public static final void f(@NotNull CoroutineContext r1) {
        l1 r2 = (l1) r1.get(l1.d8);
        if (r2 == null) goto L6;
        o1.g(r2);
        return;
    }

    public static final void g(@NotNull l1 r1) {
        if (r1.a() == false) goto L6;
        return;
    L6:
        throw r1.K();
    }

    @NotNull
    public static final l1 h(@NotNull CoroutineContext r3) {
        l1 r0 = (l1) r3.get(l1.d8);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + r3).toString());
    }

    public static final boolean i(@NotNull CoroutineContext r1) {
        l1 r2 = (l1) r1.get(l1.d8);
        if (r2 != null) goto L7;
        return true;
    L7:
        return r2.a();
    }
}
