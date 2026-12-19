package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$3", f = "Delay.kt", l = {313, 315, 316}, m = "invokeSuspend")
final class FlowKt__DelayKt$fixedPeriodTicker$3 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.m<? super Unit>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ long $delayMillis;
    final /* synthetic */ long $initialDelayMillis;
    private /* synthetic */ Object L$0;
    int label;

    FlowKt__DelayKt$fixedPeriodTicker$3(long r1, long r3, kotlin.coroutines.c<? super FlowKt__DelayKt$fixedPeriodTicker$3> r5) {
        this.$initialDelayMillis = r1;
        this.$delayMillis = r3;
        super(2, r5);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r8, @NotNull kotlin.coroutines.c<?> r9) {
        FlowKt__DelayKt$fixedPeriodTicker$3 r6 = new FlowKt__DelayKt$fixedPeriodTicker$3(this.$initialDelayMillis, this.$delayMillis, r9);
        r6.L$0 = r8;
        return r6;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.channels.m<? super Unit> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.channels.m<? super Unit> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowKt__DelayKt$fixedPeriodTicker$3) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005b -> B:15:0x0040). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L11;
        if (r1 == 1) goto L7;
        if (r1 == 2) goto L10;
        if (r1 == 3) goto L7;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        kotlinx.coroutines.channels.m r2 = (kotlinx.coroutines.channels.m) this.L$0;
        kotlin.n.b(r8);
        FlowKt__DelayKt$fixedPeriodTicker$3 r9 = this;
    L18:
        long r4 = r9.$delayMillis;
        r9.L$0 = r2;
        r9.label = 3;
        if (DelayKt.b(r4, r9) == r0) goto L20;
    L15:
        kotlinx.coroutines.channels.o r5 = r2.getChannel();
        Unit r6 = Unit.a;
        r9.L$0 = r2;
        r9.label = 2;
        if (r5.G(r6, r9) != r0) goto L18;
        return r0;
    L20:
        return r0;
    L7:
        r2 = (kotlinx.coroutines.channels.m) this.L$0;
        kotlin.n.b(r8);
    L14:
        r9 = this;
        goto L15
    L11:
        kotlin.n.b(r8);
        r2 = (kotlinx.coroutines.channels.m) this.L$0;
        long r7 = this.$initialDelayMillis;
        this.L$0 = r2;
        this.label = 1;
        if (DelayKt.b(r7, this) != r0) goto L14;
        return r0;
    }
}
