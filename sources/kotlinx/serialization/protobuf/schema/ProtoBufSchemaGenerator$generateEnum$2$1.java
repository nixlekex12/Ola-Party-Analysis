package kotlinx.serialization.protobuf.schema;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class ProtoBufSchemaGenerator$generateEnum$2$1 extends Lambda implements Function0<String> {
    final /* synthetic */ String $elementName;
    final /* synthetic */ f $enumDescriptor;

    ProtoBufSchemaGenerator$generateEnum$2$1(String r1, f r2) {
        this.$elementName = r1;
        this.$enumDescriptor = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ String invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final String invoke2() {
        return "The enum element name '" + this.$elementName + "' is invalid in the protobuf schema. Serial name of the enum class '" + this.$enumDescriptor.i() + '\'';
    }
}
