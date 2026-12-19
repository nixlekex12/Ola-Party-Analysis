package kotlin.collections;

import java.lang.reflect.Array;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class k {
    public k() {
    }

    @NotNull
    public static final <T> T[] a(@NotNull T[] r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "reference");
        Object r3 = Array.newInstance(r1.getClass().getComponentType(), r2);
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (T[]) ((Object[]) r3);
    }

    @SinceKotlin
    public static final void b(int r3, int r4) {
        if (r3 > r4) goto L5;
        return;
    L5:
        throw new IndexOutOfBoundsException("toIndex (" + r3 + ") is greater than size (" + r4 + ").");
    }
}
