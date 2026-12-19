package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class m0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata
    public static final class a<T> implements g0<T> {
        final /* synthetic */ kotlinx.serialization.c<T> a;

        a(kotlinx.serialization.c<T> r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{this.a};
        }

        @Override // kotlinx.serialization.b
        public T deserialize(@NotNull kotlinx.serialization.encoding.e r2) {
            Intrinsics.checkNotNullParameter(r2, "decoder");
            throw new IllegalStateException("unsupported".toString());
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            throw new IllegalStateException("unsupported".toString());
        }

        @Override // kotlinx.serialization.g
        public void serialize(@NotNull kotlinx.serialization.encoding.f r1, T r2) {
            Intrinsics.checkNotNullParameter(r1, "encoder");
            throw new IllegalStateException("unsupported".toString());
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    @NotNull
    public static final <T> kotlinx.serialization.descriptors.f a(@NotNull String r2, @NotNull kotlinx.serialization.c<T> r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "primitiveSerializer");
        return new l0(r2, new a(r3));
    }
}
