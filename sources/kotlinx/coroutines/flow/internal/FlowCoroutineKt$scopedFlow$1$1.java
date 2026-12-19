package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", f = "FlowCoroutine.kt", l = {51}, m = "invokeSuspend")
final class FlowCoroutineKt$scopedFlow$1$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ kotlin.jvm.functions.n<g0, kotlinx.coroutines.flow.e<Object>, kotlin.coroutines.c<? super Unit>, Object> $block;
    final /* synthetic */ kotlinx.coroutines.flow.e<Object> $this_unsafeFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    FlowCoroutineKt$scopedFlow$1$1(kotlin.jvm.functions.n<? super g0, ? super kotlinx.coroutines.flow.e<Object>, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1, kotlinx.coroutines.flow.e<Object> r2, kotlin.coroutines.c<? super FlowCoroutineKt$scopedFlow$1$1> r3) {
        this.$block = r1;
        this.$this_unsafeFlow = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        FlowCoroutineKt$scopedFlow$1$1 r0 = new FlowCoroutineKt$scopedFlow$1$1(this.$block, this.$this_unsafeFlow, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowCoroutineKt$scopedFlow$1$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r5) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r5);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r5);
        g0 r6 = (g0) this.L$0;
        kotlin.jvm.functions.n<g0, kotlinx.coroutines.flow.e<Object>, kotlin.coroutines.c<? super Unit>, Object> r2 = this.$block;
        kotlinx.coroutines.flow.e<Object> r3 = this.$this_unsafeFlow;
        this.label = 1;
        if (r2.invoke(r6, r3, this) != r0) goto L12;
        return r0;
    }
}
