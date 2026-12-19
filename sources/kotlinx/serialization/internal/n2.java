package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class n2 implements kotlinx.serialization.c<kotlin.w> {

    @NotNull
    public static final n2 a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new n2();
        b = m0.a("kotlin.UShort", kotlinx.serialization.builtins.a.G(kotlin.jvm.internal.b0.a));
    }

    private n2() {
    }

    public short a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return kotlin.w.b(r2.T(getDescriptor()).q());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, short r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.o(getDescriptor()).v(r3);
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        return kotlin.w.a(a(r1));
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        b(r1, ((kotlin.w) r2).f());
    }
}
