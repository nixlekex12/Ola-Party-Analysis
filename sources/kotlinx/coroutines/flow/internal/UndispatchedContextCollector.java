package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class UndispatchedContextCollector<T> implements kotlinx.coroutines.flow.e<T> {

    @NotNull
    private final CoroutineContext a;

    @NotNull
    private final Object b;

    @NotNull
    private final Function2<T, kotlin.coroutines.c<? super Unit>, Object> c;

    public UndispatchedContextCollector(@NotNull kotlinx.coroutines.flow.e<? super T> r2, @NotNull CoroutineContext r3) {
        this.a = r3;
        this.b = ThreadContextKt.b(r3);
        this.c = new UndispatchedContextCollector$emitRef$1(r2, null);
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object emit(T r4, @NotNull kotlin.coroutines.c<? super Unit> r5) {
        Object r6 = d.c(this.a, r4, this.b, this.c, r5);
        if (r6 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r6;
    L6:
        return Unit.a;
    }
}
