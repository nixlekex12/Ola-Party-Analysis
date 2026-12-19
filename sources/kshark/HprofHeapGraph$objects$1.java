package kshark;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class HprofHeapGraph$objects$1 extends Lambda implements Function1<kshark.internal.hppc.d<? extends kshark.internal.h>, HeapObject> {
    final /* synthetic */ Ref$IntRef $objectIndex;
    final /* synthetic */ HprofHeapGraph this$0;

    HprofHeapGraph$objects$1(HprofHeapGraph r1, Ref$IntRef r2) {
        this.this$0 = r1;
        this.$objectIndex = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ HeapObject invoke(kshark.internal.hppc.d<? extends kshark.internal.h> r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final HeapObject invoke2(@NotNull kshark.internal.hppc.d<? extends kshark.internal.h> r6) {
        Intrinsics.checkNotNullParameter(r6, "it");
        HprofHeapGraph r0 = this.this$0;
        Ref$IntRef r1 = this.$objectIndex;
        int r2 = r1.element;
        r1.element = r2 + 1;
        return HprofHeapGraph.m(r0, r2, r6.b(), r6.a());
    }
}
