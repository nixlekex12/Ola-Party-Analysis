package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class k2 implements kotlinx.serialization.c<kotlin.t> {

    @NotNull
    public static final k2 a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new k2();
        b = m0.a("kotlin.ULong", kotlinx.serialization.builtins.a.F(kotlin.jvm.internal.x.a));
    }

    private k2() {
    }

    public long a(@NotNull kotlinx.serialization.encoding.e r3) {
        Intrinsics.checkNotNullParameter(r3, "decoder");
        return kotlin.t.b(r3.T(getDescriptor()).j());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.o(getDescriptor()).U(r3);
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r3) {
        return kotlin.t.a(a(r3));
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r3, Object r4) {
        b(r3, ((kotlin.t) r4).f());
    }
}
