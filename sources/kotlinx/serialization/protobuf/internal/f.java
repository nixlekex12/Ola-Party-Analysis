package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class f extends h {
    public f(@NotNull kotlinx.serialization.protobuf.a r11, long r12, @NotNull p r14, @NotNull kotlinx.serialization.descriptors.f r15) {
        Intrinsics.checkNotNullParameter(r11, "proto");
        Intrinsics.checkNotNullParameter(r14, "parentWriter");
        Intrinsics.checkNotNullParameter(r15, "descriptor");
        super(r11, r12, r14, null, r15, 8, null);
    }

    @Override // kotlinx.serialization.protobuf.internal.l, kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected long F0(@NotNull kotlinx.serialization.descriptors.f r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r5 = 2;
        if ((r4 % 2) != 0) goto L6;
        r5 = 1;
    L6:
        return r5 | d.c(this.g).getSignature$kotlinx_serialization_protobuf();
    }
}
