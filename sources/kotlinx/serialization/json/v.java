package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.TreeJsonEncoderKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class v<T> implements kotlinx.serialization.c<T> {

    @NotNull
    private final kotlinx.serialization.c<T> tSerializer;

    public v(@NotNull kotlinx.serialization.c<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "tSerializer");
        this.tSerializer = r2;
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final T deserialize(@NotNull kotlinx.serialization.encoding.e r3) {
        Intrinsics.checkNotNullParameter(r3, "decoder");
        f r4 = j.d(r3);
        g r0 = r4.O();
        return (T) r4.d().f(this.tSerializer, transformDeserialize(r0));
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    @Override // kotlinx.serialization.g
    public final void serialize(@NotNull kotlinx.serialization.encoding.f r3, @NotNull T r4) {
        Intrinsics.checkNotNullParameter(r3, "encoder");
        Intrinsics.checkNotNullParameter(r4, "value");
        k r5 = j.e(r3);
        r5.F(transformSerialize(TreeJsonEncoderKt.c(r5.d(), r4, this.tSerializer)));
    }

    @NotNull
    protected g transformDeserialize(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return r2;
    }

    @NotNull
    protected g transformSerialize(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return r2;
    }
}
