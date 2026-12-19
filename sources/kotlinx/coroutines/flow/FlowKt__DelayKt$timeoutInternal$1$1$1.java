package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", f = "Delay.kt", l = {394}, m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$timeoutInternal$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.g<Object>, kotlin.coroutines.c<? super Boolean>, Object> {
    final /* synthetic */ e<Object> $downStream;
    /* synthetic */ Object L$0;
    int label;

    FlowKt__DelayKt$timeoutInternal$1$1$1(e<Object> r1, kotlin.coroutines.c<? super FlowKt__DelayKt$timeoutInternal$1$1$1> r2) {
        this.$downStream = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        FlowKt__DelayKt$timeoutInternal$1$1$1 r0 = new FlowKt__DelayKt$timeoutInternal$1$1$1(this.$downStream, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.channels.g<Object> r1, kotlin.coroutines.c<? super Boolean> r2) {
        return m840invokeWpGqRn0(r1.k(), r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m840invokeWpGqRn0(@NotNull Object r1, @Nullable kotlin.coroutines.c<? super Boolean> r2) {
        return ((FlowKt__DelayKt$timeoutInternal$1$1$1) create(kotlinx.coroutines.channels.g.b(r1), r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r5) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        Object r2 = this.L$0;
        kotlin.n.b(r5);
    L14:
        Object r6 = r2;
    L16:
        if ((r6 instanceof kotlinx.coroutines.channels.g.a) == false) goto L20;
        kotlinx.coroutines.channels.g.e(r6);
        return kotlin.coroutines.jvm.internal.a.a(false);
    L20:
        return kotlin.coroutines.jvm.internal.a.a(true);
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r5);
        r6 = ((kotlinx.coroutines.channels.g) this.L$0).k();
        e<Object> r3 = this.$downStream;
        if ((r6 instanceof kotlinx.coroutines.channels.g.c) == true) goto L16;
        this.L$0 = r6;
        this.label = 1;
        if (r3.emit(r6, this) != r0) goto L13;
        return r0;
    L13:
        r2 = r6;
        goto L14
    }
}
