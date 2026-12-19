package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class e extends ProtobufDecoder {

    @JvmField
    public final long j;

    public e(@NotNull kotlinx.serialization.protobuf.a r2, @NotNull m r3, long r4, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r2, "proto");
        Intrinsics.checkNotNullParameter(r3, "decoder");
        Intrinsics.checkNotNullParameter(r6, "descriptor");
        super(r2, r3, r6);
        this.j = r4;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.o
    protected long E0(@NotNull kotlinx.serialization.descriptors.f r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r5 = 2;
        if ((r4 % 2) != 0) goto L6;
        r5 = 1;
    L6:
        return r5 | d.c(this.j).getSignature$kotlinx_serialization_protobuf();
    }
}
