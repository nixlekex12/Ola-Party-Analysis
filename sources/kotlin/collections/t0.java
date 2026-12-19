package kotlin.collections;

import java.util.Collections;
import java.util.Set;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class t0 {
    public t0() {
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    public static <E> Set<E> a(@NotNull Set<E> r1) {
        Intrinsics.checkNotNullParameter(r1, "builder");
        return ((SetBuilder) r1).build();
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    public static <E> Set<E> b(int r1) {
        return new SetBuilder(r1);
    }

    @NotNull
    public static <T> Set<T> c(T r1) {
        Set<T> r2 = Collections.singleton(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "singleton(element)");
        return r2;
    }
}
