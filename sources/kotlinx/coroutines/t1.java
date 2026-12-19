package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class t1<T> extends m0<T> {

    @NotNull
    private final kotlin.coroutines.c<Unit> d;

    public t1(@NotNull CoroutineContext r2, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r3) {
        super(r2, false);
        this.d = kotlin.coroutines.intrinsics.a.b(r3, this, this);
    }

    @Override // kotlinx.coroutines.r1
    protected void H0() {
        kotlinx.coroutines.intrinsics.a.b(this.d, this);
    }
}
