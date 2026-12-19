package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class o2 implements kotlinx.serialization.c<Unit> {

    @NotNull
    public static final o2 b = null;
    private final /* synthetic */ ObjectSerializer<Unit> a;

    static {
        b = new o2();
    }

    private o2() {
        this.a = new ObjectSerializer("kotlin.Unit", Unit.a);
    }

    public void a(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        this.a.deserialize(r2);
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull Unit r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        this.a.serialize(r2, r3);
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        a(r1);
        return Unit.a;
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.a.getDescriptor();
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        b(r1, (Unit) r2);
    }
}
