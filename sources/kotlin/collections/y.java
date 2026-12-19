package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class y extends x {
    public y() {
    }

    public static <T> boolean A(@NotNull Collection<? super T> r2, @NotNull Iterable<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "elements");
        if ((r3 instanceof Collection) == true) goto L5;
        boolean r0 = false;
        Iterator<? extends T> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L12;
        if (r2.add(r4.next()) == false) goto L8;
        r0 = true;
        goto L8
    L12:
        return r0;
    L5:
        return r2.addAll((Collection) r3);
    }

    public static <T> boolean B(@NotNull Collection<? super T> r1, @NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "elements");
        return r1.addAll(j.d(r2));
    }

    @NotNull
    public static final <T> Collection<T> C(@NotNull Iterable<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof Collection) == false) goto L6;
        return (Collection) r1;
    L6:
        return r.U0(r1);
    }

    private static final <T> boolean D(Iterable<? extends T> r2, Function1<? super T, Boolean> r3, boolean r4) {
        Iterator<? extends T> r5 = r2.iterator();
        boolean r0 = false;
    L4:
        if (r5.hasNext() == false) goto L8;
        if (r3.invoke(r5.next()).booleanValue() != r4) goto L4;
        r5.remove();
        r0 = true;
        goto L4
    L8:
        return r0;
    }

    private static final <T> boolean E(List<T> r6, Function1<? super T, Boolean> r7, boolean r8) {
        if ((r6 instanceof RandomAccess) == true) goto L6;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
        return D(kotlin.jvm.internal.e0.b(r6), r7, r8);
    L6:
        g0 r0 = new IntRange(0, r.o(r6)).g();
        int r1 = 0;
    L8:
        if (r0.hasNext() == false) goto L16;
        int r3 = r0.nextInt();
        T r4 = r6.get(r3);
        if (r7.invoke(r4).booleanValue() == r8) goto L8;
        if (r1 == r3) goto L14;
        r6.set(r1, r4);
    L14:
        r1 = r1 + 1;
        goto L8
    L16:
        if (r1 >= r6.size()) goto L24;
        int r9 = r.o(r6);
        if (r1 > r9) goto L22;
    L19:
        r6.remove(r9);
        if (r9 == r1) goto L31;
        r9 = r9 - 1;
        goto L19
    L31:
        return true;
    L22:
        return true;
    L24:
        return false;
    }

    public static <T> boolean F(@NotNull Iterable<? extends T> r1, @NotNull Function1<? super T, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "predicate");
        return D(r1, r2, true);
    }

    public static final <T> boolean G(@NotNull Collection<? super T> r1, @NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "elements");
        return r1.removeAll(C(r2));
    }

    public static <T> boolean H(@NotNull List<T> r1, @NotNull Function1<? super T, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "predicate");
        return E(r1, r2, true);
    }

    @SinceKotlin
    @WasExperimental
    public static <T> T I(@NotNull List<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isEmpty() == true) goto L7;
        return r1.remove(0);
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    @SinceKotlin
    @WasExperimental
    public static <T> T J(@NotNull List<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isEmpty() == true) goto L7;
        return r1.remove(r.o(r1));
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public static <T> T K(@NotNull List<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isEmpty() == false) goto L6;
        return null;
    L6:
        return r1.remove(r.o(r1));
    }

    public static <T> boolean L(@NotNull Iterable<? extends T> r1, @NotNull Function1<? super T, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "predicate");
        return D(r1, r2, false);
    }

    public static final <T> boolean M(@NotNull Collection<? super T> r1, @NotNull Iterable<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "elements");
        return r1.retainAll(C(r2));
    }
}
