package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", f = "Limit.kt", l = {152}, m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__LimitKt$transformWhile$1 extends SuspendLambda implements Function2<e<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ d<Object> $this_transformWhile;
    final /* synthetic */ kotlin.jvm.functions.n<e<Object>, Object, kotlin.coroutines.c<? super Boolean>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__LimitKt$transformWhile$1(d<Object> r1, kotlin.jvm.functions.n<? super e<Object>, Object, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r2, kotlin.coroutines.c<? super FlowKt__LimitKt$transformWhile$1> r3) {
        this.$this_transformWhile = r1;
        this.$transform = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        FlowKt__LimitKt$transformWhile$1 r0 = new FlowKt__LimitKt$transformWhile$1(this.$this_transformWhile, this.$transform, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(e<Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull e<Object> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowKt__LimitKt$transformWhile$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r6) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L12;
        if (r1 != 1) goto L11;
        FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1 r2 = (FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1) this.L$0;
        kotlin.n.b(r6);     // Catch: AbortFlowException -> L8
    L20:
        return Unit.a;
    L8:
        e = e;
    L18:
        kotlinx.coroutines.flow.internal.j.a(e, r2);
        goto L20
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        kotlin.n.b(r6);
        e r7 = (e) this.L$0;
        d<Object> r3 = this.$this_transformWhile;
        FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1 r4 = new FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1(this.$transform, r7);
        this.L$0 = r4;     // Catch: AbortFlowException -> L16
        this.label = 1;     // Catch: AbortFlowException -> L16
        if (r3.a(r4, this) != r0) goto L20;
        return r0;
    L16:
        e = e;
        r2 = r4;
        goto L18
    }
}
