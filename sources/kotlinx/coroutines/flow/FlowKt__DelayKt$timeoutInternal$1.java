package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.selects.SelectImplementation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", f = "Delay.kt", l = {414}, m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$timeoutInternal$1 extends SuspendLambda implements kotlin.jvm.functions.n<kotlinx.coroutines.g0, e<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ d<Object> $this_timeoutInternal;
    final /* synthetic */ long $timeout;
    long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    FlowKt__DelayKt$timeoutInternal$1(long r1, d<Object> r3, kotlin.coroutines.c<? super FlowKt__DelayKt$timeoutInternal$1> r4) {
        this.$timeout = r1;
        this.$this_timeoutInternal = r3;
        super(3, r4);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, e<Object> r2, kotlin.coroutines.c<? super Unit> r3) {
        return invoke2(r1, r2, r3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.g0 r5, @NotNull e<Object> r6, @Nullable kotlin.coroutines.c<? super Unit> r7) {
        FlowKt__DelayKt$timeoutInternal$1 r0 = new FlowKt__DelayKt$timeoutInternal$1(this.$timeout, this.$this_timeoutInternal, r7);
        r0.L$0 = r5;
        r0.L$1 = r6;
        return r0.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x007d -> B:15:0x0084). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r12) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        long r4 = this.J$0;
        ReceiveChannel r2 = (ReceiveChannel) this.L$1;
        e r6 = (e) this.L$0;
        kotlin.n.b(r12);
        e r7 = r6;
        long r5 = r4;
        ReceiveChannel r8 = r2;
        Object r3 = r0;
        FlowKt__DelayKt$timeoutInternal$1 r9 = this;
    L16:
        if (((Boolean) r12).booleanValue() == false) goto L18;
        FlowKt__DelayKt$timeoutInternal$1 r13 = r9;
        r0 = r3;
        ReceiveChannel r10 = r8;
        long r11 = r5;
        e r14 = r7;
    L11:
        SelectImplementation r15 = new SelectImplementation(r13.getContext());
        r15.f(r10.t(), new FlowKt__DelayKt$timeoutInternal$1$1$1(r14, null));
        kotlinx.coroutines.selects.a.b(r15, r11, new FlowKt__DelayKt$timeoutInternal$1$1$2(r11, null));
        r13.L$0 = r14;
        r13.L$1 = r10;
        r13.J$0 = r11;
        r13.label = 1;
        Object r16 = r15.p(r13);
        if (r16 != r0) goto L14;
        return r0;
    L14:
        Object r17 = r0;
        r9 = r13;
        r12 = r16;
        r7 = r14;
        r5 = r11;
        r8 = r10;
        r3 = r17;
        goto L16
    L18:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r12);
        kotlinx.coroutines.g0 r18 = (kotlinx.coroutines.g0) this.L$0;
        e r19 = (e) this.L$1;
        if (kotlin.time.a.g(this.$timeout, kotlin.time.a.b.b()) <= 0) goto L21;
        ReceiveChannel r110 = f.w(f.b(this.$this_timeoutInternal, 0, null, 2, null), r18);
        r11 = this.$timeout;
        r14 = r19;
        r10 = r110;
        r13 = this;
        goto L11
    L21:
        throw new TimeoutCancellationException("Timed out immediately");
    }
}
