package kotlin.collections;

import java.util.List;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class z extends y {
    public z() {
    }

    public static final /* synthetic */ int N(List r0, int r1) {
        return R(r0, r1);
    }

    public static final /* synthetic */ int O(List r0, int r1) {
        return S(r0, r1);
    }

    @NotNull
    public static <T> List<T> P(@NotNull List<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new q0(r1);
    }

    @JvmName
    @NotNull
    public static <T> List<T> Q(@NotNull List<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new p0(r1);
    }

    private static final int R(List<?> r4, int r5) {
        if (new IntRange(0, r.o(r4)).i(r5) == false) goto L7;
        return r.o(r4) - r5;
    L7:
        throw new IndexOutOfBoundsException("Element index " + r5 + " must be in range [" + new IntRange(0, r.o(r4)) + "].");
    }

    private static final int S(List<?> r4, int r5) {
        if (new IntRange(0, r4.size()).i(r5) == false) goto L7;
        return r4.size() - r5;
    L7:
        throw new IndexOutOfBoundsException("Position index " + r5 + " must be in range [" + new IntRange(0, r4.size()) + "].");
    }
}
