package kotlinx.coroutines.scheduling;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class e extends ExecutorCoroutineDispatcher {
    private final int d;
    private final int f;
    private final long g;

    @NotNull
    private final String h;

    @NotNull
    private CoroutineScheduler i;

    public e(int r1, int r2, long r3, @NotNull String r5) {
        this.d = r1;
        this.f = r2;
        this.g = r3;
        this.h = r5;
        this.i = f0();
    }

    private final CoroutineScheduler f0() {
        return new CoroutineScheduler(this.d, this.f, this.g, this.h);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void b0(@NotNull CoroutineContext r7, @NotNull Runnable r8) {
        CoroutineScheduler.h(this.i, r8, null, false, 6, null);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void c0(@NotNull CoroutineContext r7, @NotNull Runnable r8) {
        CoroutineScheduler.h(this.i, r8, null, true, 2, null);
    }

    public final void g0(@NotNull Runnable r2, @NotNull h r3, boolean r4) {
        this.i.g(r2, r3, r4);
    }
}
