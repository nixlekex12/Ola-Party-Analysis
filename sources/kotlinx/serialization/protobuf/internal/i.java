package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i extends ProtobufDecoder {
    private int j;

    public i(@NotNull kotlinx.serialization.protobuf.a r2, @NotNull m r3, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r2, "proto");
        Intrinsics.checkNotNullParameter(r3, "reader");
        Intrinsics.checkNotNullParameter(r4, "descriptor");
        super(r2, r3, r4);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.o
    @NotNull
    protected String D0(long r1) {
        throw new SerializationException("Packing only supports primitive number types. The actual reading is for string.");
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.o
    protected long E0(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return 19500;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.encoding.c
    public int S(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (this.d.g() == false) goto L6;
        return -1;
    L6:
        int r3 = this.j;
        this.j = r3 + 1;
        return r3;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.encoding.e
    @NotNull
    public kotlinx.serialization.encoding.c b(@NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r4, "descriptor");
        throw new SerializationException("Packing only supports primitive number types. The input type however was a struct: " + r4);
    }
}
