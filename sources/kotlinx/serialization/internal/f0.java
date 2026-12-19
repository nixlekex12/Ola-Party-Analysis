package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class f0 implements kotlinx.serialization.c<Float> {

    @NotNull
    public static final f0 a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new f0();
        b = new q1("kotlin.Float", kotlinx.serialization.descriptors.e.C2801e.a);
    }

    private f0() {
    }

    @NotNull
    public Float a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return Float.valueOf(r2.V());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, float r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.x(r3);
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
        b(r1, ((Number) r2).floatValue());
    }
}
