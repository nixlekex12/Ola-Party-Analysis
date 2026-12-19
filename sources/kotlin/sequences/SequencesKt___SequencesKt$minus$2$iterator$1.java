package kotlin.sequences;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class SequencesKt___SequencesKt$minus$2$iterator$1 extends Lambda implements Function1<Object, Boolean> {
    final /* synthetic */ Object[] $elements;

    SequencesKt___SequencesKt$minus$2$iterator$1(Object[] r1) {
        this.$elements = r1;
        super(1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Boolean invoke(Object r2) {
        return Boolean.valueOf(kotlin.collections.j.B(this.$elements, r2));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Object r1) {
        return invoke(r1);
    }
}
