package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class i implements kotlinx.serialization.c<Boolean> {

    @NotNull
    public static final i a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new i();
        b = new q1("kotlin.Boolean", kotlinx.serialization.descriptors.e.a.a);
    }

    private i() {
    }

    @NotNull
    public Boolean a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return Boolean.valueOf(r2.Y());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        r2.w(r3);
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
        b(r1, ((Boolean) r2).booleanValue());
    }
}
