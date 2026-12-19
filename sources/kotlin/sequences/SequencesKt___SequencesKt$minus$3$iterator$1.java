package kotlin.sequences;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class SequencesKt___SequencesKt$minus$3$iterator$1 extends Lambda implements Function1<Object, Boolean> {
    final /* synthetic */ Collection<Object> $other;

    SequencesKt___SequencesKt$minus$3$iterator$1(Collection<Object> r1) {
        this.$other = r1;
        super(1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Boolean invoke(Object r2) {
        return Boolean.valueOf(this.$other.contains(r2));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Object r1) {
        return invoke(r1);
    }
}
