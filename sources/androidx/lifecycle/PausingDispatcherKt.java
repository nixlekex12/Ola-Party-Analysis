package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class PausingDispatcherKt {
    @Nullable
    public static final <T> Object a(@NotNull Lifecycle r1, @NotNull Function2<? super kotlinx.coroutines.g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r2, @NotNull kotlin.coroutines.c<? super T> r3) {
        return d(r1, Lifecycle.State.CREATED, r2, r3);
    }

    @Nullable
    public static final <T> Object b(@NotNull Lifecycle r1, @NotNull Function2<? super kotlinx.coroutines.g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r2, @NotNull kotlin.coroutines.c<? super T> r3) {
        return d(r1, Lifecycle.State.RESUMED, r2, r3);
    }

    @Nullable
    public static final <T> Object c(@NotNull Lifecycle r1, @NotNull Function2<? super kotlinx.coroutines.g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r2, @NotNull kotlin.coroutines.c<? super T> r3) {
        return d(r1, Lifecycle.State.STARTED, r2, r3);
    }

    @Nullable
    public static final <T> Object d(@NotNull Lifecycle r3, @NotNull Lifecycle.State r4, @NotNull Function2<? super kotlinx.coroutines.g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r5, @NotNull kotlin.coroutines.c<? super T> r6) {
        return kotlinx.coroutines.g.g(s0.c().f0(), new PausingDispatcherKt$whenStateAtLeast$2(r3, r4, r5, null), r6);
    }
}
