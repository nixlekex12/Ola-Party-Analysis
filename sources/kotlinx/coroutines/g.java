package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g {
    @NotNull
    public static final <T> l0<T> a(@NotNull g0 r0, @NotNull CoroutineContext r1, @NotNull CoroutineStart r2, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r3) {
        return i.a(r0, r1, r2, r3);
    }

    public static /* synthetic */ l0 b(g0 r0, CoroutineContext r1, CoroutineStart r2, Function2 r3, int r4, Object r5) {
        return i.b(r0, r1, r2, r3, r4, r5);
    }

    @NotNull
    public static final l1 c(@NotNull g0 r0, @NotNull CoroutineContext r1, @NotNull CoroutineStart r2, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r3) {
        return i.c(r0, r1, r2, r3);
    }

    public static /* synthetic */ l1 d(g0 r0, CoroutineContext r1, CoroutineStart r2, Function2 r3, int r4, Object r5) {
        return i.d(r0, r1, r2, r3, r4, r5);
    }

    public static final <T> T e(@NotNull CoroutineContext r0, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r1) throws InterruptedException {
        return (T) h.a(r0, r1);
    }

    public static /* synthetic */ Object f(CoroutineContext r0, Function2 r1, int r2, Object r3) throws InterruptedException {
        return h.b(r0, r1, r2, r3);
    }

    @Nullable
    public static final <T> Object g(@NotNull CoroutineContext r0, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r1, @NotNull kotlin.coroutines.c<? super T> r2) {
        return i.e(r0, r1, r2);
    }
}
