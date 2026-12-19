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
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", f = "Delay.kt", l = {299}, m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$sample$2$1$2 extends SuspendLambda implements Function2<Unit, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ e<Object> $downstream;
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    int label;

    FlowKt__DelayKt$sample$2$1$2(Ref$ObjectRef<Object> r1, e<Object> r2, kotlin.coroutines.c<? super FlowKt__DelayKt$sample$2$1$2> r3) {
        this.$lastValue = r1;
        this.$downstream = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        return new FlowKt__DelayKt$sample$2$1$2(this.$lastValue, this.$downstream, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Unit r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull Unit r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowKt__DelayKt$sample$2$1$2) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r6) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r6);
    L19:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r6);
        Ref$ObjectRef<Object> r7 = this.$lastValue;
        Object r2 = r7.element;
        if (r2 == null) goto L11;
        r7.element = null;
        e<Object> r8 = this.$downstream;
        if (r2 != kotlinx.coroutines.flow.internal.n.a) goto L15;
        r2 = null;
    L15:
        this.label = 1;
        if (r8.emit(r2, this) != r0) goto L19;
        return r0;
    L11:
        return Unit.a;
    }
}
