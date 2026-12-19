package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", l = {60}, m = "invokeSuspend")
final class ChannelFlow$collectToFun$1<T> extends SuspendLambda implements Function2<kotlinx.coroutines.channels.m<? super T>, kotlin.coroutines.c<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChannelFlow<T> this$0;

    ChannelFlow$collectToFun$1(ChannelFlow<T> r1, kotlin.coroutines.c<? super ChannelFlow$collectToFun$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        ChannelFlow$collectToFun$1 r0 = new ChannelFlow$collectToFun$1(this.this$0, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke((kotlinx.coroutines.channels.m) r1, r2);
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.channels.m<? super T> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((ChannelFlow$collectToFun$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r4) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r4);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r4);
        kotlinx.coroutines.channels.m<? super T> r5 = (kotlinx.coroutines.channels.m) this.L$0;
        ChannelFlow<T> r2 = this.this$0;
        this.label = 1;
        if (r2.h(r5, this) != r0) goto L12;
        return r0;
    }
}
