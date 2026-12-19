package kotlin.sequences;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class SequencesKt___SequencesKt$requireNoNulls$1 extends Lambda implements Function1<Object, Object> {
    final /* synthetic */ Sequence<Object> $this_requireNoNulls;

    SequencesKt___SequencesKt$requireNoNulls$1(Sequence<Object> r1) {
        this.$this_requireNoNulls = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Object invoke(@Nullable Object r3) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException("null element found in " + this.$this_requireNoNulls + '.');
    }
}
