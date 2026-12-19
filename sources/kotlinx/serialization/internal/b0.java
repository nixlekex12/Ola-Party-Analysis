package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class b0 implements kotlinx.serialization.c<kotlin.time.a> {

    @NotNull
    public static final b0 a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new b0();
        b = new q1("kotlin.time.Duration", kotlinx.serialization.descriptors.e.i.a);
    }

    private b0() {
    }

    public long a(@NotNull kotlinx.serialization.encoding.e r3) {
        Intrinsics.checkNotNullParameter(r3, "decoder");
        return kotlin.time.a.b.c(r3.A());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.J(kotlin.time.a.H(r3));
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r3) {
        return kotlin.time.a.e(a(r3));
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r3, Object r4) {
        b(r3, ((kotlin.time.a) r4).Z());
    }
}
