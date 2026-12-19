package kotlinx.coroutines.scheduling;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class l extends CoroutineDispatcher {

    @NotNull
    public static final l c = null;

    static {
        c = new l();
    }

    private l() {
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void b0(@NotNull CoroutineContext r3, @NotNull Runnable r4) {
        b.j.g0(r4, k.h, false);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InternalCoroutinesApi
    public void c0(@NotNull CoroutineContext r3, @NotNull Runnable r4) {
        b.j.g0(r4, k.h, true);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @ExperimentalCoroutinesApi
    @NotNull
    public CoroutineDispatcher e0(int r2) {
        n.a(r2);
        if (r2 < k.d) goto L6;
        return this;
    L6:
        return super.e0(r2);
    }
}
