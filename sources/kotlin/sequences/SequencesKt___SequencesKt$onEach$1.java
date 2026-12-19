package kotlin.sequences;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class SequencesKt___SequencesKt$onEach$1 extends Lambda implements Function1<Object, Object> {
    final /* synthetic */ Function1<Object, Unit> $action;

    SequencesKt___SequencesKt$onEach$1(Function1<Object, Unit> r1) {
        this.$action = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r2) {
        this.$action.invoke(r2);
        return r2;
    }
}
