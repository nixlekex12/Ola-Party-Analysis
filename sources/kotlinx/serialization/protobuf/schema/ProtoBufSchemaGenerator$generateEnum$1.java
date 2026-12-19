package kotlinx.serialization.protobuf.schema;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class ProtoBufSchemaGenerator$generateEnum$1 extends Lambda implements Function0<String> {
    final /* synthetic */ f $enumDescriptor;
    final /* synthetic */ String $enumName;

    ProtoBufSchemaGenerator$generateEnum$1(String r1, f r2) {
        this.$enumName = r1;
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
        return "Invalid name for the enum in protobuf schema '" + this.$enumName + "'. Serial name of the enum class '" + this.$enumDescriptor.i() + '\'';
    }
}
