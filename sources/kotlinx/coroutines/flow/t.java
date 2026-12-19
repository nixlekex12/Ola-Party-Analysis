package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class t {
    @Nullable
    public static final Object a(@NotNull d<?> r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        Object r3 = r1.a(kotlinx.coroutines.flow.internal.m.a, r2);
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r3;
    L6:
        return Unit.a;
    }

    @Nullable
    public static final <T> Object b(@NotNull d<? extends T> r2, @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r3, @NotNull kotlin.coroutines.c<? super Unit> r4) {
        Object r5 = f.d(f.b(f.v(r2, r3), 0, null, 2, null), r4);
        if (r5 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r5;
    L6:
        return Unit.a;
    }

    @Nullable
    public static final <T> Object c(@NotNull e<? super T> r0, @NotNull d<? extends T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        f.k(r0);
        Object r3 = r1.a(r0, r2);
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r3;
    L6:
        return Unit.a;
    }
}
