package kotlinx.coroutines.flow.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j {
    public static final void a(@NotNull AbortFlowException r1, @NotNull kotlinx.coroutines.flow.e<?> r2) {
        if (r1.owner != r2) goto L5;
        return;
    L5:
        throw r1;
    }
}
