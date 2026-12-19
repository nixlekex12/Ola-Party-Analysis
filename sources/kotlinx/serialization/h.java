package kotlinx.serialization;

import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class h {
    @Nullable
    public static final c<? extends Object> a(@NotNull kotlin.reflect.c<Object> r0, @NotNull List<? extends p> r1, @NotNull List<? extends c<Object>> r2) {
        return i.d(r0, r1, r2);
    }

    @NotNull
    public static final c<Object> b(@NotNull kotlinx.serialization.modules.d r0, @NotNull p r1) {
        return i.e(r0, r1);
    }

    @InternalSerializationApi
    @Nullable
    public static final <T> c<T> c(@NotNull kotlin.reflect.c<T> r0) {
        return i.g(r0);
    }

    @Nullable
    public static final c<Object> d(@NotNull kotlinx.serialization.modules.d r0, @NotNull p r1) {
        return i.h(r0, r1);
    }

    @Nullable
    public static final List<c<Object>> e(@NotNull kotlinx.serialization.modules.d r0, @NotNull List<? extends p> r1, boolean r2) {
        return i.i(r0, r1, r2);
    }
}
