package kotlinx.coroutines;

import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
@InternalCoroutinesApi
public interface r extends t0 {
    @InternalCoroutinesApi
    boolean b(@NotNull Throwable r1);

    @Nullable
    l1 getParent();
}
