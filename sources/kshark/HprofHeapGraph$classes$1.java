package kshark;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class HprofHeapGraph$classes$1 extends Lambda implements Function1<kshark.internal.hppc.d<? extends kshark.internal.h.a>, HeapObject.HeapClass> {
    final /* synthetic */ Ref$IntRef $objectIndex;
    final /* synthetic */ HprofHeapGraph this$0;

    HprofHeapGraph$classes$1(HprofHeapGraph r1, Ref$IntRef r2) {
        this.this$0 = r1;
        this.$objectIndex = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ HeapObject.HeapClass invoke(kshark.internal.hppc.d<? extends kshark.internal.h.a> r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final HeapObject.HeapClass invoke2(@NotNull kshark.internal.hppc.d<kshark.internal.h.a> r8) {
        Intrinsics.checkNotNullParameter(r8, "it");
        long r4 = r8.a();
        kshark.internal.h.a r3 = r8.b();
        HprofHeapGraph r2 = this.this$0;
        Ref$IntRef r0 = this.$objectIndex;
        int r6 = r0.element;
        r0.element = r6 + 1;
        return new HeapObject.HeapClass(r2, r3, r4, r6);
    }
}
