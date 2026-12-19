package kotlinx.coroutines.internal;

import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class p {

    @NotNull
    private static final Object a = null;

    static {
        a = new d0("CONDITION_FALSE");
    }

    @NotNull
    public static final Object a() {
        return a;
    }

    @PublishedApi
    @NotNull
    public static final LockFreeLinkedListNode b(@NotNull Object r1) {
        if ((r1 instanceof x) == false) goto L5;
        x r0 = (x) r1;
    L6:
        if (r0 == null) goto L9;
        LockFreeLinkedListNode r2 = r0.a;
        if (r2 == null) goto L9;
        return r2;
    L9:
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (LockFreeLinkedListNode) r1;
    L5:
        r0 = null;
        goto L6
    }
}
