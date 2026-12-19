package kotlinx.serialization.protobuf.schema;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.a;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class ProtoBufSchemaGenerator$createNestedCollectionType$wrapperDescriptor$1 extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ f $elementDescriptor;

    ProtoBufSchemaGenerator$createNestedCollectionType$wrapperDescriptor$1(f r1) {
        this.$elementDescriptor = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull a r10) {
        Intrinsics.checkNotNullParameter(r10, "$this$buildClassSerialDescriptor");
        a.b(r10, "value", ProtoBufSchemaGenerator.a(ProtoBufSchemaGenerator.a, this.$elementDescriptor), null, false, 12, null);
    }
}
