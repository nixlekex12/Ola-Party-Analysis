package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.selects.SelectImplementation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", l = {413}, m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements kotlin.jvm.functions.n<kotlinx.coroutines.g0, e<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ d<Object> $this_sample;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    FlowKt__DelayKt$sample$2(long r1, d<Object> r3, kotlin.coroutines.c<? super FlowKt__DelayKt$sample$2> r4) {
        this.$periodMillis = r1;
        this.$this_sample = r3;
        super(3, r4);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, e<Object> r2, kotlin.coroutines.c<? super Unit> r3) {
        return invoke2(r1, r2, r3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.g0 r5, @NotNull e<Object> r6, @Nullable kotlin.coroutines.c<? super Unit> r7) {
        FlowKt__DelayKt$sample$2 r0 = new FlowKt__DelayKt$sample$2(this.$periodMillis, this.$this_sample, r7);
        r0.L$0 = r5;
        r0.L$1 = r6;
        return r0.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r14) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        ReceiveChannel r2 = (ReceiveChannel) this.L$3;
        Ref$ObjectRef r4 = (Ref$ObjectRef) this.L$2;
        ReceiveChannel r5 = (ReceiveChannel) this.L$1;
        e r6 = (e) this.L$0;
        kotlin.n.b(r14);
    L11:
        if (r4.element == kotlinx.coroutines.flow.internal.n.c) goto L16;
        SelectImplementation r7 = new SelectImplementation(getContext());
        r7.f(r5.t(), new FlowKt__DelayKt$sample$2$1$1(r4, r2, null));
        r7.f(r2.z(), new FlowKt__DelayKt$sample$2$1$2(r4, r6, null));
        this.L$0 = r6;
        this.L$1 = r5;
        this.L$2 = r4;
        this.L$3 = r2;
        this.label = 1;
        if (r7.p(this) != r0) goto L11;
        return r0;
    L16:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r14);
        kotlinx.coroutines.g0 r15 = (kotlinx.coroutines.g0) this.L$0;
        e r3 = (e) this.L$1;
        ReceiveChannel r11 = ProduceKt.d(r15, null, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1, null);
        Ref$ObjectRef r12 = new Ref$ObjectRef();
        ReceiveChannel r16 = f.q(r15, this.$periodMillis, 0, 2, null);
        r6 = r3;
        r5 = r11;
        r4 = r12;
        r2 = r16;
        goto L11
    }
}
