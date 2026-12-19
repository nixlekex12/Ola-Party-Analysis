package kotlin.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class s {
    public s() {
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    public static <E> List<E> a(@NotNull List<E> r1) {
        Intrinsics.checkNotNullParameter(r1, "builder");
        return ((ListBuilder) r1).build();
    }

    @NotNull
    public static final <T> Object[] b(@NotNull T[] r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r3 == true) goto L5;
    L7:
        Object[] r4 = Arrays.copyOf(r2, r2.length, Object[].class);
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(this, this.size, Array<Any?>::class.java)");
        return r4;
    L5:
        if (Intrinsics.c(r2.getClass(), Object[].class) == false) goto L7;
        return r2;
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    public static <E> List<E> c() {
        return new ListBuilder();
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    public static <E> List<E> d(int r1) {
        return new ListBuilder(r1);
    }

    @NotNull
    public static <T> List<T> e(T r1) {
        List<T> r2 = Collections.singletonList(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "singletonList(element)");
        return r2;
    }

    @SinceKotlin
    @NotNull
    public static <T> List<T> f(@NotNull Iterable<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        List<T> r2 = CollectionsKt___CollectionsKt.W0(r1);
        Collections.shuffle(r2);
        return r2;
    }
}
