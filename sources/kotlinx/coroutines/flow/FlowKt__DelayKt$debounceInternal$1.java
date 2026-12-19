package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.selects.SelectImplementation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {221, 416}, m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements kotlin.jvm.functions.n<kotlinx.coroutines.g0, e<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ d<Object> $this_debounceInternal;
    final /* synthetic */ Function1<Object, Long> $timeoutMillisSelector;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    FlowKt__DelayKt$debounceInternal$1(Function1<Object, Long> r1, d<Object> r2, kotlin.coroutines.c<? super FlowKt__DelayKt$debounceInternal$1> r3) {
        this.$timeoutMillisSelector = r1;
        this.$this_debounceInternal = r2;
        super(3, r3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, e<Object> r2, kotlin.coroutines.c<? super Unit> r3) {
        return invoke2(r1, r2, r3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.g0 r4, @NotNull e<Object> r5, @Nullable kotlin.coroutines.c<? super Unit> r6) {
        FlowKt__DelayKt$debounceInternal$1 r0 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, r6);
        r0.L$0 = r4;
        r0.L$1 = r5;
        return r0.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fa -> B:11:0x006b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r18) {
        Object r1 = kotlin.coroutines.intrinsics.a.d();
        int r2 = this.label;
        if (r2 == 0) goto L10;
        if (r2 == 1) goto L9;
        if (r2 != 2) goto L8;
        Ref$ObjectRef r3 = (Ref$ObjectRef) this.L$2;
        ReceiveChannel r6 = (ReceiveChannel) this.L$1;
        e r7 = (e) this.L$0;
        kotlin.n.b(r18);
        e r8 = r7;
        ReceiveChannel r9 = r6;
        Ref$ObjectRef r10 = r3;
        FlowKt__DelayKt$debounceInternal$1 r4 = this;
    L12:
        if (r10.element == kotlinx.coroutines.flow.internal.n.c) goto L43;
        Ref$LongRef r11 = new Ref$LongRef();
        Object r12 = r10.element;
        if (r12 == null) goto L32;
        Function1<Object, Long> r13 = r4.$timeoutMillisSelector;
        kotlinx.coroutines.internal.d0 r14 = kotlinx.coroutines.flow.internal.n.a;
        if (r12 != r14) goto L18;
        r12 = null;
    L18:
        long r15 = r13.invoke(r12).longValue();
        r11.element = r15;
        if (r15 < 0) goto L21;
        boolean r16 = true;
    L22:
        if (r16 == false) goto L34;
        if (r15 != 0) goto L32;
        Object r17 = r10.element;
        if (r17 != r14) goto L28;
        r17 = null;
    L28:
        r4.L$0 = r8;
        r4.L$1 = r9;
        r4.L$2 = r10;
        r4.L$3 = r11;
        r4.label = 1;
        if (r8.emit(r17, r4) != r1) goto L31;
        return r1;
    L31:
        r10.element = null;
        goto L32
    L34:
        throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
    L21:
        r16 = false;
    L32:
        Ref$ObjectRef r19 = r10;
        FlowKt__DelayKt$debounceInternal$1 r20 = r4;
        SelectImplementation r110 = new SelectImplementation(r20.getContext());
        if (r19.element == 0) goto L38;
        kotlinx.coroutines.selects.a.a(r110, r11.element, new FlowKt__DelayKt$debounceInternal$1$3$1(r8, r19, null));
    L38:
        r110.f(r9.t(), new FlowKt__DelayKt$debounceInternal$1$3$2(r19, r8, null));
        r20.L$0 = r8;
        r20.L$1 = r9;
        r20.L$2 = r19;
        r20.L$3 = null;
        r20.label = 2;
        if (r110.p(r20) != r1) goto L41;
        return r1;
    L41:
        r10 = r19;
        r4 = r20;
        goto L12
    L43:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        Ref$LongRef r5 = (Ref$LongRef) this.L$3;
        r10 = (Ref$ObjectRef) this.L$2;
        r9 = (ReceiveChannel) this.L$1;
        r8 = (e) this.L$0;
        kotlin.n.b(r18);
        r11 = r5;
        r4 = this;
        goto L31
    L10:
        kotlin.n.b(r18);
        kotlinx.coroutines.g0 r21 = (kotlinx.coroutines.g0) this.L$0;
        e r22 = (e) this.L$1;
        r8 = r22;
        r4 = this;
        r9 = ProduceKt.d(r21, null, 0, new FlowKt__DelayKt$debounceInternal$1$values$1(this.$this_debounceInternal, null), 3, null);
        r10 = new Ref$ObjectRef();
        goto L12
    }
}
