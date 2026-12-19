package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class SubscribedFlowCollector<T> implements e<T> {

    @NotNull
    private final e<T> a;

    @NotNull
    private final Function2<e<? super T>, kotlin.coroutines.c<? super Unit>, Object> b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.internal.SafeCollector] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    @Nullable
    public final Object a(@NotNull kotlin.coroutines.c<? super Unit> r7) {
        if ((r7 instanceof SubscribedFlowCollector$onSubscription$1) == false) goto L7;
        SubscribedFlowCollector$onSubscription$1 r0 = (SubscribedFlowCollector$onSubscription$1) r7;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        ?? r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L15;
        if (r3 != 2) goto L14;
        kotlin.n.b(r8);
    L29:
        return Unit.a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        SafeCollector r4 = (SafeCollector) r0.L$1;
        SubscribedFlowCollector<T> r5 = (SubscribedFlowCollector) r0.L$0;
        kotlin.n.b(r8);     // Catch: Throwable -> L32
    L23:
        r4.releaseIntercepted();
        e<T> r9 = r5.a;
        r3 = r9 instanceof SubscribedFlowCollector;
        if (r3 == 0) goto L31;
        r0.L$0 = null;
        r0.L$1 = null;
        r0.label = 2;
        if (((SubscribedFlowCollector) r9).a(r0) != r2) goto L29;
        return r2;
    L31:
        return Unit.a;
    L18:
        kotlin.n.b(r8);
        r4 = new SafeCollector(this.a, r0.getContext());
        Function2<e<? super T>, kotlin.coroutines.c<? super Unit>, Object> r10 = this.b;     // Catch: Throwable -> L32
        r0.L$0 = this;     // Catch: Throwable -> L32
        r0.L$1 = r4;     // Catch: Throwable -> L32
        r0.label = 1;     // Catch: Throwable -> L32
        if (r10.invoke(r4, r0) != r2) goto L22;
        return r2;
    L22:
        r5 = this;
    L32:
        th = move-exception;
        r3.releaseIntercepted();
        throw th;
    L7:
        r0 = new SubscribedFlowCollector$onSubscription$1(this, r7);
        goto L8
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object emit(T r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        return this.a.emit(r2, r3);
    }
}
