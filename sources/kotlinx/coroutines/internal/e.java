package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements kotlinx.coroutines.g0 {

    @NotNull
    private final CoroutineContext a;

    public e(@NotNull CoroutineContext r1) {
        this.a = r1;
    }

    @Override // kotlinx.coroutines.g0
    @NotNull
    public CoroutineContext F() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "CoroutineScope(coroutineContext=" + F() + ')';
    }
}
