package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
public interface n0 {

    @SourceDebugExtension
    public static final class a {
        @NotNull
        public static t0 a(@NotNull n0 r0, long r1, @NotNull Runnable r3, @NotNull CoroutineContext r4) {
            return k0.a().O(r1, r3, r4);
        }
    }

    @NotNull
    t0 O(long r1, @NotNull Runnable r3, @NotNull CoroutineContext r4);

    void v(long r1, @NotNull l<? super Unit> r3);
}
