package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j extends g {
    public j(@NotNull kotlinx.serialization.protobuf.a r2, @NotNull p r3, long r4, @NotNull kotlinx.serialization.descriptors.f r6, @NotNull b r7) {
        Intrinsics.checkNotNullParameter(r2, "proto");
        Intrinsics.checkNotNullParameter(r3, "writer");
        Intrinsics.checkNotNullParameter(r6, "descriptor");
        Intrinsics.checkNotNullParameter(r7, "stream");
        super(r2, r3, r4, r6, r7);
    }

    public /* synthetic */ j(kotlinx.serialization.protobuf.a r8, p r9, long r10, kotlinx.serialization.descriptors.f r12, b r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 16) == 0) goto L5;
        r13 = new b();
    L5:
        this(r8, r9, r10, r12, r13);
    }

    @Override // kotlinx.serialization.protobuf.internal.l, kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void D0(long r1, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "value");
        throw new SerializationException("Packing only supports primitive number types");
    }

    @Override // kotlinx.serialization.protobuf.internal.g, kotlinx.serialization.protobuf.internal.l, kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected long F0(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return 19500;
    }

    @Override // kotlinx.serialization.protobuf.internal.l, kotlinx.serialization.encoding.f
    @NotNull
    public kotlinx.serialization.encoding.d R(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        throw new SerializationException("Packing only supports primitive number types");
    }

    @Override // kotlinx.serialization.protobuf.internal.l, kotlinx.serialization.encoding.f
    @NotNull
    public kotlinx.serialization.encoding.d b(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        throw new SerializationException("Packing only supports primitive number types");
    }
}
