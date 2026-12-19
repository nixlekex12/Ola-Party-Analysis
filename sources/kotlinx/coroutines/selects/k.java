package kotlinx.coroutines.selects;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
public interface k<R> {
    void c(@Nullable Object r1);

    void d(@NotNull t0 r1);

    boolean e(@NotNull Object r1, @Nullable Object r2);

    @NotNull
    CoroutineContext getContext();
}
