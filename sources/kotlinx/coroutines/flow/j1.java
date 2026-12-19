package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class j1<T> extends AbstractFlow<T> {

    @NotNull
    private final Function2<e<? super T>, kotlin.coroutines.c<? super Unit>, Object> a;

    /* JADX WARN: Multi-variable type inference failed */
    public j1(@NotNull Function2<? super e<? super T>, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1) {
        this.a = r1;
    }

    @Override // kotlinx.coroutines.flow.AbstractFlow
    @Nullable
    public Object f(@NotNull e<? super T> r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        Object r4 = this.a.invoke(r2, r3);
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r4;
    L6:
        return Unit.a;
    }
}
