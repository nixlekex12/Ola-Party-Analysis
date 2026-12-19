package co.touchlab.stately.collections;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class IsoArrayDeque$asAccess$1 extends Lambda implements Function1<Collection<Object>, Object> {
    final /* synthetic */ Function1<i<Object>, Object> $block;

    /* JADX WARN: Multi-variable type inference failed */
    public IsoArrayDeque$asAccess$1(Function1<? super i<Object>, Object> r1) {
        this.$block = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Collection<Object> r1) {
        return invoke2(r1);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull Collection<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        return this.$block.invoke((i) r2);
    }
}
