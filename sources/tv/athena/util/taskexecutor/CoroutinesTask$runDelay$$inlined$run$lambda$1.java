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
final class CoroutinesTask$runDelay$$inlined$run$lambda$1 extends SuspendLambda implements Function2<g0, c<? super Unit>, Object> {
    final /* synthetic */ Exception $e$inlined;
    final /* synthetic */ Function1 $this_run;
    int label;
    private g0 p$;
    final /* synthetic */ CoroutinesTask this$0;

    CoroutinesTask$runDelay$$inlined$run$lambda$1(Function1 r1, c r2, CoroutinesTask r3, Exception r4) {
        this.$this_run = r1;
        this.this$0 = r3;
        this.$e$inlined = r4;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final c<Unit> create(@Nullable Object r5, @NotNull c<?> r6) {
        Intrinsics.g(r6, "completion");
        CoroutinesTask$runDelay$$inlined$run$lambda$1 r0 = new CoroutinesTask$runDelay$$inlined$run$lambda$1(this.$this_run, r6, this.this$0, this.$e$inlined);
        r0.p$ = (g0) r5;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 r1, c<? super Unit> r2) {
        return ((CoroutinesTask$runDelay$$inlined$run$lambda$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L7;
        n.b(r2);
        this.$this_run.invoke(this.$e$inlined);
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
