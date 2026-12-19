package tv.athena.util.taskexecutor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
final class CoroutinesTask$runDelay$1$invokeSuspend$$inlined$run$lambda$1 extends SuspendLambda implements Function2<g0, c<? super Unit>, Object> {
    final /* synthetic */ Object $result$inlined;
    final /* synthetic */ g0 $this_launch$inlined;
    final /* synthetic */ Function1 $this_run;
    int label;
    private g0 p$;
    final /* synthetic */ CoroutinesTask$runDelay$1 this$0;

    CoroutinesTask$runDelay$1$invokeSuspend$$inlined$run$lambda$1(Function1 r1, c r2, CoroutinesTask$runDelay$1 r3, g0 r4, Object r5) {
        this.$this_run = r1;
        this.this$0 = r3;
        this.$this_launch$inlined = r4;
        this.$result$inlined = r5;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final c<Unit> create(@Nullable Object r8, @NotNull c<?> r9) {
        Intrinsics.g(r9, "completion");
        CoroutinesTask$runDelay$1$invokeSuspend$$inlined$run$lambda$1 r0 = new CoroutinesTask$runDelay$1$invokeSuspend$$inlined$run$lambda$1(this.$this_run, r9, this.this$0, this.$this_launch$inlined, this.$result$inlined);
        r0.p$ = (g0) r8;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 r1, c<? super Unit> r2) {
        return ((CoroutinesTask$runDelay$1$invokeSuspend$$inlined$run$lambda$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L7;
        n.b(r2);
        this.$this_run.invoke(this.$result$inlined);
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
