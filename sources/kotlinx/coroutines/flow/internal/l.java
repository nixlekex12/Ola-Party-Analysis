package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class l implements kotlin.coroutines.c<Object> {

    @NotNull
    public static final l a = null;

    @NotNull
    private static final CoroutineContext b = null;

    static {
        a = new l();
        b = EmptyCoroutineContext.INSTANCE;
    }

    private l() {
    }

    @Override // kotlin.coroutines.c
    @NotNull
    public CoroutineContext getContext() {
        return b;
    }

    @Override // kotlin.coroutines.c
    public void resumeWith(@NotNull Object r1) {
    }
}
