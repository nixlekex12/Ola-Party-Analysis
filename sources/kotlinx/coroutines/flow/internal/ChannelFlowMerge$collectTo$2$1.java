package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1", f = "Merge.kt", l = {69}, m = "invokeSuspend")
final class ChannelFlowMerge$collectTo$2$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ p<Object> $collector;
    final /* synthetic */ kotlinx.coroutines.flow.d<Object> $inner;
    final /* synthetic */ kotlinx.coroutines.sync.b $semaphore;
    int label;

    ChannelFlowMerge$collectTo$2$1(kotlinx.coroutines.flow.d<Object> r1, p<Object> r2, kotlinx.coroutines.sync.b r3, kotlin.coroutines.c<? super ChannelFlowMerge$collectTo$2$1> r4) {
        this.$inner = r1;
        this.$collector = r2;
        this.$semaphore = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        return new ChannelFlowMerge$collectTo$2$1(this.$inner, this.$collector, this.$semaphore, r5);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((ChannelFlowMerge$collectTo$2$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r4) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L11;
        if (r1 != 1) goto L10;
        kotlin.n.b(r4);     // Catch: Throwable -> L7
    L15:
        this.$semaphore.release();
        return Unit.a;
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        kotlin.n.b(r4);
        kotlinx.coroutines.flow.d<Object> r5 = this.$inner;     // Catch: Throwable -> L7
        p<Object> r2 = this.$collector;     // Catch: Throwable -> L7
        this.label = 1;     // Catch: Throwable -> L7
        if (r5.a(r2, this) != r0) goto L15;
        return r0;
    L7:
        th = move-exception;
        this.$semaphore.release();
        throw th;
    }
}
