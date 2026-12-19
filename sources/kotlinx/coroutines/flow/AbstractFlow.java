package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@ExperimentalCoroutinesApi
public abstract class AbstractFlow<T> implements d<T> {
    public AbstractFlow() {
    }

    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public final Object a(@NotNull e<? super T> r6, @NotNull kotlin.coroutines.c<? super Unit> r7) {
        if ((r7 instanceof AbstractFlow$collect$1) == false) goto L7;
        AbstractFlow$collect$1 r0 = (AbstractFlow$collect$1) r7;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        SafeCollector r9 = (SafeCollector) r0.L$0;
        kotlin.n.b(r8);     // Catch: Throwable -> L14
    L23:
        r9.releaseIntercepted();
        return Unit.a;
    L14:
        Throwable th = th;
    L27:
        r9.releaseIntercepted();
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r8);
        SafeCollector r10 = new SafeCollector(r6, r0.getContext());
        r0.L$0 = r10;     // Catch: Throwable -> L25
        r0.label = 1;     // Catch: Throwable -> L25
        if (f(r10, r0) != r2) goto L22;
        return r2;
    L22:
        r9 = r10;
    L25:
        th = move-exception;
        th = th;
        r9 = r10;
    L7:
        r0 = new AbstractFlow$collect$1(this, r7);
        goto L8
    }

    @Nullable
    public abstract Object f(@NotNull e<? super T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2);
}
