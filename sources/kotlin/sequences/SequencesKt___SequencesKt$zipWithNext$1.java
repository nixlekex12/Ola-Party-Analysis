package kotlin.sequences;

import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class SequencesKt___SequencesKt$zipWithNext$1 extends Lambda implements Function2<Object, Object, Pair<Object, Object>> {
    public static final SequencesKt___SequencesKt$zipWithNext$1 INSTANCE = null;

    static {
        INSTANCE = new SequencesKt___SequencesKt$zipWithNext$1();
    }

    SequencesKt___SequencesKt$zipWithNext$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Pair<Object, Object> invoke(Object r1, Object r2) {
        return invoke2(r1, r2);
    }

    @Override // kotlin.jvm.functions.Function2
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Pair<Object, Object> invoke2(Object r1, Object r2) {
        return kotlin.o.a(r1, r2);
    }
}
