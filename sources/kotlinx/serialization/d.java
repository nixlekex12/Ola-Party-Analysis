package kotlinx.serialization;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {
    @InternalSerializationApi
    @NotNull
    public static final <T> b<? extends T> a(@NotNull kotlinx.serialization.internal.b<T> r1, @NotNull kotlinx.serialization.encoding.c r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "decoder");
        b<? extends T> r4 = r1.c(r2, r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        kotlinx.serialization.internal.c.a(r3, r1.e());
        throw new KotlinNothingValueException();
    }

    @InternalSerializationApi
    @NotNull
    public static final <T> g<T> b(@NotNull kotlinx.serialization.internal.b<T> r1, @NotNull kotlinx.serialization.encoding.f r2, @NotNull T r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        g<T> r4 = r1.d(r2, r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        kotlinx.serialization.internal.c.b(z.b(r3.getClass()), r1.e());
        throw new KotlinNothingValueException();
    }
}
