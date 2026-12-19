package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class t extends s {
    public t() {
    }

    @NotNull
    public static <T> ArrayList<T> g(@NotNull T... r3) {
        Intrinsics.checkNotNullParameter(r3, "elements");
        if (r3.length != 0) goto L6;
        return new ArrayList();
    L6:
        return new ArrayList(new h(r3, true));
    }

    @NotNull
    public static final <T> Collection<T> h(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new h(r2, false);
    }

    public static <T> int i(@NotNull List<? extends T> r2, int r3, int r4, @NotNull Function1<? super T, Integer> r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r5, "comparison");
        t(r2.size(), r3, r4);
        int r6 = r4 - 1;
    L3:
        if (r3 > r6) goto L11;
        int r0 = (r3 + r6) >>> 1;
        int r1 = r5.invoke(r2.get(r0)).intValue();
        if (r1 < 0) goto L6;
        if (r1 <= 0) goto L9;
        r6 = r0 - 1;
        goto L3
    L9:
        return r0;
    L6:
        r3 = r0 + 1;
        goto L3
    L11:
        return -(r3 + 1);
    }

    public static final <T extends Comparable<? super T>> int j(@NotNull List<? extends T> r2, @Nullable T r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        t(r2.size(), r4, r5);
        int r6 = r5 - 1;
    L3:
        if (r4 > r6) goto L11;
        int r0 = (r4 + r6) >>> 1;
        int r1 = kotlin.comparisons.a.d(r2.get(r0), r3);
        if (r1 < 0) goto L6;
        if (r1 <= 0) goto L9;
        r6 = r0 - 1;
        goto L3
    L9:
        return r0;
    L6:
        r4 = r0 + 1;
        goto L3
    L11:
        return -(r4 + 1);
    }

    public static /* synthetic */ int k(List r0, int r1, int r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.size();
    L9:
        return r.i(r0, r1, r2, r3);
    }

    public static /* synthetic */ int l(List r0, Comparable r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = r0.size();
    L9:
        return j(r0, r1, r2, r3);
    }

    @NotNull
    public static <T> List<T> m() {
        return EmptyList.INSTANCE;
    }

    @NotNull
    public static IntRange n(@NotNull Collection<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new IntRange(0, r2.size() - 1);
    }

    public static <T> int o(@NotNull List<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.size() - 1;
    }

    @NotNull
    public static <T> List<T> p(@NotNull T... r1) {
        Intrinsics.checkNotNullParameter(r1, "elements");
        if (r1.length <= 0) goto L6;
        return j.d(r1);
    L6:
        return r.m();
    }

    @NotNull
    public static <T> List<T> q(@NotNull T... r1) {
        Intrinsics.checkNotNullParameter(r1, "elements");
        return j.E(r1);
    }

    @NotNull
    public static <T> List<T> r(@NotNull T... r3) {
        Intrinsics.checkNotNullParameter(r3, "elements");
        if (r3.length != 0) goto L6;
        return new ArrayList();
    L6:
        return new ArrayList(new h(r3, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <T> List<T> s(@NotNull List<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.size();
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L10;
        return r2;
    L10:
        return r.e(r2.get(0));
    L9:
        return r.m();
    }

    private static final void t(int r3, int r4, int r5) {
        if (r4 > r5) goto L12;
        if (r4 < 0) goto L10;
        if (r5 > r3) goto L8;
        return;
    L8:
        throw new IndexOutOfBoundsException("toIndex (" + r5 + ") is greater than size (" + r3 + ").");
    L10:
        throw new IndexOutOfBoundsException("fromIndex (" + r4 + ") is less than zero.");
    L12:
        throw new IllegalArgumentException("fromIndex (" + r4 + ") is greater than toIndex (" + r5 + ").");
    }

    @SinceKotlin
    @PublishedApi
    public static void u() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    @SinceKotlin
    @PublishedApi
    public static void v() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
