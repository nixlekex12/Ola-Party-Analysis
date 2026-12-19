package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class FlowKt__ErrorsKt$catchImpl$2<T> implements e {
    final /* synthetic */ e<T> a;
    final /* synthetic */ Ref$ObjectRef<Throwable> b;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__ErrorsKt$catchImpl$2(e<? super T> r1, Ref$ObjectRef<Throwable> r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public final Object emit(T r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
        if ((r6 instanceof FlowKt__ErrorsKt$catchImpl$2$emit$1) == false) goto L7;
        FlowKt__ErrorsKt$catchImpl$2$emit$1 r0 = (FlowKt__ErrorsKt$catchImpl$2$emit$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        FlowKt__ErrorsKt$catchImpl$2<T> r8 = (FlowKt__ErrorsKt$catchImpl$2) r0.L$0;
        kotlin.n.b(r7);     // Catch: Throwable -> L14
    L23:
        return Unit.a;
    L14:
        th = move-exception;
        r6 = (T) th;
    L26:
        T r9 = (T) r6;
        r8.b.element = r9;
        throw ((Throwable) r6);
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r7);
        e<T> r10 = this.a;     // Catch: Throwable -> L24
        r0.L$0 = this;     // Catch: Throwable -> L24
        r0.label = 1;     // Catch: Throwable -> L24
        if (r10.emit(r5, r0) != r2) goto L23;
        return r2;
    L24:
        th = move-exception;
        r6 = (T) th;
        r8 = this;
    L7:
        r0 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, r6);
        goto L8
    }
}
