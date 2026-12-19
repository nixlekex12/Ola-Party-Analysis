package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {242}, m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$debounceInternal$1$3$2 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.g<? extends Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ e<Object> $downstream;
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    FlowKt__DelayKt$debounceInternal$1$3$2(Ref$ObjectRef<Object> r1, e<Object> r2, kotlin.coroutines.c<? super FlowKt__DelayKt$debounceInternal$1$3$2> r3) {
        this.$lastValue = r1;
        this.$downstream = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        FlowKt__DelayKt$debounceInternal$1$3$2 r0 = new FlowKt__DelayKt$debounceInternal$1$3$2(this.$lastValue, this.$downstream, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.channels.g<? extends Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return m838invokeWpGqRn0(r1.k(), r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m838invokeWpGqRn0(@NotNull Object r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$2) create(kotlinx.coroutines.channels.g.b(r1), r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, kotlinx.coroutines.internal.d0] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r7) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        Ref$ObjectRef<Object> r2 = (Ref$ObjectRef) this.L$1;
        kotlin.n.b(r7);
    L24:
        Ref$ObjectRef<Object> r3 = r2;
    L25:
        r3.element = kotlinx.coroutines.flow.internal.n.c;
    L28:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r7);
        ?? r8 = ((kotlinx.coroutines.channels.g) this.L$0).k();
        r3 = this.$lastValue;
        boolean r4 = r8 instanceof kotlinx.coroutines.channels.g.c;
        if (r4 == true) goto L11;
        r3.element = r8;
    L11:
        e<Object> r5 = this.$downstream;
        if (r4 == false) goto L28;
        Throwable r6 = kotlinx.coroutines.channels.g.e(r8);
        if (r6 != null) goto L26;
        Object r9 = r3.element;
        if (r9 == null) goto L25;
        if (r9 != kotlinx.coroutines.flow.internal.n.a) goto L20;
        r9 = null;
    L20:
        this.L$0 = r8;
        this.L$1 = r3;
        this.label = 1;
        if (r5.emit(r9, this) != r0) goto L23;
        return r0;
    L23:
        r2 = r3;
        goto L24
    L26:
        throw r6;
    }
}
