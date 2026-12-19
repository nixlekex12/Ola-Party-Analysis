package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CoroutineContextKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final CoroutineContext a(CoroutineContext r3, CoroutineContext r4, final boolean r5) {
        boolean r0 = c(r3);
        boolean r1 = c(r4);
        if (r0 == true) goto L7;
        if (r1 == true) goto L7;
        return r3.plus(r4);
    L7:
        final Ref$ObjectRef r2 = new Ref$ObjectRef();
        r2.element = r4;
        EmptyCoroutineContext r6 = EmptyCoroutineContext.INSTANCE;
        CoroutineContext r7 = (CoroutineContext) r3.fold(r6, new CoroutineContextKt$foldCopies$folded$1(r2, r5));
        if (r1 == false) goto L11;
        r2.element = ((CoroutineContext) r2.element).fold(r6, CoroutineContextKt$foldCopies$1.INSTANCE);
    L11:
        return r7.plus((CoroutineContext) r2.element);
    }

    @Nullable
    public static final String b(@NotNull CoroutineContext r0) {
        return null;
    }

    private static final boolean c(CoroutineContext r2) {
        return ((Boolean) r2.fold(Boolean.FALSE, CoroutineContextKt$hasCopyableElements$1.INSTANCE)).booleanValue();
    }

    @InternalCoroutinesApi
    @NotNull
    public static final CoroutineContext d(@NotNull CoroutineContext r1, @NotNull CoroutineContext r2) {
        if (c(r2) == true) goto L7;
        return r1.plus(r2);
    L7:
        return a(r1, r2, false);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final CoroutineContext e(@NotNull g0 r1, @NotNull CoroutineContext r2) {
        CoroutineContext r3 = a(r1.F(), r2, true);
        if (r3 != s0.a()) goto L5;
        return r3;
    L5:
        if (r3.get(kotlin.coroutines.d.b8) == null) goto L7;
        return r3;
    L7:
        return r3.plus(s0.a());
    }

    @Nullable
    public static final k2<?> f(@NotNull kotlin.coroutines.jvm.internal.c r2) {
    L3:
        if ((r2 instanceof p0) == true) goto L4;
        r2 = r2.getCallerFrame();
        if (r2 == null) goto L7;
        if ((r2 instanceof k2) == false) goto L3;
        return (k2) r2;
    L7:
        return null;
    L4:
        return null;
    }

    @Nullable
    public static final k2<?> g(@NotNull kotlin.coroutines.c<?> r2, @NotNull CoroutineContext r3, @Nullable Object r4) {
        if ((r2 instanceof kotlin.coroutines.jvm.internal.c) == true) goto L6;
        return null;
    L6:
        if (r3.get(l2.a) == null) goto L8;
        boolean r0 = true;
    L9:
        if (r0 == true) goto L11;
        return null;
    L11:
        k2<?> r5 = f((kotlin.coroutines.jvm.internal.c) r2);
        if (r5 == null) goto L14;
        r5.c1(r3, r4);
    L14:
        return r5;
    L8:
        r0 = false;
        goto L9
    }
}
