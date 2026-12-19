package co.touchlab.stately.collections;

import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
final class FunctionsKt$sharedMutableMapOf$1 extends Lambda implements Function0<Map<Object, Object>> {
    final /* synthetic */ Pair<Object, Object>[] $items;

    FunctionsKt$sharedMutableMapOf$1(Pair<Object, Object>[] r1) {
        this.$items = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Map<Object, Object> invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Map<Object, Object> invoke2() {
        Pair<Object, Object>[] r0 = this.$items;
        return j0.m((Pair[]) Arrays.copyOf(r0, r0.length));
    }
}
