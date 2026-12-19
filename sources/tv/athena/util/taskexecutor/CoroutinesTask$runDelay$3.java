package tv.athena.util.taskexecutor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
@DebugMetadata(c = "tv.athena.util.taskexecutor.CoroutinesTask$runDelay$3", f = "CoroutinesTask.kt", l = {}, m = "invokeSuspend")
final class CoroutinesTask$runDelay$3 extends SuspendLambda implements Function2<g0, c<? super Unit>, Object> {
    final /* synthetic */ Exception $e;
    int label;
    private g0 p$;

    CoroutinesTask$runDelay$3(Exception r1, c r2) {
        this.$e = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final c<Unit> create(@Nullable Object r3, @NotNull c<?> r4) {
        Intrinsics.g(r4, "completion");
        CoroutinesTask$runDelay$3 r0 = new CoroutinesTask$runDelay$3(this.$e, r4);
        r0.p$ = (g0) r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 r1, c<? super Unit> r2) {
        return ((CoroutinesTask$runDelay$3) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L5;
        n.b(r2);
        throw this.$e;
    L5:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
