package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class FlowKt__ZipKt$combine$5$1 extends Lambda implements Function0<Object[]> {
    final /* synthetic */ d<Object>[] $flows;

    public FlowKt__ZipKt$combine$5$1(d<Object>[] r1) {
        this.$flows = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object[] invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object[] invoke2() {
        int r0 = this.$flows.length;
        Intrinsics.l(0, "T?");
        return new Object[r0];
    }
}
