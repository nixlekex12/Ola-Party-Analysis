package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class g extends l {

    @JvmField
    @NotNull
    public final p g;

    @JvmField
    public final long h;

    @JvmField
    @NotNull
    public final b i;

    public g(@NotNull kotlinx.serialization.protobuf.a r2, @NotNull p r3, long r4, @NotNull kotlinx.serialization.descriptors.f r6, @NotNull b r7) {
        Intrinsics.checkNotNullParameter(r2, "proto");
        Intrinsics.checkNotNullParameter(r3, "writer");
        Intrinsics.checkNotNullParameter(r6, "descriptor");
        Intrinsics.checkNotNullParameter(r7, "stream");
        super(r2, new p(r7), r6);
        this.g = r3;
        this.h = r4;
        this.i = r7;
    }

    public /* synthetic */ g(kotlinx.serialization.protobuf.a r8, p r9, long r10, kotlinx.serialization.descriptors.f r12, b r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 16) == 0) goto L5;
        r13 = new b();
    L5:
        this(r8, r9, r10, r12, r13);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void E0(@NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r6, "descriptor");
        this.g.r(this.i, (int) (this.h & 2147483647L));
    }

    @Override // kotlinx.serialization.protobuf.internal.l, kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected long F0(@NotNull kotlinx.serialization.descriptors.f r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        return ProtoIntegerType.DEFAULT.getSignature$kotlinx_serialization_protobuf() | ((long) 1);
    }
}
