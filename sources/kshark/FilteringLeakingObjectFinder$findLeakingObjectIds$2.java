package kshark;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class FilteringLeakingObjectFinder$findLeakingObjectIds$2 extends Lambda implements Function1<HeapObject, Long> {
    public static final FilteringLeakingObjectFinder$findLeakingObjectIds$2 INSTANCE = null;

    static {
        INSTANCE = new FilteringLeakingObjectFinder$findLeakingObjectIds$2();
    }

    FilteringLeakingObjectFinder$findLeakingObjectIds$2() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Long invoke2(@NotNull HeapObject r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        return Long.valueOf(r3.g());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Long invoke(HeapObject r1) {
        return invoke2(r1);
    }
}
