package kotlin.collections;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class CollectionsKt__CollectionsKt$binarySearchBy$1 extends Lambda implements Function1<Object, Integer> {
    final /* synthetic */ Comparable<Object> $key;
    final /* synthetic */ Function1<Object, Comparable<Object>> $selector;

    public CollectionsKt__CollectionsKt$binarySearchBy$1(Function1<Object, Comparable<Object>> r1, Comparable<Object> r2) {
        this.$selector = r1;
        this.$key = r2;
        super(1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Integer invoke(Object r2) {
        return Integer.valueOf(kotlin.comparisons.a.d(this.$selector.invoke(r2), this.$key));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Object r1) {
        return invoke(r1);
    }
}
