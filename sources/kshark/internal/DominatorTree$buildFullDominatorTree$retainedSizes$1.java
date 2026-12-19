package kshark.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class DominatorTree$buildFullDominatorTree$retainedSizes$1 extends Lambda implements Function1<Long, Integer> {
    final /* synthetic */ Function1<Long, Integer> $computeSize;
    final /* synthetic */ Map<Long, e.a> $dominators;

    /* JADX WARN: Multi-variable type inference failed */
    DominatorTree$buildFullDominatorTree$retainedSizes$1(Function1<? super Long, Integer> r1, Map<Long, e.a> r2) {
        this.$computeSize = r1;
        this.$dominators = r2;
        super(1);
    }

    @NotNull
    public final Integer invoke(long r3) {
        int r0 = this.$computeSize.invoke(Long.valueOf(r3)).intValue();
        ((e.a) j0.i(this.$dominators, Long.valueOf(r3))).a(r0);
        return Integer.valueOf(r0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Long r3) {
        return invoke(r3.longValue());
    }
}
