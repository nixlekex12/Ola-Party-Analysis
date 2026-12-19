package kotlin.sequences;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class SequencesKt___SequencesKt$onEachIndexed$1 extends Lambda implements Function2<Integer, Object, Object> {
    final /* synthetic */ Function2<Integer, Object, Unit> $action;

    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt___SequencesKt$onEachIndexed$1(Function2<? super Integer, Object, Unit> r1) {
        this.$action = r1;
        super(2);
    }

    public final Object invoke(int r2, Object r3) {
        this.$action.invoke(Integer.valueOf(r2), r3);
        return r3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Integer r1, Object r2) {
        return invoke(r1.intValue(), r2);
    }
}
