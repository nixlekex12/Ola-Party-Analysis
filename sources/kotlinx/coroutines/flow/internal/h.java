package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class h<T> extends z<T> {
    public h(@NotNull CoroutineContext r1, @NotNull kotlin.coroutines.c<? super T> r2) {
        super(r1, r2);
    }

    @Override // kotlinx.coroutines.r1
    public boolean c0(@NotNull Throwable r2) {
        if ((r2 instanceof ChildCancelledException) == false) goto L7;
        return true;
    L7:
        return W(r2);
    }
}
