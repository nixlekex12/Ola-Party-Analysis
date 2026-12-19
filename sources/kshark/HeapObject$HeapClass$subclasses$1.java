package kshark;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class HeapObject$HeapClass$subclasses$1 extends Lambda implements Function1<HeapObject.HeapClass, Boolean> {
    final /* synthetic */ HeapObject.HeapClass this$0;

    HeapObject$HeapClass$subclasses$1(HeapObject.HeapClass r1) {
        this.this$0 = r1;
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull HeapObject.HeapClass r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        return Boolean.valueOf(r2.z(this.this$0));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.HeapClass r1) {
        return invoke2(r1);
    }
}
