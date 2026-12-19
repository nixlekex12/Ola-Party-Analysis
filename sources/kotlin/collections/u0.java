package kotlin.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class u0 extends t0 {
    public u0() {
    }

    @NotNull
    public static <T> Set<T> d() {
        return EmptySet.INSTANCE;
    }

    @NotNull
    public static <T> HashSet<T> e(@NotNull T... r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return (HashSet) ArraysKt___ArraysKt.c0(r2, new HashSet(j0.d(r2.length)));
    }

    @NotNull
    public static <T> Set<T> f(@NotNull T... r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return (Set) ArraysKt___ArraysKt.c0(r2, new LinkedHashSet(j0.d(r2.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <T> Set<T> g(@NotNull Set<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.size();
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L10;
        return r2;
    L10:
        return s0.c(r2.iterator().next());
    L9:
        return s0.d();
    }

    @NotNull
    public static <T> Set<T> h(@NotNull T... r1) {
        Intrinsics.checkNotNullParameter(r1, "elements");
        if (r1.length <= 0) goto L6;
        return ArraysKt___ArraysKt.n0(r1);
    L6:
        return s0.d();
    }
}
