package kotlinx.serialization;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.internal.j1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public final class ContextualSerializer<T> implements c<T> {

    @NotNull
    private final kotlin.reflect.c<T> a;

    @Nullable
    private final c<T> b;

    @NotNull
    private final List<c<?>> c;

    @NotNull
    private final kotlinx.serialization.descriptors.f d;

    public ContextualSerializer(@NotNull kotlin.reflect.c<T> r3, @Nullable c<T> r4, @NotNull c<?>[] r5) {
        Intrinsics.checkNotNullParameter(r3, "serializableClass");
        Intrinsics.checkNotNullParameter(r5, "typeArgumentsSerializers");
        this.a = r3;
        this.b = r4;
        this.c = kotlin.collections.j.d(r5);
        this.d = kotlinx.serialization.descriptors.b.c(SerialDescriptorsKt.c("kotlinx.serialization.ContextualSerializer", kotlinx.serialization.descriptors.h.a.a, new kotlinx.serialization.descriptors.f[0], new ContextualSerializer$descriptor$1(this)), r3);
    }

    public static final /* synthetic */ c a(ContextualSerializer r0) {
        return r0.b;
    }

    private final c<T> b(kotlinx.serialization.modules.d r3) {
        c<T> r4 = r3.b(this.a, this.c);
        if (r4 != null) goto L9;
        r4 = this.b;
        if (r4 != null) goto L9;
        j1.d(this.a);
        throw new KotlinNothingValueException();
    L9:
        return r4;
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public T deserialize(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return (T) r2.j0(b(r2.a()));
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.d;
    }

    @Override // kotlinx.serialization.g
    public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull T r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        r2.e(b(r2.a()), r3);
    }
}
