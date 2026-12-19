package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
class h extends l {

    @JvmField
    protected final long g;

    @JvmField
    @NotNull
    protected final p h;

    @JvmField
    @NotNull
    protected final b i;

    public h(@NotNull kotlinx.serialization.protobuf.a r2, long r3, @NotNull p r5, @NotNull b r6, @NotNull kotlinx.serialization.descriptors.f r7) {
        Intrinsics.checkNotNullParameter(r2, "proto");
        Intrinsics.checkNotNullParameter(r5, "parentWriter");
        Intrinsics.checkNotNullParameter(r6, "stream");
        Intrinsics.checkNotNullParameter(r7, "descriptor");
        super(r2, new p(r6), r7);
        this.g = r3;
        this.h = r5;
        this.i = r6;
    }

    public /* synthetic */ h(kotlinx.serialization.protobuf.a r8, long r9, p r11, b r12, kotlinx.serialization.descriptors.f r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 8) == 0) goto L5;
        r12 = new b();
    L5:
        this(r8, r9, r11, r12, r13);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void E0(@NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r6, "descriptor");
        long r0 = this.g;
        if (r0 == 19500) goto L5;
        this.h.r(this.i, (int) (r0 & 2147483647L));
        return;
    L5:
        this.h.q(this.i);
    }
}
