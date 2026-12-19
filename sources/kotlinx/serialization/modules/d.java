package kotlinx.serialization.modules;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class d {
    private d() {
    }

    public /* synthetic */ d(DefaultConstructorMarker r1) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ kotlinx.serialization.c c(d r0, kotlin.reflect.c r1, List r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L7;
        r2 = r.m();
    L7:
        return r0.b(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
    }

    @ExperimentalSerializationApi
    public abstract void a(@NotNull SerializersModuleCollector r1);

    @ExperimentalSerializationApi
    @Nullable
    public abstract <T> kotlinx.serialization.c<T> b(@NotNull kotlin.reflect.c<T> r1, @NotNull List<? extends kotlinx.serialization.c<?>> r2);

    @ExperimentalSerializationApi
    @Nullable
    public abstract <T> kotlinx.serialization.b<? extends T> d(@NotNull kotlin.reflect.c<? super T> r1, @Nullable String r2);

    @ExperimentalSerializationApi
    @Nullable
    public abstract <T> g<T> e(@NotNull kotlin.reflect.c<? super T> r1, @NotNull T r2);
}
