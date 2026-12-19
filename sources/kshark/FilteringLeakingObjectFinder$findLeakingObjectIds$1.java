package kshark;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class FilteringLeakingObjectFinder$findLeakingObjectIds$1 extends Lambda implements Function1<HeapObject, Boolean> {
    final /* synthetic */ d this$0;

    FilteringLeakingObjectFinder$findLeakingObjectIds$1(d r1) {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull HeapObject r4) {
        Intrinsics.checkNotNullParameter(r4, "heapObject");
        List r0 = d.a(null);
        boolean r2 = false;
        if ((r0 instanceof Collection) == true) goto L5;
    L7:
        Iterator r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L14;
        if (((d.a) r1.next()).a(r4) == false) goto L9;
        r2 = true;
    L14:
        return Boolean.valueOf(r2);
    L5:
        if (r0.isEmpty() == false) goto L7;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(HeapObject r1) {
        return invoke2(r1);
    }
}
