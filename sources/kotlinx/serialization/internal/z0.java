package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class z0 implements kotlinx.serialization.c<Long> {

    @NotNull
    public static final z0 a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new z0();
        b = new q1("kotlin.Long", kotlinx.serialization.descriptors.e.g.a);
    }

    private z0() {
    }

    @NotNull
    public Long a(@NotNull kotlinx.serialization.encoding.e r3) {
        Intrinsics.checkNotNullParameter(r3, "decoder");
        return Long.valueOf(r3.j());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.U(r3);
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        return a(r1);
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r3, Object r4) {
        b(r3, ((Number) r4).longValue());
    }
}
