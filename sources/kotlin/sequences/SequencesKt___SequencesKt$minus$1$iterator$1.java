package kotlin.sequences;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class SequencesKt___SequencesKt$minus$1$iterator$1 extends Lambda implements Function1<Object, Boolean> {
    final /* synthetic */ Object $element;
    final /* synthetic */ Ref$BooleanRef $removed;

    SequencesKt___SequencesKt$minus$1$iterator$1(Ref$BooleanRef r1, Object r2) {
        this.$removed = r1;
        this.$element = r2;
        super(1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Boolean invoke(Object r3) {
        boolean r1 = true;
        if (this.$removed.element == true) goto L8;
        if (Intrinsics.c(r3, this.$element) == false) goto L8;
        this.$removed.element = true;
        r1 = false;
    L8:
        return Boolean.valueOf(r1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Object r1) {
        return invoke(r1);
    }
}
