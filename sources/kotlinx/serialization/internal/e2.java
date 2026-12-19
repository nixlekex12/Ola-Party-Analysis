package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class e2 implements kotlinx.serialization.c<kotlin.p> {

    @NotNull
    public static final e2 a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new e2();
        b = m0.a("kotlin.UByte", kotlinx.serialization.builtins.a.A(kotlin.jvm.internal.m.a));
    }

    private e2() {
    }

    public byte a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return kotlin.p.b(r2.T(getDescriptor()).k0());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, byte r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.o(getDescriptor()).f(r3);
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        return kotlin.p.a(a(r1));
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        b(r1, ((kotlin.p) r2).f());
    }
}
