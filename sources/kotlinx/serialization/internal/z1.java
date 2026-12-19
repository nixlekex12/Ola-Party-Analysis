package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class z1 implements kotlinx.serialization.c<String> {

    @NotNull
    public static final z1 a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new z1();
        b = new q1("kotlin.String", kotlinx.serialization.descriptors.e.i.a);
    }

    private z1() {
    }

    @NotNull
    public String a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return r2.A();
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        r2.J(r3);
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
        b(r1, (String) r2);
    }
}
