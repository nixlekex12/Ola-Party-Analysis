package kotlin.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class l0 extends k0 {
    public l0() {
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    public static <K, V> Map<K, V> b(@NotNull Map<K, V> r1) {
        Intrinsics.checkNotNullParameter(r1, "builder");
        return ((MapBuilder) r1).build();
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    public static <K, V> Map<K, V> c(int r1) {
        return new MapBuilder(r1);
    }

    @PublishedApi
    public static int d(int r1) {
        if (r1 >= 0) goto L5;
        return r1;
    L5:
        if (r1 >= 3) goto L8;
        return r1 + 1;
    L8:
        if (r1 < 1073741824) goto L13;
        return Integer.MAX_VALUE;
    L13:
        return (int) ((r1 / 0.75f) + 1.0f);
    }

    @NotNull
    public static <K, V> Map<K, V> e(@NotNull Pair<? extends K, ? extends V> r1) {
        Intrinsics.checkNotNullParameter(r1, "pair");
        Map<K, V> r2 = Collections.singletonMap(r1.getFirst(), r1.getSecond());
        Intrinsics.checkNotNullExpressionValue(r2, "singletonMap(pair.first, pair.second)");
        return r2;
    }

    @NotNull
    public static final <K, V> Map<K, V> f(@NotNull Map<? extends K, ? extends V> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Map.Entry<? extends K, ? extends V> r2 = r1.entrySet().iterator().next();
        Map<K, V> r3 = Collections.singletonMap(r2.getKey(), r2.getValue());
        Intrinsics.checkNotNullExpressionValue(r3, "with(entries.iterator().…ingletonMap(key, value) }");
        return r3;
    }

    @NotNull
    public static <K, V> SortedMap<K, V> g(@NotNull Map<? extends K, ? extends V> r1, @NotNull Comparator<? super K> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "comparator");
        TreeMap r0 = new TreeMap(r2);
        r0.putAll(r1);
        return r0;
    }
}
