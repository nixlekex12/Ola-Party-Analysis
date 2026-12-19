package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", l = {}, m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$sample$2$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.g<? extends Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    final /* synthetic */ ReceiveChannel<Unit> $ticker;
    /* synthetic */ Object L$0;
    int label;

    FlowKt__DelayKt$sample$2$1$1(Ref$ObjectRef<Object> r1, ReceiveChannel<Unit> r2, kotlin.coroutines.c<? super FlowKt__DelayKt$sample$2$1$1> r3) {
        this.$lastValue = r1;
        this.$ticker = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        FlowKt__DelayKt$sample$2$1$1 r0 = new FlowKt__DelayKt$sample$2$1$1(this.$lastValue, this.$ticker, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.channels.g<? extends Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return m839invokeWpGqRn0(r1.k(), r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m839invokeWpGqRn0(@NotNull Object r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowKt__DelayKt$sample$2$1$1) create(kotlinx.coroutines.channels.g.b(r1), r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [T, kotlinx.coroutines.internal.d0] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r4) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L16;
        kotlin.n.b(r4);
        ?? r5 = ((kotlinx.coroutines.channels.g) this.L$0).k();
        Ref$ObjectRef<Object> r0 = this.$lastValue;
        boolean r1 = r5 instanceof kotlinx.coroutines.channels.g.c;
        if (r1 == true) goto L7;
        r0.element = r5;
    L7:
        ReceiveChannel<Unit> r2 = this.$ticker;
        if (r1 == false) goto L14;
        Throwable r6 = kotlinx.coroutines.channels.g.e(r5);
        if (r6 != null) goto L12;
        r2.b(new ChildCancelledException());
        r0.element = kotlinx.coroutines.flow.internal.n.c;
        goto L14
    L12:
        throw r6;
    L14:
        return Unit.a;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
