package kshark;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class HeapObject$HeapClass$primitiveArrayInstances$1 extends Lambda implements Function1<HeapObject.b, Boolean> {
    final /* synthetic */ PrimitiveType $primitiveType;

    HeapObject$HeapClass$primitiveArrayInstances$1(PrimitiveType r1) {
        this.$primitiveType = r1;
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull HeapObject.b r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        if (r2.k() != this.$primitiveType) goto L5;
        boolean r3 = true;
    L7:
        return Boolean.valueOf(r3);
    L5:
        r3 = false;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.b r1) {
        return invoke2(r1);
    }
}
