package kotlinx.serialization.protobuf.schema;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class ProtoBufSchemaGenerator$generateProto2SchemaText$2 extends Lambda implements Function1<String, String> {
    public static final ProtoBufSchemaGenerator$generateProto2SchemaText$2 INSTANCE = null;

    static {
        INSTANCE = new ProtoBufSchemaGenerator$generateProto2SchemaText$2();
    }

    ProtoBufSchemaGenerator$generateProto2SchemaText$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(String r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final String invoke2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        return "Invalid option name '" + r3 + '\'';
    }
}
