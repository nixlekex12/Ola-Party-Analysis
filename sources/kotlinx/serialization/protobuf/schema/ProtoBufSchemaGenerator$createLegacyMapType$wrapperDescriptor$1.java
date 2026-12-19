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
final class ProtoBufSchemaGenerator$createLegacyMapType$wrapperDescriptor$1 extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ f $fieldDescriptor;

    ProtoBufSchemaGenerator$createLegacyMapType$wrapperDescriptor$1(f r1) {
        this.$fieldDescriptor = r1;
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
        ProtoBufSchemaGenerator r0 = ProtoBufSchemaGenerator.a;
        a.b(r10, "key", ProtoBufSchemaGenerator.a(r0, this.$fieldDescriptor.d(0)), null, false, 12, null);
        a.b(r10, "value", ProtoBufSchemaGenerator.a(r0, this.$fieldDescriptor.d(1)), null, false, 12, null);
    }
}
