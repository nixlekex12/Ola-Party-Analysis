package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface f2<S> extends CoroutineContext.Element {
    S a0(@NotNull CoroutineContext r1);

    void m(@NotNull CoroutineContext r1, S r2);
}
