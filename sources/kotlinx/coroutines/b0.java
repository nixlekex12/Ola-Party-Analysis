package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@DelicateCoroutinesApi
@ExperimentalCoroutinesApi
public interface b0<S> extends f2<S> {
    @NotNull
    CoroutineContext e(@NotNull CoroutineContext.Element r1);

    @NotNull
    b0<S> k();
}
