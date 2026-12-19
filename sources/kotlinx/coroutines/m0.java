package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class m0<T> extends a<T> implements l0<T> {
    public m0(@NotNull CoroutineContext r2, boolean r3) {
        super(r2, true, r3);
    }

    static /* synthetic */ <T> Object b1(m0<T> r0, kotlin.coroutines.c<? super T> r1) {
        Object r2 = r0.S(r1);
        kotlin.coroutines.intrinsics.a.d();
        return r2;
    }

    @Override // kotlinx.coroutines.l0
    public T d() {
        return (T) i0();
    }

    @Override // kotlinx.coroutines.l0
    @Nullable
    public Object g(@NotNull kotlin.coroutines.c<? super T> r1) {
        return b1(this, r1);
    }
}
