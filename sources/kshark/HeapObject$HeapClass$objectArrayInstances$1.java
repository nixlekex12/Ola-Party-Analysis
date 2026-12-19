package kshark;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class HeapObject$HeapClass$objectArrayInstances$1 extends Lambda implements Function1<HeapObject.HeapObjectArray, Boolean> {
    final /* synthetic */ HeapObject.HeapClass this$0;

    HeapObject$HeapClass$objectArrayInstances$1(HeapObject.HeapClass r1) {
        this.this$0 = r1;
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull HeapObject.HeapObjectArray r5) {
        Intrinsics.checkNotNullParameter(r5, "it");
        if (r5.l().c() != this.this$0.g()) goto L5;
        boolean r6 = true;
    L7:
        return Boolean.valueOf(r6);
    L5:
        r6 = false;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.HeapObjectArray r1) {
        return invoke2(r1);
    }
}
