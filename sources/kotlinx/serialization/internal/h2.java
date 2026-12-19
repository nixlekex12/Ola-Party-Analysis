package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class h2 implements kotlinx.serialization.c<kotlin.r> {

    @NotNull
    public static final h2 a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new h2();
        b = m0.a("kotlin.UInt", kotlinx.serialization.builtins.a.E(kotlin.jvm.internal.v.a));
    }

    private h2() {
    }

    public int a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return kotlin.r.b(r2.T(getDescriptor()).P());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.o(getDescriptor()).G(r3);
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        return kotlin.r.a(a(r1));
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        b(r1, ((kotlin.r) r2).f());
    }
}
