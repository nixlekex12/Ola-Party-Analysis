package kshark;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class HeapObject$HeapClass$instances$1 extends Lambda implements Function1<HeapObject.HeapInstance, Boolean> {
    final /* synthetic */ HeapObject.HeapClass this$0;

    HeapObject$HeapClass$instances$1(HeapObject.HeapClass r1) {
        this.this$0 = r1;
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull HeapObject.HeapInstance r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        return Boolean.valueOf(r2.u(this.this$0));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.HeapInstance r1) {
        return invoke2(r1);
    }
}
