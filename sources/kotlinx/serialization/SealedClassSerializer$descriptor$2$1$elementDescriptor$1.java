package kotlinx.serialization;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class SealedClassSerializer$descriptor$2$1$elementDescriptor$1 extends Lambda implements Function1<kotlinx.serialization.descriptors.a, Unit> {
    final /* synthetic */ c<Object>[] $subclassSerializers;

    SealedClassSerializer$descriptor$2$1$elementDescriptor$1(c<Object>[] r1) {
        this.$subclassSerializers = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(kotlinx.serialization.descriptors.a r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull kotlinx.serialization.descriptors.a r10) {
        Intrinsics.checkNotNullParameter(r10, "$this$buildSerialDescriptor");
        Iterator r0 = kotlin.collections.j.D(this.$subclassSerializers).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        kotlinx.serialization.descriptors.f r4 = ((c) r0.next()).getDescriptor();
        kotlinx.serialization.descriptors.a.b(r10, r4.i(), r4, null, false, 12, null);
        goto L4
    }
}
