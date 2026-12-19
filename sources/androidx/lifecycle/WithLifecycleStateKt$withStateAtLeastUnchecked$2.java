package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class WithLifecycleStateKt$withStateAtLeastUnchecked$2 extends Lambda implements Function0<Object> {
    final /* synthetic */ Function0<Object> $block;

    public WithLifecycleStateKt$withStateAtLeastUnchecked$2(Function0<Object> r1) {
        this.$block = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.$block.invoke();
    }
}
