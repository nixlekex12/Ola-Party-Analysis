package co.touchlab.stately.collections;

import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
final class FunctionsKt$sharedMutableSetOf$1 extends Lambda implements Function0<Set<Object>> {
    final /* synthetic */ Object[] $items;

    FunctionsKt$sharedMutableSetOf$1(Object[] r1) {
        this.$items = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Set<Object> invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Set<Object> invoke2() {
        Object[] r0 = this.$items;
        return s0.f(Arrays.copyOf(r0, r0.length));
    }
}
