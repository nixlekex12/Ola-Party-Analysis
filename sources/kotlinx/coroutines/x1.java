package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
public final class x1 implements t0, r {

    @NotNull
    public static final x1 a = null;

    static {
        a = new x1();
    }

    private x1() {
    }

    @Override // kotlinx.coroutines.r
    public boolean b(@NotNull Throwable r1) {
        return false;
    }

    @Override // kotlinx.coroutines.t0
    public void dispose() {
    }

    @Override // kotlinx.coroutines.r
    @Nullable
    public l1 getParent() {
        return null;
    }

    @NotNull
    public String toString() {
        return "NonDisposableHandle";
    }
}
