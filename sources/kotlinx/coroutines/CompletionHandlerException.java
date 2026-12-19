package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
public final class CompletionHandlerException extends RuntimeException {
    public CompletionHandlerException(@NotNull String r1, @NotNull Throwable r2) {
        super(r1, r2);
    }
}
