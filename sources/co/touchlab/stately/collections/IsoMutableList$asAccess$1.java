package co.touchlab.stately.collections;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class IsoMutableList$asAccess$1 extends Lambda implements Function1<Collection<Object>, Object> {
    final /* synthetic */ Function1<List<Object>, Object> $block;

    /* JADX WARN: Multi-variable type inference failed */
    public IsoMutableList$asAccess$1(Function1<? super List<Object>, Object> r1) {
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
        return this.$block.invoke(e0.c(r2));
    }
}
