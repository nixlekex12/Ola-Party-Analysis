package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class q extends ProtobufDecoder {
    private int j;
    private final long k;

    public q(@NotNull kotlinx.serialization.protobuf.a r2, @NotNull m r3, long r4, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r2, "proto");
        Intrinsics.checkNotNullParameter(r3, "decoder");
        Intrinsics.checkNotNullParameter(r6, "descriptor");
        super(r2, r3, r6);
        this.j = -1;
        if (r4 != 19500) goto L12;
        int r5 = this.d.r();
        if (r5 < 0) goto L7;
        boolean r7 = true;
    L8:
        if (r7 == false) goto L11;
        r4 = -r5;
        goto L12
    L11:
        throw new IllegalArgumentException(("Expected positive length for " + r6 + ", but got " + r5).toString());
    L7:
        r7 = false;
    L12:
        this.k = r4;
    }

    private final int P0() {
        long r0 = -this.k;
        int r2 = this.j + 1;
        this.j = r2;
        if (r2 != r0) goto L5;
        return -1;
    L5:
        if (this.d.g() == true) goto L10;
        return r2;
    L10:
        return -1;
    }

    private final int Q0() {
        if (this.j != (-1)) goto L5;
        int r0 = this.d.b;
    L7:
        if (r0 != ((int) (this.k & 2147483647L))) goto L9;
        int r1 = this.j + 1;
        this.j = r1;
        return r1;
    L9:
        this.d.j();
        return -1;
    L5:
        r0 = this.d.y();
        goto L7
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.o
    protected long E0(@NotNull kotlinx.serialization.descriptors.f r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        long r6 = this.k;
        if (r6 <= 0) goto L5;
        return r6;
    L5:
        return 19500;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.encoding.c
    public int S(@NotNull kotlinx.serialization.descriptors.f r5) {
        Intrinsics.checkNotNullParameter(r5, "descriptor");
        if (this.k <= 0) goto L7;
        return Q0();
    L7:
        return P0();
    }
}
