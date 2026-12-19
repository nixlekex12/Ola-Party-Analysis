package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class l implements kotlinx.serialization.c<Byte> {

    @NotNull
    public static final l a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new l();
        b = new q1("kotlin.Byte", kotlinx.serialization.descriptors.e.b.a);
    }

    private l() {
    }

    @NotNull
    public Byte a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return Byte.valueOf(r2.k0());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, byte r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.f(r3);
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
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        b(r1, ((Number) r2).byteValue());
    }
}
