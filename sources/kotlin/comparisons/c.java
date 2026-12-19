package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class c {
    public c() {
    }

    public static /* synthetic */ int a(Function1[] r0, Object r1, Object r2) {
        return c(r0, r1, r2);
    }

    @NotNull
    public static <T> Comparator<T> b(@NotNull final Function1<? super T, ? extends Comparable<?>>... r1) {
        Intrinsics.checkNotNullParameter(r1, "selectors");
        if (r1.length <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        return new b(r1);
    L10:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        r0 = false;
        goto L6
    }

    private static final int c(Function1[] r1, Object r2, Object r3) {
        Intrinsics.checkNotNullParameter(r1, "$selectors");
        return e(r2, r3, r1);
    }

    public static <T extends Comparable<?>> int d(@Nullable T r0, @Nullable T r1) {
        if (r0 != r1) goto L5;
        return 0;
    L5:
        if (r0 != null) goto L8;
        return -1;
    L8:
        if (r1 != null) goto L12;
        return 1;
    L12:
        return r0.compareTo(r1);
    }

    private static final <T> int e(T r5, T r6, Function1<? super T, ? extends Comparable<?>>[] r7) {
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        Function1<? super T, ? extends Comparable<?>> r3 = r7[r2];
        int r4 = a.d(r3.invoke(r5), r3.invoke(r6));
        if (r4 != 0) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r4;
    L8:
        return 0;
    }

    @NotNull
    public static <T extends Comparable<? super T>> Comparator<T> f() {
        f r0 = f.a;
        Intrinsics.f(r0, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>{ kotlin.TypeAliasesKt.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder> }");
        return r0;
    }
}
