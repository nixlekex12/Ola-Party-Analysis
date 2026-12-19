package kotlinx.serialization.protobuf.schema;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class ProtoBufSchemaGenerator$generateMessage$2 extends Lambda implements Function0<String> {
    final /* synthetic */ String $fieldName;
    final /* synthetic */ f $messageDescriptor;
    final /* synthetic */ String $messageName;

    ProtoBufSchemaGenerator$generateMessage$2(String r1, String r2, f r3) {
        this.$fieldName = r1;
        this.$messageName = r2;
        this.$messageDescriptor = r3;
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
        return "Invalid name of the field '" + this.$fieldName + "' in message '" + this.$messageName + "' for class with serial name '" + this.$messageDescriptor.i() + '\'';
    }
}
