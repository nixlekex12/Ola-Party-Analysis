package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class f1<T> implements kotlinx.serialization.c<T> {

    @NotNull
    private final kotlinx.serialization.c<T> a;

    @NotNull
    private final kotlinx.serialization.descriptors.f b;

    public f1(@NotNull kotlinx.serialization.c<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "serializer");
        this.a = r2;
        this.b = new t1(r2.getDescriptor());
    }

    @Override // kotlinx.serialization.b
    @Nullable
    public T deserialize(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        if (r2.e0() == false) goto L6;
        return (T) r2.j0(this.a);
    L6:
        return (T) r2.i();
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L14:
        return false;
    L8:
        if (Intrinsics.c(kotlin.jvm.internal.z.b(f1.class), kotlin.jvm.internal.z.b(r5.getClass())) == false) goto L14;
        if (Intrinsics.c(this.a, ((f1) r5).a) == true) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // kotlinx.serialization.g
    public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @Nullable T r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        if (r3 == null) goto L5;
        r2.b0();
        r2.e(this.a, r3);
        return;
    L5:
        r2.X();
    }
}
