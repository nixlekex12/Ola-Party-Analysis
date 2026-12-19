package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class FlowKt__LimitKt$collectWhile$collector$1<T> implements e<T> {
    final /* synthetic */ Function2<T, kotlin.coroutines.c<? super Boolean>, Object> a;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$collectWhile$collector$1(Function2<? super T, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r1) {
        this.a = r1;
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object emit(T r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
        if ((r6 instanceof FlowKt__LimitKt$collectWhile$collector$1$emit$1) == false) goto L7;
        FlowKt__LimitKt$collectWhile$collector$1$emit$1 r0 = (FlowKt__LimitKt$collectWhile$collector$1$emit$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        FlowKt__LimitKt$collectWhile$collector$1<T> r8 = (FlowKt__LimitKt$collectWhile$collector$1) r0.L$0;
        kotlin.n.b(r7);
    L19:
        if (((Boolean) r7).booleanValue() == false) goto L23;
        return Unit.a;
    L23:
        throw new AbortFlowException(r8);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r7);
        Function2<T, kotlin.coroutines.c<? super Boolean>, Object> r9 = this.a;
        r0.L$0 = this;
        r0.label = 1;
        r7 = r9.invoke(r5, r0);
        if (r7 != r2) goto L17;
        return r2;
    L17:
        r8 = this;
    L7:
        r0 = new FlowKt__LimitKt$collectWhile$collector$1$emit$1(this, r6);
        goto L8
    }
}
