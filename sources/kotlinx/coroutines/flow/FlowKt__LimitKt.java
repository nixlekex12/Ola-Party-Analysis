package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class FlowKt__LimitKt {
    public static final /* synthetic */ Object a(e r0, Object r1, kotlin.coroutines.c r2) {
        return c(r0, r1, r2);
    }

    @Nullable
    public static final <T> Object b(@NotNull d<? extends T> r4, @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
        if ((r6 instanceof FlowKt__LimitKt$collectWhile$1) == false) goto L7;
        FlowKt__LimitKt$collectWhile$1 r0 = (FlowKt__LimitKt$collectWhile$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        e<? super Object> r8 = (FlowKt__LimitKt$collectWhile$collector$1) r0.L$0;
        kotlin.n.b(r7);     // Catch: AbortFlowException -> L14
    L26:
        return Unit.a;
    L14:
        e = e;
    L24:
        kotlinx.coroutines.flow.internal.j.a(e, r8);
        goto L26
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r7);
        e<? super Object> r9 = new FlowKt__LimitKt$collectWhile$collector$1(r5);
        r0.L$0 = r9;     // Catch: AbortFlowException -> L22
        r0.label = 1;     // Catch: AbortFlowException -> L22
        if (r4.a(r9, r0) != r2) goto L26;
        return r2;
    L22:
        e = e;
        r8 = r9;
    L7:
        r0 = new FlowKt__LimitKt$collectWhile$1(r6);
        goto L8
    }

    private static final <T> Object c(e<? super T> r4, T r5, kotlin.coroutines.c<? super Unit> r6) {
        if ((r6 instanceof FlowKt__LimitKt$emitAbort$1) == false) goto L7;
        FlowKt__LimitKt$emitAbort$1 r0 = (FlowKt__LimitKt$emitAbort$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L12;
        r4 = (e) r0.L$0;
        kotlin.n.b(r7);
    L18:
        throw new AbortFlowException(r4);
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r7);
        r0.L$0 = r4;
        r0.label = 1;
        if (r4.emit(r5, r0) != r2) goto L18;
        return r2;
    L7:
        r0 = new FlowKt__LimitKt$emitAbort$1(r6);
        goto L8
    }
}
