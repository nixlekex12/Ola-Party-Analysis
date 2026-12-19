package kotlin.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class m0 extends l0 {
    public m0() {
    }

    @SinceKotlin
    @NotNull
    public static <K, V> Map<K, V> A(@NotNull Map<? extends K, ? extends V> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new LinkedHashMap(r1);
    }

    @NotNull
    public static <K, V> Map<K, V> h() {
        EmptyMap r0 = EmptyMap.INSTANCE;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return r0;
    }

    @SinceKotlin
    public static <K, V> V i(@NotNull Map<K, ? extends V> r1, K r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return (V) k0.a(r1, r2);
    }

    @NotNull
    public static <K, V> HashMap<K, V> j(@NotNull Pair<? extends K, ? extends V>... r2) {
        Intrinsics.checkNotNullParameter(r2, "pairs");
        HashMap<K, V> r0 = new HashMap(j0.d(r2.length));
        s(r0, r2);
        return r0;
    }

    @NotNull
    public static <K, V> Map<K, V> k(@NotNull Pair<? extends K, ? extends V>... r2) {
        Intrinsics.checkNotNullParameter(r2, "pairs");
        if (r2.length <= 0) goto L6;
        return z(r2, new LinkedHashMap(j0.d(r2.length)));
    L6:
        return j0.h();
    }

    @SinceKotlin
    @NotNull
    public static <K, V> Map<K, V> l(@NotNull Map<? extends K, ? extends V> r1, K r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Map r3 = j0.A(r1);
        r3.remove(r2);
        return n(r3);
    }

    @NotNull
    public static <K, V> Map<K, V> m(@NotNull Pair<? extends K, ? extends V>... r2) {
        Intrinsics.checkNotNullParameter(r2, "pairs");
        LinkedHashMap r0 = new LinkedHashMap(j0.d(r2.length));
        s(r0, r2);
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <K, V> Map<K, V> n(@NotNull Map<K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.size();
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L10;
        return r2;
    L10:
        return l0.f(r2);
    L9:
        return j0.h();
    }

    @NotNull
    public static <K, V> Map<K, V> o(@NotNull Map<? extends K, ? extends V> r1, @NotNull Map<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "map");
        LinkedHashMap r0 = new LinkedHashMap(r1);
        r0.putAll(r2);
        return r0;
    }

    @NotNull
    public static <K, V> Map<K, V> p(@NotNull Map<? extends K, ? extends V> r1, @NotNull Pair<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "pair");
        if (r1.isEmpty() == true) goto L7;
        LinkedHashMap r0 = new LinkedHashMap(r1);
        r0.put(r2.getFirst(), r2.getSecond());
        return r0;
    L7:
        return j0.e(r2);
    }

    public static final <K, V> void q(@NotNull Map<? super K, ? super V> r2, @NotNull Iterable<? extends Pair<? extends K, ? extends V>> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "pairs");
        Iterator<? extends Pair<? extends K, ? extends V>> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Pair<? extends K, ? extends V> r0 = r4.next();
        r2.put(r0.component1(), r0.component2());
        goto L4
    }

    public static final <K, V> void r(@NotNull Map<? super K, ? super V> r2, @NotNull Sequence<? extends Pair<? extends K, ? extends V>> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "pairs");
        Iterator<? extends Pair<? extends K, ? extends V>> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Pair<? extends K, ? extends V> r0 = r4.next();
        r2.put(r0.component1(), r0.component2());
        goto L4
    }

    public static final <K, V> void s(@NotNull Map<? super K, ? super V> r4, @NotNull Pair<? extends K, ? extends V>[] r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "pairs");
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        Pair<? extends K, ? extends V> r2 = r5[r1];
        r4.put(r2.component1(), r2.component2());
        r1 = r1 + 1;
        goto L3
    }

    @NotNull
    public static <K, V> Map<K, V> t(@NotNull Iterable<? extends Pair<? extends K, ? extends V>> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L17;
        Collection r0 = (Collection) r3;
        int r1 = r0.size();
        if (r1 == 0) goto L15;
        if (r1 == 1) goto L10;
        return u(r3, new LinkedHashMap(j0.d(r0.size())));
    L10:
        if ((r3 instanceof List) == false) goto L12;
        Pair<? extends K, ? extends V> r4 = (Pair<? extends K, ? extends V>) ((List) r3).get(0);
    L19:
        return j0.e(r4);
    L12:
        r4 = r3.iterator().next();
        goto L19
    L15:
        return j0.h();
    L17:
        return n(u(r3, new LinkedHashMap()));
    }

    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M u(@NotNull Iterable<? extends Pair<? extends K, ? extends V>> r1, @NotNull M r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "destination");
        q(r2, r1);
        return r2;
    }

    @SinceKotlin
    @NotNull
    public static <K, V> Map<K, V> v(@NotNull Map<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.size();
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L11;
        return j0.A(r2);
    L11:
        return l0.f(r2);
    L9:
        return j0.h();
    }

    @NotNull
    public static <K, V> Map<K, V> w(@NotNull Sequence<? extends Pair<? extends K, ? extends V>> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return n(x(r1, new LinkedHashMap()));
    }

    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M x(@NotNull Sequence<? extends Pair<? extends K, ? extends V>> r1, @NotNull M r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "destination");
        r(r2, r1);
        return r2;
    }

    @NotNull
    public static <K, V> Map<K, V> y(@NotNull Pair<? extends K, ? extends V>[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.length;
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L11;
        return z(r2, new LinkedHashMap(j0.d(r2.length)));
    L11:
        return j0.e(r2[0]);
    L9:
        return j0.h();
    }

    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M z(@NotNull Pair<? extends K, ? extends V>[] r1, @NotNull M r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "destination");
        s(r2, r1);
        return r2;
    }
}
