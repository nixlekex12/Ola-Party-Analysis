package kshark.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class ObjectDominators$buildDominatorTree$1 extends Lambda implements Function1<Long, Integer> {
    final /* synthetic */ Map<Long, Integer> $nativeSizes;
    final /* synthetic */ m $shallowSizeCalculator;

    ObjectDominators$buildDominatorTree$1(Map<Long, Integer> r1, m r2) {
        this.$nativeSizes = r1;
        this.$shallowSizeCalculator = r2;
        super(1);
    }

    @NotNull
    public final Integer invoke(long r3) {
        Integer r0 = this.$nativeSizes.get(Long.valueOf(r3));
        if (r0 == null) goto L5;
        int r1 = r0.intValue();
    L7:
        return Integer.valueOf(r1 + this.$shallowSizeCalculator.a(r3));
    L5:
        r1 = 0;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Long r3) {
        return invoke(r3.longValue());
    }
}
