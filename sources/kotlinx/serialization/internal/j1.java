package kotlinx.serialization.internal;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j1 {

    @NotNull
    private static final kotlinx.serialization.descriptors.f[] a = null;

    static {
        a = new kotlinx.serialization.descriptors.f[0];
    }

    @NotNull
    public static final Set<String> a(@NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if ((r4 instanceof n) == true) goto L5;
        HashSet r0 = new HashSet(r4.f());
        int r1 = 0;
        int r2 = r4.f();
    L7:
        if (r1 >= r2) goto L9;
        r0.add(r4.g(r1));
        r1 = r1 + 1;
        goto L7
    L9:
        return r0;
    L5:
        return ((n) r4).a();
    }

    @NotNull
    public static final kotlinx.serialization.descriptors.f[] b(@Nullable List<? extends kotlinx.serialization.descriptors.f> r2) {
        if (r2 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r2 = null;
    L12:
        if (r2 == null) goto L16;
        Object[] r3 = r2.toArray(new kotlinx.serialization.descriptors.f[0]);
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        kotlinx.serialization.descriptors.f[] r4 = (kotlinx.serialization.descriptors.f[]) r3;
        if (r4 == null) goto L16;
        return r4;
    L16:
        return a;
    L5:
        if (r2.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @NotNull
    public static final kotlin.reflect.c<Object> c(@NotNull kotlin.reflect.p r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        kotlin.reflect.e r4 = r3.c();
        if ((r4 instanceof kotlin.reflect.c) == false) goto L7;
        return (kotlin.reflect.c) r4;
    L7:
        throw new IllegalStateException(("Only KClass supported as classifier, got " + r4).toString());
    }

    @NotNull
    public static final Void d(@NotNull kotlin.reflect.c<?> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        throw new SerializationException("Serializer for class '" + r3.f() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }
}
