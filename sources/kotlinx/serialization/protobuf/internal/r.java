package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class r extends l {

    @JvmField
    public final long g;

    public r(@NotNull kotlinx.serialization.protobuf.a r2, @NotNull p r3, long r4, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r2, "proto");
        Intrinsics.checkNotNullParameter(r3, "writer");
        Intrinsics.checkNotNullParameter(r6, "descriptor");
        super(r2, r3, r6);
        this.g = r4;
    }

    @Override // kotlinx.serialization.protobuf.internal.l, kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected long F0(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return this.g;
    }
}
