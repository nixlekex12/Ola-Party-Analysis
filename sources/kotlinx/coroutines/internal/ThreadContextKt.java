package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ThreadContextKt {

    @JvmField
    @NotNull
    public static final d0 a = null;

    @NotNull
    private static final Function2<Object, CoroutineContext.Element, Object> b = null;

    @NotNull
    private static final Function2<f2<?>, CoroutineContext.Element, f2<?>> c = null;

    @NotNull
    private static final Function2<k0, CoroutineContext.Element, k0> d = null;

    static {
        a = new d0("NO_THREAD_ELEMENTS");
        b = ThreadContextKt$countAll$1.INSTANCE;
        c = ThreadContextKt$findOne$1.INSTANCE;
        d = ThreadContextKt$updateState$1.INSTANCE;
    }

    public static final void a(@NotNull CoroutineContext r2, @Nullable Object r3) {
        if (r3 != a) goto L6;
        return;
    L6:
        if ((r3 instanceof k0) == false) goto L8;
        ((k0) r3).b(r2);
        return;
    L8:
        Object r0 = r2.fold(null, c);
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((f2) r0).m(r2, r3);
    }

    @NotNull
    public static final Object b(@NotNull CoroutineContext r2) {
        Object r3 = r2.fold(0, b);
        Intrinsics.e(r3);
        return r3;
    }

    @Nullable
    public static final Object c(@NotNull CoroutineContext r1, @Nullable Object r2) {
        if (r2 != null) goto L5;
        r2 = b(r1);
    L5:
        if (r2 != 0) goto L8;
        return a;
    L8:
        if ((r2 instanceof Integer) == true) goto L13;
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((f2) r2).a0(r1);
    L13:
        return r1.fold(new k0(r1, ((Number) r2).intValue()), d);
    }
}
