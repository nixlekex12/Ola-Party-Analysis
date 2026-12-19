package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class a0 implements kotlinx.serialization.c<Double> {

    @NotNull
    public static final a0 a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new a0();
        b = new q1("kotlin.Double", kotlinx.serialization.descriptors.e.d.a);
    }

    private a0() {
    }

    @NotNull
    public Double a(@NotNull kotlinx.serialization.encoding.e r3) {
        Intrinsics.checkNotNullParameter(r3, "decoder");
        return Double.valueOf(r3.s());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, double r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.L(r3);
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
        b(r3, ((Number) r4).doubleValue());
    }
}
