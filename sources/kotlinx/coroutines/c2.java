package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class c2 extends a<Unit> {
    public c2(@NotNull CoroutineContext r2, boolean r3) {
        super(r2, true, r3);
    }

    @Override // kotlinx.coroutines.r1
    protected boolean q0(@NotNull Throwable r2) {
        d0.a(getContext(), r2);
        return true;
    }
}
