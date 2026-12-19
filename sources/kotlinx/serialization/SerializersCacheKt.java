package kotlinx.serialization;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.p;
import kotlinx.serialization.internal.h1;
import kotlinx.serialization.internal.o;
import kotlinx.serialization.internal.v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class SerializersCacheKt {

    @NotNull
    private static final v1<? extends Object> a = null;

    @NotNull
    private static final v1<Object> b = null;

    @NotNull
    private static final h1<? extends Object> c = null;

    @NotNull
    private static final h1<Object> d = null;

    static {
        a = o.a(SerializersCacheKt$SERIALIZERS_CACHE$1.INSTANCE);
        b = o.a(SerializersCacheKt$SERIALIZERS_CACHE_NULLABLE$1.INSTANCE);
        c = o.b(SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE$1.INSTANCE);
        d = o.b(SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$1.INSTANCE);
    }

    @Nullable
    public static final c<Object> a(@NotNull kotlin.reflect.c<Object> r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "clazz");
        if (r2 == true) goto L9;
        c<? extends Object> r3 = a.a(r1);
        if (r3 != null) goto L11;
        return null;
    L11:
        return r3;
    L9:
        return b.a(r1);
    }

    @NotNull
    public static final Object b(@NotNull kotlin.reflect.c<Object> r1, @NotNull List<? extends p> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "clazz");
        Intrinsics.checkNotNullParameter(r2, "types");
        if (r3 == true) goto L5;
        h1<? extends Object> r4 = c;
    L7:
        return r4.a(r1, r2);
    L5:
        r4 = d;
        goto L7
    }
}
