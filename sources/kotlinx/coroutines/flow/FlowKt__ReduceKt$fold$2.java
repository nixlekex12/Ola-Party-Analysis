package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class FlowKt__ReduceKt$fold$2<T> implements e {
    final /* synthetic */ Ref$ObjectRef<R> a;
    final /* synthetic */ kotlin.jvm.functions.n<R, T, kotlin.coroutines.c<? super R>, Object> b;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ReduceKt$fold$2(Ref$ObjectRef<R> r1, kotlin.jvm.functions.n<? super R, ? super T, ? super kotlin.coroutines.c<? super R>, ? extends Object> r2) {
        this.a = r1;
        this.b = r2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public final Object emit(T r7, @NotNull kotlin.coroutines.c<? super Unit> r8) {
        if ((r8 instanceof FlowKt__ReduceKt$fold$2$emit$1) == false) goto L7;
        FlowKt__ReduceKt$fold$2$emit$1 r0 = (FlowKt__ReduceKt$fold$2$emit$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref$ObjectRef r10 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r9);
    L18:
        r10.element = (T) r9;
        return Unit.a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r9);
        Ref$ObjectRef r11 = this.a;
        kotlin.jvm.functions.n<R, T, kotlin.coroutines.c<? super R>, Object> r4 = this.b;
        T r5 = r11.element;
        r0.L$0 = r11;
        r0.label = 1;
        Object r12 = r4.invoke((R) r5, r7, r0);
        if (r12 != r2) goto L17;
        return r2;
    L17:
        r9 = (T) r12;
        r10 = r11;
    L7:
        r0 = new FlowKt__ReduceKt$fold$2$emit$1(this, r8);
        goto L8
    }
}
